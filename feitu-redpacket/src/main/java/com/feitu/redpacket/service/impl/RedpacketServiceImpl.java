package com.feitu.redpacket.service.impl;

import com.baomidou.mybatisplus.core.toolkit.CollectionUtils;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.feitu.broadcast.rest.RoomRest;
import com.feitu.common.convert.BaseConvert;
import com.feitu.common.core.domain.entity.SysUserApp;
import com.feitu.common.core.domain.entity.SysUserInformation;
import com.feitu.common.core.redis.RedisCache;
import com.feitu.common.exception.RestAssert;
import com.feitu.common.utils.SecurityUtils;
import com.feitu.common.utils.SnowFlakeUtil;
import com.feitu.common.utils.StringUtils;
import com.feitu.common.utils.mylock.RedisDistributedLock;
import com.feitu.common.utils.zego.message.MessageBody;
import com.feitu.money.service.OrderService;
import com.feitu.redpacket.mapper.RedpacketMapper;
import com.feitu.redpacket.pojo.entity.Redpacket;
import com.feitu.redpacket.pojo.entity.RedpacketRecord;
import com.feitu.redpacket.pojo.vo.RedpacketVO;
import com.feitu.redpacket.rabbitmq.RedpacketCustomSender;
import com.feitu.redpacket.rabbitmq.dto.RedpacketMQDTO;
import com.feitu.redpacket.service.IRedpacketRecordService;
import com.feitu.redpacket.service.IRedpacketService;
import com.feitu.system.service.SysUserInformationService;
import com.google.common.collect.Lists;
import lombok.Data;
import lombok.EqualsAndHashCode;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.*;

/**
 * 发送红包Service业务层处理
 *
 * @author feitu
 * @date 2024-03-04
 */
@Service
public class RedpacketServiceImpl extends ServiceImpl<RedpacketMapper, Redpacket> implements IRedpacketService {

    @Autowired
    private RoomRest roomRest;
    @Autowired
    private OrderService orderService;

    @Autowired
    private IRedpacketRecordService redpacketRecordService;

    @Autowired
    private RedisCache redisCache;

    @Autowired
    private StringRedisTemplate stringRedisTemplate;

    @Autowired
    private SysUserInformationService sysUserInformationService;

    @Autowired
    private RedpacketCustomSender redpacketCustomSender;
    //红包池前缀
    private static final String RED_PACKET_POOL_PREFIX = "red_packet_pool_";
    private static final String RED_PACKET_RECEIVE_PREFIX = "red_packet_receive_";
    //红包随机分配影响因子,越小越平均
    @Value("${red-packet.allocation-factor}")
    private BigDecimal RED_PACKET_ALLOCATION_FACTOR;
    //最大红包阈值百分比
    @Value("${red-packet.max-percent}")
    private BigDecimal RED_PACKET_MAX_PERCENT;
    @Value("${red-packet.max-money}")
    private BigDecimal RED_PACKET_MAX_MONEY;

    /**
     * 查询发送红包
     *
     * @param id 发送红包主键
     * @return 发送红包
     */
    @Override
    public Redpacket selectRedpacketById(Long id) {
        return baseMapper.selectRedpacketById(id);
    }

    /**
     * 查询发送红包列表
     *
     * @param redpacket 发送红包
     * @return 发送红包
     */
    @Override
    public List<Redpacket> selectRedpacketList(Redpacket redpacket) {
        return baseMapper.selectRedpacketList(redpacket);
    }

    /**
     * 新增发送红包
     *
     * @param redpacket 发送红包
     * @return 结果
     */
    @Override
    public Long insertRedpacket(Redpacket redpacket) {
        RestAssert.nonNull(redpacket, "入参不能为空!");
        RestAssert.fail(null == redpacket.getMoney() || redpacket.getMoney().compareTo(BigDecimal.ZERO) <= 0, "红包金额不能为空且必须大于零!");
        RestAssert.fail(redpacket.getMoney().compareTo(RED_PACKET_MAX_MONEY) > 0,"红包最大为999个胡萝卜!");
        RestAssert.fail(0 != redpacket.getMoney().scale(),"只能为整数个胡萝卜");
        RestAssert.nonNull(redpacket.getPayType(), "支付类型不能为空!");
        RestAssert.nonNull(redpacket.getRoomId(), "直播间id不能空!");
        RestAssert.nonNull(redpacket.getPacketType(), "红包类型不能为空!");
        RestAssert.fail(null == redpacket.getNum() || redpacket.getNum() <= 0, "红包数量不能为空且必须大于零!");
        RestAssert.fail(new BigDecimal(redpacket.getNum()).compareTo(redpacket.getMoney()) > 0, "红包数必须小于钱数!");
        //口令红包
        RestAssert.fail(0 == redpacket.getPacketType() && StringUtils.isBlank(redpacket.getPassword()), "口令不能为空!");
        if (0 == redpacket.getPacketType()) {
            Redpacket one = super.getOne(Wrappers.<Redpacket>lambdaQuery()
                    .eq(Redpacket::getRoomId, redpacket.getRoomId())
                    .eq(Redpacket::getExpired, 0)
                    .eq(Redpacket::getPacketType, 0)
                    .eq(Redpacket::getPassword, redpacket.getPassword()));
            RestAssert.isNull(one, "该房间未过期的口令为:(" + redpacket.getPassword() + ")的红包已存在!");
        }
        RestAssert.fail(!canPay(redpacket.getPayType(), redpacket.getMoney()), redpacket.getPayType() == 0 ? "胡萝卜不足,请充值!" : "小胡萝卜不足,请充值!");
        redpacket.setUserId(SecurityUtils.getUserId());
        //订单id
        redpacket.setCTime(new Date());
        super.save(redpacket);
        Long orderId = redpacket.getId();
        //扣款
        switch (redpacket.getPayType()) {
            case 0:
                orderService.minusDiamond(redpacket.getUserId(), redpacket.getMoney(), "redpacket", String.valueOf(orderId), "", DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss").format(LocalDateTime.now()), 0L);
                break;
            case 1:
                orderService.editCoin(redpacket.getUserId(), redpacket.getMoney(), 1L, orderId, DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss").format(LocalDateTime.now()));
        }
        //生成红包奖池
        generateRedPacketPool(orderId, redpacket.getMoney().intValue(), redpacket.getNum());
        try {
            if (redpacket.getPacketType() == 2){
                redpacketCustomSender.sendMsg(orderId,120000L);
            }else {
                redpacketCustomSender.sendMsg(orderId,60000L);
            }
        }catch (Exception e){
            e.printStackTrace();
        }
        return orderId;
    }

    /**
     * 红包过期
     *
     * @param id 红包id
     * @return
     */
    @Override
    public boolean expired(Long id) {
        RestAssert.nonNull(id, "主键不能为空!");
        Redpacket dbRecord = super.getById(id);
        RestAssert.nonNull(dbRecord, "数据不存在!");
        //更新数据
        Redpacket newRecord = new Redpacket();
        newRecord.setId(id);
        newRecord.setExpired(1);
        newRecord.setUTime(new Date());
        newRecord.setExpireTime(new Date());
        //查看红包是否抢空
        List<Integer> cacheList = redisCache.getCacheList(RED_PACKET_POOL_PREFIX + id);
        redisCache.deleteObject(RED_PACKET_POOL_PREFIX + id);
        if (CollectionUtils.isEmpty(cacheList)) {
            return super.updateById(newRecord);
        }
        //没抢空,返还金额
        int money = cacheList.stream().mapToInt(Integer::intValue).sum();
        switch (dbRecord.getPayType()) {
            //兔币
            case 0:
                orderService.addDiamond(dbRecord.getUserId(), new BigDecimal(money), "redpacket", String.valueOf(id), "红包返还", DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss").format(LocalDateTime.now()), 3L);
                break;
            case 1:
                orderService.editCoin(dbRecord.getUserId(), new BigDecimal(money), 2L, dbRecord.getId(), DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss").format(LocalDateTime.now()), dbRecord.getRoomId());
                break;
        }
        return super.updateById(newRecord);
    }

    private void generateRedPacketPool(Long orderId, Integer money, Integer num) {
        RestAssert.fail(money <= 0 || num <= 0, "红包总数和红包金额必须大于0");
        List<Integer> luckyMoneyList = new ArrayList<>();
        if (num == 1) {
            luckyMoneyList.add(money);
            insertPool(orderId, luckyMoneyList);
            return;
        }
        Random random = new Random();
        // 首先确保每个红包至少获得1元
        int remainingAmount = money - num;
        int maxAmount = (RED_PACKET_MAX_PERCENT.multiply(new BigDecimal(money))).intValue();
        //分配保底红包
        for (int i = 0; i < num; i++) {
            luckyMoneyList.add(1);
        }
        //当剩余金额大于0
        int index = 0;
        while (remainingAmount > 0) {
            //随机产生一个金额
            int max = (RED_PACKET_ALLOCATION_FACTOR.multiply(new BigDecimal(remainingAmount))).intValue();
            if (max == 0) {
                max = remainingAmount;
            }
            int red = random.nextInt(max) + 1;
            Integer integer = luckyMoneyList.get(index);
            integer += red;
            while (integer > maxAmount) {
                index++;
                if (index >= num) {
                    index = 0;
                }
                integer = luckyMoneyList.get(index);
                integer += red;
            }
            luckyMoneyList.set(index, integer);
            remainingAmount -= red;
            index++;
            if (index >= num) {
                index = 0;
            }
        }
        // 随机打乱红包金额的顺序
        Collections.shuffle(luckyMoneyList);
        insertPool(orderId, luckyMoneyList);
    }

    private void insertPool(Long orderId, List<Integer> luckyMoneyList) {
        redisCache.setCacheList(RED_PACKET_POOL_PREFIX + orderId, luckyMoneyList);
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

    @Override
    @Transactional(rollbackFor = Exception.class)
    public RedpacketVO receive(Long id) {
        RestAssert.nonNull(id, "id不能为空!");
        Redpacket dbRecord = super.getById(id);
        RestAssert.nonNull(dbRecord, "记录不存在!");
        SysUserInformation currentUser = SecurityUtils.getLoginUser().getSysUserApp().getSysUserInformation();
        Long userId = currentUser.getId();
        RedpacketVO vo = new RedpacketVO();
        vo.setAvatar(currentUser.getAvatar());
        vo.setNickName(currentUser.getNickName());
        vo.setCollectUserId(currentUser.getId());
        RedpacketRecord one = redpacketRecordService.getOne(Wrappers.<RedpacketRecord>lambdaQuery()
                .eq(RedpacketRecord::getRedpacketId, id)
                .eq(RedpacketRecord::getCollectUserId, userId));
        if (dbRecord.getExpired() == 1) {
            if (Objects.nonNull(one)){
                vo.setMessage(one.getCollectMoney().intValue() +"胡萝卜");
                return vo;
            }
            int count = redpacketRecordService.count(Wrappers.<RedpacketRecord>lambdaQuery()
                    .eq(RedpacketRecord::getRedpacketId, id));
            if (count < dbRecord.getNum()){
                vo.setMessage("红包已过期");
                return vo;
            }
            vo.setMessage("红包已经被抢完了");
            return vo;
        }
        RedisDistributedLock lock = new RedisDistributedLock(stringRedisTemplate, "redpacket:" + id);
        lock.lock();
        Integer money;
        Random random = new Random();
        Integer expired = 0;
        try {
            List<Integer> cacheList = redisCache.getCacheList(RED_PACKET_POOL_PREFIX + id);
            List<Long> receiveList = redisCache.getCacheList(RED_PACKET_RECEIVE_PREFIX + id);
            if(CollectionUtils.isNotEmpty(receiveList) && receiveList.contains(userId)){
                vo.setMessage(one.getCollectMoney().intValue() +"胡萝卜");
                return vo;
            }
            if (CollectionUtils.isEmpty(cacheList)){
                vo.setMessage("红包已经被抢完了");
                return vo;
            }
            int index = random.nextInt(cacheList.size());
            money = cacheList.get(index);
            cacheList.remove(index);
            redisCache.deleteObject(RED_PACKET_POOL_PREFIX + id);
            redisCache.setCacheList(RED_PACKET_RECEIVE_PREFIX + id, Lists.newArrayList(userId));
            vo.setMessage(money + "胡萝卜");
            if (CollectionUtils.isNotEmpty(cacheList)) {
                redisCache.setCacheList(RED_PACKET_POOL_PREFIX + id, cacheList);
            } else {
                redisCache.deleteObject(RED_PACKET_RECEIVE_PREFIX + id);
                expired = 1;
                //发送房间系统消息
                SysUserInformation sysUserInformation = sysUserInformationService.getById(dbRecord.getUserId());
                MessageBody messageBody = new MessageBody();
                messageBody.setMessage(sysUserInformation.getNickName() + "的红包已被领完!");
                CloseRedpacket closeRedpacket = new CloseRedpacket();
                closeRedpacket.setType(100);
                closeRedpacket.setNickName(sysUserInformation.getNickName());
                closeRedpacket.setRedpacketId(id);
                messageBody.setExtendedData(closeRedpacket.toJson());
                Map<String, Object> map = new HashMap<>();
                map.put("FromUserId", dbRecord.getUserId().toString());
                map.put("RoomId", dbRecord.getRoomId().toString());
                map.put("MessageType", 1L);
                map.put("Priority", 3L);
                map.put("MessageBody", messageBody);
                roomRest.sendRoomSysMsg(dbRecord.getRoomId(), dbRecord.getUserId(), map);
            }
        } finally {
            lock.unlock();
        }
        switch (dbRecord.getPayType()) {
            //兔币
            case 0:
                orderService.addDiamond(userId, new BigDecimal(money), "redpacket", String.valueOf(id), "红包获得", DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss").format(LocalDateTime.now()), 3L);
                break;
            case 1:
                orderService.editCoin(userId, new BigDecimal(money), 2L, dbRecord.getId(), DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss").format(LocalDateTime.now()), dbRecord.getRoomId());
                break;
            default:
                RestAssert.fail("支付方式错误!");
        }
        RedpacketMQDTO mqdto = new RedpacketMQDTO();
        mqdto.setId(id);
        mqdto.setExpired(expired);
        try {
            redpacketCustomSender.sendMsg(mqdto);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
        redpacketRecordService.record(id, userId, BigDecimal.valueOf(money));
        return vo;
    }

    @Data
    public static class CloseRedpacket extends BaseConvert {
        private Integer type;
        private Long redpacketId;
        private String nickName;
    }

}
