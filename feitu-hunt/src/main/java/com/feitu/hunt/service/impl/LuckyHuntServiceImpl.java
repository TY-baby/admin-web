package com.feitu.hunt.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.feitu.common.core.redis.RedisCache;
import com.feitu.common.exception.RestAssert;
import com.feitu.common.utils.SecurityUtils;
import com.feitu.common.utils.SnowFlakeUtil;
import com.feitu.hunt.mapper.LuckyHuntMapper;
import com.feitu.hunt.pojo.dto.LuckyHuntDTO;
import com.feitu.hunt.pojo.dto.LuckyHuntGiftDTO;
import com.feitu.hunt.pojo.entity.LuckyHunt;
import com.feitu.hunt.pojo.vo.LuckyHuntGiftVO;
import com.feitu.hunt.pojo.vo.LuckyHuntVO;
import com.feitu.hunt.rabbitmq.HuntCustomSender;
import com.feitu.hunt.rabbitmq.dto.HuntMQDTO;
import com.feitu.hunt.service.IHuntUserLuckService;
import com.feitu.hunt.service.ILuckyHuntGiftService;
import com.feitu.hunt.service.ILuckyHuntService;
import com.feitu.money.service.OrderService;
import com.feitu.system.service.SysUserInformationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.*;
import java.util.function.Function;

import static java.util.stream.Collectors.toList;
import static java.util.stream.Collectors.toMap;

/**
 * @author 达旭东
 * @description 针对表【feitu_lucky_hunt(幸运夺宝父表)】的数据库操作Service实现
 * @createDate 2024-02-27 11:40:35
 */
@Service
public class LuckyHuntServiceImpl extends ServiceImpl<LuckyHuntMapper, LuckyHunt>
        implements ILuckyHuntService {
    @Autowired
    private RedisCache redisCache;
    @Autowired
    private ILuckyHuntGiftService luckyHuntGiftService;
    @Autowired
    private OrderService orderService;
    @Autowired
    private IHuntUserLuckService huntUserLuckService;
    @Autowired
    private HuntCustomSender customSender;
    @Autowired
    private SysUserInformationService sysUserInformationService;


    // redis的key前缀
    public static final String HUNT_POOL_PREFIX = "hunt_pool_";

    // 奖品数量 v2修改
//    public static final Integer HUNT_GIFT_COUNT = 2020;
    public static final Integer HUNT_GIFT_COUNT = 2000;

    // 头奖数量 v2 删除
    //public static final Integer HUNT_HEAD_GIFT_COUNT = 20;

    // 奖池大小 v2修改
//    public static final Integer HUNT_POOL_SIZE = HUNT_GIFT_COUNT - HUNT_HEAD_GIFT_COUNT;
    public static final Integer HUNT_POOL_SIZE = HUNT_GIFT_COUNT;

    //初始化阈值百分比
    public static final BigDecimal HUNT_INITIALIZE_GIFT_PERCENT = new BigDecimal("0.05");

    // 初始化奖池阈值
    public static final Integer HUNT_INITIALIZE_GIFT_COUNT = new BigDecimal(HUNT_GIFT_COUNT).multiply(HUNT_INITIALIZE_GIFT_PERCENT).intValue();

    //最大幸运值,下次必中幸运值
    public static final Integer HUNT_MAX_LUCK = 100;

    //抽奖次数 1
    public static final Integer HUNT_ONE_LOTTERY_NUM = 1;
    //抽奖次数 2
    public static final Integer HUNT_TEN_LOTTERY_NUM = 10;
    public static final Integer HUNT_HUNDRED_LOTTERY_NUM = 100;

    /**
     * 抽奖
     *
     * @param dto id 幸运夺宝活动id
     *            userId 用户id
     *            lotteryNum 抽奖次数
     *            payType 支付方式
     * @return 中奖列表
     */

    @Override
    @Transactional(rollbackFor = Exception.class)
    public List<LuckyHuntGiftVO> lottery(LuckyHuntDTO dto) {
//        log.error("主开始....................................................");
        RestAssert.nonNull(dto, "入参不能为空!");
        RestAssert.nonNull(dto.getId(), "幸运夺宝活动id不能为空");
        RestAssert.fail(null == dto.getLotteryNum() || (!HUNT_ONE_LOTTERY_NUM.equals(dto.getLotteryNum()) && !HUNT_TEN_LOTTERY_NUM.equals(dto.getLotteryNum()) && !HUNT_HUNDRED_LOTTERY_NUM.equals(dto.getLotteryNum())), "抽奖次数不能为空,且只能为1,10,100!");
        RestAssert.fail(null == dto.getPayType() || (dto.getPayType() != 0 && dto.getPayType() != 1), "支付方式不能为空,且只能为0或1!");
        dto.setUserId(SecurityUtils.getUserId());
        BigDecimal onePrice = super.getById(dto.getId()).getPrice();
        RestAssert.fail(null == onePrice || onePrice.compareTo(BigDecimal.ZERO) <= 0, "幸运夺宝未设置价格,且必须大于零!");
        dto.setPrice(onePrice);
        //所需金额
        BigDecimal money = null;
        switch (dto.getLotteryNum()) {
            case 1:
                money = dto.getPrice();
                break;
            case 10:
                money = dto.getPrice().multiply(new BigDecimal(HUNT_TEN_LOTTERY_NUM));
                break;
            case 100:
                money = dto.getPrice().multiply(new BigDecimal(HUNT_HUNDRED_LOTTERY_NUM));
                break;
            default:
                RestAssert.fail("次数有误!");
        }
        //查询货币是否充足
        RestAssert.fail(!canPay(dto.getPayType(), money), dto.getPayType() == 0 ? "兔币不足,请充值!" : "酷币不足,请充值!");
        //余额充足,可抽
        //抽奖逻辑
        List<LuckyHuntGiftVO> vos = getLotteryResult(dto);
        //业务id
        Long orderId = SnowFlakeUtil.getSnowFlakeId();
        //扣款
        switch (dto.getPayType()) {
            case 0:
                int i = orderService.minusDiamond(dto.getUserId(), money, "hunt", String.valueOf(orderId), "", DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss").format(LocalDateTime.now()), 0L);
                RestAssert.fail(i != 1, "余额不足, 请充值");
                break;
            case 1:
                int j = orderService.editCoin(dto.getUserId(), money, 1L, orderId, DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss").format(LocalDateTime.now()));
                RestAssert.fail(j != 1, "余额不足, 请充值");
                break;
        }
//        sysUserInformationService.increaseWealthValue(dto.getUserId(), money.longValue());
        //异步处理其他数据
        HuntMQDTO mqdto = new HuntMQDTO();
        mqdto.setDto(dto);
        mqdto.setVos(vos);
        mqdto.setOrderId(orderId);
        try {
            customSender.sendMsg(mqdto);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
        return vos;
    }

    @Override
    public void w() {
        redisCache.setCacheObject("daxudongtest", 1);
    }

    @Override
    public String r() {
        String daxudongtest = redisCache.getCacheObject("daxudongtest").toString();
        return daxudongtest;
    }


    /**
     * 抽奖
     *
     * @param dto id 幸运夺宝活动id
     *            userId 用户id
     *            lotteryNum 抽奖次数
     *            payType 支付方式
     * @return
     */
    private List<LuckyHuntGiftVO> getLotteryResult(LuckyHuntDTO dto) {
        //抽奖次数
        int lotteryNum = dto.getLotteryNum();
        //获取奖池,奖池不足补充新的奖池
        List<LuckyHuntGiftVO> giftPool = getPool(dto.getId());
        //获取用户幸运值 v2版本删除
//        HuntUserLuck huntUserLuck = huntUserLuckService.getByUserIdAndHuntId(dto.getUserId(), dto.getId());
//        Integer luck = huntUserLuck.getLuck();
        //如果幸运值大于 最大幸运值必中头奖,抽9次和一个头奖
//        int newLuck = luck + dto.getLotteryNum();
//        boolean haveHead = false;
//        if (newLuck > HUNT_MAX_LUCK) {
//            haveHead = true;
//            newLuck -= 101;
//            lotteryNum--;
//        }
//        //更新幸运值
//        HuntUserLuck userLuck = new HuntUserLuck();
//        userLuck.setId(huntUserLuck.getId());
//        userLuck.setLuck(newLuck);
//        userLuck.setUTime(new Date());
//        huntUserLuckService.updateById(userLuck);
        //抽奖结果
        List<LuckyHuntGiftVO> vos = new ArrayList<>();
        //奖池不足
        if (giftPool.size() < lotteryNum) {
//            vos.addAll(giftPool);
//            lotteryNum -= giftPool.size();
//            redisCache.deleteObject(HUNT_POOL_PREFIX + dto.getId());
            insertPool(generatePool(dto.getId()), dto.getId());
            giftPool = getPool(dto.getId());
        }

//        if (haveHead) {
//            LuckyHuntGift headGift = luckyHuntGiftService.getOne(Wrappers.<LuckyHuntGift>lambdaQuery().eq(LuckyHuntGift::getHuntId, dto.getId()).eq(LuckyHuntGift::getJackpot, 1));
//            RestAssert.nonNull(headGift, "头奖不存在!");
//            //中了头奖 插入一个头奖
//            LuckyHuntGiftVO headGiftVO = new LuckyHuntGiftVO();
//            BeanUtils.copyProperties(headGift, headGiftVO, LuckyHuntGiftVO.class);
//            headGiftVO.setGiftLittlePicture(headGiftVO.getPicture());
//            headGiftVO.setGiftName(headGiftVO.getName());
//            vos.add(headGiftVO);
//        }
        //随机获取索引下标抽取奖品
        List<Integer> indexList = getIndexList(lotteryNum, giftPool.size());
        //根据索引集合删除对应元素,可能涉及到元素位移采用倒续删除
        // 对索引集合进行排序，以确保从后往前删除元素
        indexList.sort(Collections.reverseOrder());
        for (Integer i : indexList) {
            vos.add(giftPool.get(i));
            giftPool.remove(i.intValue());
        }
        //如果抽一百次重构vos
        if (HUNT_HUNDRED_LOTTERY_NUM.equals(lotteryNum)) {
            List<LuckyHuntGiftVO> vos2 = new ArrayList<>();
            Map<Long, Integer> giftCountMap = new HashMap<>();
            Map<Long, LuckyHuntGiftVO> giftVOMap = vos.stream().collect(toMap(LuckyHuntGiftVO::getId, Function.identity(), (k1, k2) -> k1));
            vos.forEach(f -> giftCountMap.put(f.getId(), giftCountMap.getOrDefault(f.getId(), 0) + 1));
            for (Map.Entry<Long, LuckyHuntGiftVO> entry : giftVOMap.entrySet()) {
                Integer count = giftCountMap.get(entry.getKey());
                LuckyHuntGiftVO vo = entry.getValue();
                vo.setCount(count);
                vos2.add(vo);
            }
            vos = vos2;
        }
        //更新redis
        redisCache.deleteObject(HUNT_POOL_PREFIX + dto.getId());
        redisCache.setCacheList(HUNT_POOL_PREFIX + dto.getId(), giftPool);
        return vos;
    }

    /**
     * 生成不同的随机数
     *
     * @param num   生成个数
     * @param range 0到range-1中生成
     * @return 随机数
     */
    private List<Integer> getIndexList(int num, int range) {
        Random random = new Random();
        List<Integer> indexList = new ArrayList<>();
        while (num > 0) {
            int i = random.nextInt(range);
            if (!indexList.contains(i)) {
                indexList.add(i);
                num--;
            }
        }
        return indexList;
    }


    private boolean canPay(Integer payType, BigDecimal payMoney) {
        //当前用户id
        Long userId = SecurityUtils.getUserId();
        int money = -1;
        switch (payType) {
            //兔币
            case 0:
                money = orderService.userDiamondQuery(userId).intValue();
                break;
            case 1:
                money = orderService.findCoin(userId).intValue();
                break;
            default:
                RestAssert.fail("支付类型错误!");
        }
        RestAssert.fail(money == -1, "货币出错!");
        return money >= payMoney.intValue();
    }

    /**
     * 取出奖池
     *
     * @param id 幸运夺宝活动id
     * @return 奖池
     */
    private List<LuckyHuntGiftVO> getPool(Long id) {
        List<LuckyHuntGiftVO> poolList = redisCache.getCacheList(HUNT_POOL_PREFIX + id);
        if (poolList == null || poolList.size() <= HUNT_INITIALIZE_GIFT_COUNT) {
            insertPool(generatePool(id), id);
            poolList = redisCache.getCacheList(HUNT_POOL_PREFIX + id);
        }
        return poolList;
    }

    /**
     * 生成奖池集合
     *
     * @param huntId 幸运夺宝活动id
     * @return 打乱的奖池
     */
    private List<LuckyHuntGiftVO> generatePool(Long huntId) {
        //获取配置的活动礼物
        LuckyHuntGiftDTO dto = new LuckyHuntGiftDTO();
        dto.setHuntId(huntId);
        //头奖不计算到池中
        dto.setJackpot(0);
        List<LuckyHuntGiftVO> giftList = luckyHuntGiftService.getList(dto);
        //创建奖池
        return createPool(giftList);
    }

    /**
     * 初始化奖池
     *
     * @param id 幸运夺宝活动id
     */
    @Override
    public boolean initializeHuntPool(Long id) {
        if (redisCache.getCacheList(HUNT_POOL_PREFIX + id).size() != 0) {
            redisCache.deleteObject(HUNT_POOL_PREFIX + id);
        }
        //加入到redis
        insertPool(generatePool(id), id);
        return true;
    }

    /**
     * 补充奖池
     *
     * @param giftPool 奖池
     * @param id       幸运夺宝活动id
     */

    private void insertPool(List<LuckyHuntGiftVO> giftPool, Long id) {
        redisCache.setCacheList(HUNT_POOL_PREFIX + id, giftPool);
    }

    /**
     * 生成打乱的
     *
     * @param giftList
     * @return
     */
    private List<LuckyHuntGiftVO> createPool(List<LuckyHuntGiftVO> giftList) {
        List<LuckyHuntGiftVO> giftPool = giftList
                .stream()
                .flatMap(gift ->
                        // 奖池容量 * 礼物概率
                        Collections.nCopies((new BigDecimal(HUNT_POOL_SIZE).multiply(gift.getOdds())).intValue(),
                                        gift)
                                .stream())
                .collect(toList());
        Collections.shuffle(giftPool);
        return giftPool;
    }

    @Override
    public LuckyHuntVO getVOById(Long id) {
        RestAssert.nonNull(id, "id不能为空!");
        LuckyHunt byId = super.getById(id);
        LuckyHuntVO vo = byId.convert(LuckyHuntVO.class);
        LuckyHuntGiftDTO dto = new LuckyHuntGiftDTO();
        dto.setHuntId(id);
        List<LuckyHuntGiftVO> giftVOList = luckyHuntGiftService.getList(dto);
        vo.setGiftVOS(giftVOList);
        return vo;
    }


    @Override
    public List<LuckyHunt> getList(LuckyHunt luckyHunt) {
        LambdaQueryWrapper<LuckyHunt> lqw = Wrappers.<LuckyHunt>lambdaQuery();
        if (null == luckyHunt) {
            return super.list(lqw);
        }
        if (null != luckyHunt.getName()) {
            lqw.like(LuckyHunt::getName, luckyHunt.getName());
        }
        if (null != luckyHunt.getStartDate()) {
            lqw.eq(LuckyHunt::getStartDate, luckyHunt.getStartDate());
        }
        return super.list(lqw);
    }

}




