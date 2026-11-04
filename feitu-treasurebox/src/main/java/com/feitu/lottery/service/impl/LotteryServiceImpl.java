package com.feitu.lottery.service.impl;

import com.alibaba.fastjson.JSON;
import com.feitu.common.constant.BaseConstans;
import com.feitu.common.core.domain.entity.SysUserInformation;
import com.feitu.common.core.redis.RedisCache;
import com.feitu.common.domain.GiftGiftForm;
import com.feitu.common.domain.MessageInfo;
import com.feitu.common.exception.BusinessException;
import com.feitu.common.exception.MiaoYuAssert;
import com.feitu.common.exception.ResponseCode;
import com.feitu.common.utils.DateUtils;
import com.feitu.common.utils.SecurityUtils;
import com.feitu.common.utils.SnowFlakeUtil;
import com.feitu.common.utils.zego.message.MessageBody;
import com.feitu.common.utils.zego.message.RequestParamVO;
import com.feitu.gift.domain.GiftAnchorProportion;
import com.feitu.gift.domain.GiftBackpack;
import com.feitu.gift.domain.GiftGift;
import com.feitu.gift.domain.form.BoxGiftFrom;
import com.feitu.gift.domain.form.HallGuildForm;
import com.feitu.gift.mapper.GiftGiftMapper;
import com.feitu.gift.rabbitmq.GiftCustomSender;
import com.feitu.gift.service.IGiftAnchorProportionService;
import com.feitu.gift.service.IGiftBackpackService;
import com.feitu.gift.service.IGiftGiftService;
import com.feitu.lottery.config.GameRabbitmqConfig;
import com.feitu.lottery.constant.LotteryParamConstant;
import com.feitu.lottery.domain.*;
import com.feitu.lottery.exception.DrawException;
import com.feitu.lottery.service.IlotteryService;
import com.feitu.money.service.OrderService;
import com.feitu.system.mapper.SysUserInformationMapper;
import com.feitu.system.service.SysUserInformationService;
import com.feitu.treasurebox.domain.BoxVO;
import com.feitu.treasurebox.domain.Boxgift;
import com.feitu.treasurebox.domain.Treasurebox;
import com.feitu.treasurebox.mapper.BoxgiftMapper;
import com.feitu.treasurebox.mapper.BoxrecordMapper;
import com.feitu.treasurebox.mapper.TreasureboxMapper;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.task.TaskExecutor;
import org.springframework.data.redis.core.HashOperations;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.text.SimpleDateFormat;
import java.util.*;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.stream.Collectors;

/**
 * 宝箱抽奖(有多余代码后期可能会用)
 */
@Service
public class LotteryServiceImpl implements IlotteryService {
    @Autowired
    private BoxgiftMapper boxgiftMapper;
    @Autowired
    private RedisCache redisCache;
    @Autowired
    private TaskExecutor taskExecutor;
    @Autowired
    private BoxrecordMapper boxrecordMapper;
    @Autowired
    private TreasureboxMapper treasureboxMapper;
    @Autowired
    private IGiftGiftService giftGiftService;
    @Autowired
    private RabbitTemplate rabbitTemplate;
    @Autowired
    private OrderService orderService;
    @Autowired
    private SysUserInformationMapper sysUserInformationMapper;
    @Autowired
    private GiftGiftMapper giftGiftMapper;
    @Autowired
    private IGiftBackpackService giftBackpackService;
    @Autowired
    private RedisTemplate redisTemplate;
    @Autowired
    private SysUserInformationService sysUserInformationService;
    private ConcurrentLinkedQueue<List<Boxgift>> prizePoolQueue = new ConcurrentLinkedQueue<>(); // 队列保存奖池

    @Autowired
    private IGiftAnchorProportionService giftAnchorProportionService;
//    private List<Boxgift> originalPrizePool = new ArrayList<>(); // 保存初始后奖池的副本
//    private Lock lock = new ReentrantLock();

    @Autowired
    private GiftCustomSender customSender;


//    /**
//     * 用原始奖池生成新的奖池(保留)
//     *
//     * @param previousPrizePool:礼物集合
//     * @param id:宝箱id
//     */
//    private void generateNewPrizePool(List<Boxgift> previousPrizePool, Long id) {
//        List<Boxgift> newPrizePool = clonePrizePool(previousPrizePool);
//        updateQueueAndRedis(newPrizePool, id);
//    }

//    /**
//     * 奖池消耗
//     * 备用
//     * @param id:宝箱id
//     * @return
//     */
//    public List<Boxgift> consumePrizePool(Long id) {
//        List<Boxgift> currentPrizePool = prizePoolQueue.poll();
//        // 如果队列中的奖池为空，则从redis中取出
//        if (currentPrizePool == null || currentPrizePool.isEmpty()) {
//            currentPrizePool = redisCache.getCacheList(LotteryParamConstant.PRIZE_POOL_PREFIX + id);
//            if (currentPrizePool == null || currentPrizePool.isEmpty()) {
//                return null;
//            }
//        }
//        // 如果队列为空则使用原始生成奖池的方法生成一份
//        if (prizePoolQueue.isEmpty()) {
//            taskExecutor.execute(() -> generateNewPrizePool(originalPrizePool, id));
//        }
//
//        return currentPrizePool;
//    }

    /**
     * 复制奖池
     *
     * @param original 奖品集合
     * @return
     */
    private List<Boxgift> clonePrizePool(List<Boxgift> original) {
        // 保留被消耗掉的奖池，进行复制
        List<Boxgift> clone = new ArrayList<>(original);
        return clone;
    }

    /**
     * 奖池初始化
     *
     * @param id:宝箱id
     */
    public void initializePrizePool(Long id) {
        // TODO 中高级宝箱礼物概率
        if (id == 6 || id == 7 || id == 8) {
            if (redisCache.getCacheList(LotteryParamConstant.PRIZE_POOL_PREFIX + id).size() != 0) {
                redisCache.deleteObject(LotteryParamConstant.PRIZE_POOL_PREFIX + id);
                redisCache.deleteObject(LotteryParamConstant.PRIZE_POOL_INTERNAL_PREFIX + id);
            }
            List<Boxgift> boxgifts = boxgiftMapper.selectByMiddle(id);
            // 创建奖池
            List<Boxgift> prizePool = createPrizePool(boxgifts, id);
            // 新奖池放到redis和队列中
            updateQueueAndRedis(prizePool, id);
        }
    }

    public List<Boxgift> initializePrizePool(TresureboxDTO tresureboxDTO) {
        List<Boxgift> boxgifts = boxgiftMapper.selectByMiddle(tresureboxDTO.getId());
        // 创建奖池
        return createPrizePool(boxgifts, tresureboxDTO.getId());
    }

    /**
     * 创建奖池
     *
     * @param boxgifts:礼物集合
     * @return
     */
    private List<Boxgift> createPrizePool(List<Boxgift> boxgifts, Long id) {
        // 奖池容量2000
//        Integer poolSize = LotteryParamConstant.FINAL_PRIZE_POOL;
        Integer poolSize = 0;
        if (id.equals(6L)) {
            poolSize = 200;
        } else if (id.equals(7L)) {
            poolSize = 500;
        } else {
            poolSize = 500;
        }

        // 根据宝箱中礼物的概率配比将礼物放到奖池中
        Integer finalPoolSize = poolSize;
        List<Boxgift> prizePool = boxgifts
                .stream()
                .flatMap(boxgift ->
//                        Collections.nCopies((int) (poolSize * boxgift.getProbability().doubleValue()),
                        // 奖池容量 * 礼物概率
                        Collections.nCopies((new BigDecimal(finalPoolSize).multiply(boxgift.getProbability())).intValue(),
                                        boxgift)
                                .stream())
                .collect(Collectors.toList());
//        List<Boxgift> prizePool = new ArrayList<>();
//        for (Boxgift boxgift1 : boxgifts) {
//            Integer prizeCount = (int) (poolSize *  boxgift1.getProbability().doubleValue());
//            for (Integer i = 0; i < prizeCount; i++) {
//                prizePool.add(boxgift1);
//            }
//        }
        // 打乱顺序
        Collections.shuffle(prizePool);
        return prizePool;
    }

    /**
     * 将奖池放到redis和队列中
     *
     * @param prizePool 低、中、高级宝箱奖池
     * @param id:宝箱id
     */
    private void updateQueueAndRedis(List<Boxgift> prizePool, Long id) {
        // 如果奖池数量大于3则删除一个奖池
//        if (prizePoolQueue.size() >= 3) {
//            prizePoolQueue.poll();
//            redisCache.deleteObject(LotteryParamConstant.PRIZE_POOL_PREFIX + id);
//        }
//        prizePoolQueue.offer(prizePool);
        redisCache.setCacheList(LotteryParamConstant.PRIZE_POOL_PREFIX + id, prizePool);
        redisCache.setCacheList(LotteryParamConstant.PRIZE_POOL_INTERNAL_PREFIX + id, prizePool);
    }

    /**
     * 抽奖接口
     *
     * @param tresureboxDTO:前端传来参数 userId:抽奖用户id
     *                             id:宝箱id
     *                             roomId:房间id
     *                             anchorId:主播id
     *                             debutLogId:开播id
     *                             roomType:房间类型
     *                             state:送礼方式
     *                             payMethod:支付方式
     *                             boxNum：宝箱个数
     * @return
     */
    @Override
    @Transactional
    public BoxGiftDTO doDrawPrize(TresureboxDTO tresureboxDTO) {
        List<Long> anchorIds = tresureboxDTO.getAnchors().stream().map(a -> a.getAnchorId()).collect(Collectors.toList());
        List<Long> longs = giftGiftMapper.selectWhite();
        if (!longs.contains(tresureboxDTO.getUserId())) {
            MiaoYuAssert.isNull(anchorIds.stream().filter(id -> id.equals(tresureboxDTO.getUserId())).collect(Collectors.toList()), ResponseCode.RESPONSE_CODE_40038);
        }
        Map<String, Object> map = roomBox(tresureboxDTO);
        BoxGiftDTO vos = (BoxGiftDTO) map.get("boxGiftDTO");
        for (Anchors anchor : vos.getAnchors()) {
            for (Boxgift boxgift : anchor.getGiftGift()) {
                if (boxgift.getGiftPrice().compareTo(new BigDecimal(BaseConstans.GIFT_THIRTY_THOUSAND)) >= 0) {
                    MessageInfo messageInfo = new MessageInfo();
                    messageInfo.setUserName(SecurityUtils.getLoginUser().getSysUserApp().getSysUserInformation().getNickName());
                    MessageBody messageBody = new MessageBody();
                    messageInfo.setGiftName(boxgift.getGiftName());
                    messageInfo.setBoxName(boxgift.getTreasurebox().getBoxName());
                    messageInfo.setNumber(boxgift.getGiftNumber());
                    messageInfo.setImg(boxgift.getGiftPic());
                    messageInfo.setType(3);
                    messageBody.setMessage(JSON.toJSONString(messageInfo));
                    RequestParamVO requestParamVO = new RequestParamVO();
                    // 发送广播消息
                    requestParamVO.setFromUserId(tresureboxDTO.getUserId().toString());
                    requestParamVO.setMessageType(1L);
                    requestParamVO.setMessageBody(messageBody);
                    Map<String, Object> messageMap = new HashMap<>();
                    messageMap.put("FromUserId", requestParamVO.getFromUserId());
                    messageMap.put("MessageType", requestParamVO.getMessageType());
                    messageMap.put("MessageBody", requestParamVO.getMessageBody());
                    customSender.sendZEGOMessage(messageMap);
                }
            }
        }


        return vos;
    }

    @Override
    public int doBoxKnapsack(KnapsackBoxDTO knapsackBoxDTO) {
        try {
            SysUserInformation sysUserInformation = SecurityUtils.getLoginUser().getSysUserApp().getSysUserInformation();
            // 扣款
            Treasurebox treasurebox = treasureboxMapper.selectTreasureboxById(knapsackBoxDTO.getId());
            String string = SnowFlakeUtil.getSnowFlakeId().toString();
            Date date = new Date();
            String format = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").format(date);
            int zero = 0;
            try {
                zero = orderService.minusDiamond(sysUserInformation.getId(), treasurebox.getTreasureboxPrice().multiply(new BigDecimal(knapsackBoxDTO.getBoxNum())), "box", string, null, format, 0L);
            } catch (Exception e) {
                throw new RuntimeException(e);
            }
            MiaoYuAssert.insufficient(zero, ResponseCode.RESPONSE_CODE_40029);
            TresureboxDTO tresureboxDTO = new TresureboxDTO();
            tresureboxDTO.setUserId(sysUserInformation.getId());
            tresureboxDTO.setAnchorIds(Arrays.asList(sysUserInformation.getId()));
            tresureboxDTO.setBoxNum(knapsackBoxDTO.getBoxNum());
            tresureboxDTO.setPayMethod(knapsackBoxDTO.getPayMethod());
            tresureboxDTO.setId(knapsackBoxDTO.getId());
            Map<String, Object> map = knapsackBox(tresureboxDTO);
            Object obj = map.get("vos");
            List<BoxVO> vos = null;
            if (obj instanceof List) {
                vos = (List<BoxVO>) obj;
            } else {
                vos = new ArrayList<>();
            }

            // 整理vos
            Map<Long, BoxVO> boxVOMap = new HashMap<>();
            for (BoxVO vo : vos) {
                BoxVO boxVO = boxVOMap.get(vo.getGiftId());
                if (boxVO != null) {
//                    boxVO.setGiftPrice(boxVO.getGiftPrice().add(vo.getGiftPrice()));
                    boxVO.setGiftNumber(boxVO.getGiftNumber() + 1);
                    boxVOMap.put(vo.getGiftId(), boxVO);
                } else {
                    boxVOMap.put(vo.getGiftId(), vo);
                }
            }
            List<BoxVO> boxVOS = new ArrayList<>(boxVOMap.values());
            // 写入背包
            for (BoxVO boxVO : boxVOS) {
                GiftBackpack giftBackpack1 = giftBackpackService.selectGift(boxVO.getGiftId(), boxVO.getUserId());
                if (Objects.nonNull(giftBackpack1)) {
                    giftBackpack1.setGiftNum(boxVO.getGiftNumber().longValue() + giftBackpack1.getGiftNum());
                    giftBackpackService.updateGift(giftBackpack1);
                } else {
                    treasureboxMapper.insertGift(boxVO);
                }
            }
            sysUserInformationService.increaseWealthValue(sysUserInformation.getId(), treasurebox.getTreasureboxPrice().multiply(new BigDecimal(knapsackBoxDTO.getBoxNum())).longValue());//增加财富值
            redisTemplate.opsForHash().put("BOX_RESULT:" + sysUserInformation.getId().toString(), sysUserInformation.getId().toString(), boxVOS);
        } catch (Exception e) {
            e.printStackTrace();
            throw new DrawException(e.hashCode(), e.getMessage());
        }

        return 1;
    }

    @Override
    public Map<String, Object> getKnapsackLotteryList() {
        List<Treasurebox> treasurebox = treasureboxMapper.getTreasurebox();
        List<GiftGiftForm> giftGiftForms = giftBackpackService.selectUserBack(SecurityUtils.getUserId());
        Long sum = 0L;
        if (giftGiftForms.size() != 0) {
            sum = giftGiftForms.stream().mapToLong(g -> g.getGiftDiamond().longValue() * g.getGiftNumber()).sum();
        }
//        int sum = giftGiftForms.stream().mapToInt(g -> (g.getGiftDiamond().intValue() * g.getGiftNumber().intValue())).sum();
        KnapsackLottery knapsackLottery = new KnapsackLottery(treasurebox, giftGiftForms);
        HashMap<String, Object> map = new HashMap<>();
        map.put("knapsackLottery", knapsackLottery);
        map.put("totalPrice", sum);
        return map;
    }

    @Override
    public List<BoxVO> boxResult() {
        Long userId = SecurityUtils.getUserId();
        Object o = redisTemplate.opsForHash().get("BOX_RESULT:" + userId.toString(), userId.toString());
        List<BoxVO> list = null;
        if (o instanceof List) {
            list = (List<BoxVO>) o;
        } else {
            list = new ArrayList<>();
        }
        return list;
    }

    public Map<String, Object> knapsackBox(TresureboxDTO tresureboxDTO) {
        // 从reids中将对应奖池取出来
        List<Boxgift> currentPrizePool = redisCache.getCacheList(LotteryParamConstant.PRIZE_POOL_PREFIX + tresureboxDTO.getId());
        // 如果奖池容量小或者等于1则初始化该奖池，并放到redis中
        if (currentPrizePool.size() <= tresureboxDTO.getBoxNum()) {
            initializePrizePool(tresureboxDTO.getId());
            currentPrizePool = redisCache.getCacheList(LotteryParamConstant.PRIZE_POOL_PREFIX + tresureboxDTO.getId());
        }
        BoxGiftFrom boxgiftVO = new BoxGiftFrom();
        Long userId = SecurityUtils.getUserId();
        // 根据宝箱id查询对应宝箱
        Treasurebox treasurebox = treasureboxMapper.selectTreasureboxById(tresureboxDTO.getId());
        Random random = new Random();
        List<BoxVO> vos = new ArrayList<>();
        List<Long> ids = new ArrayList<>();
        // 抽奖逻辑
        List<Boxgift> finalCurrentPrizePool = currentPrizePool;
        List<BoxGiftFrom> boxGiftFroms = new ArrayList<>();
        Long anchorId = tresureboxDTO.getUserId();
        for (int i = 0; i < tresureboxDTO.getBoxNum(); i++) {
            int index = random.nextInt(finalCurrentPrizePool.size());
            Boxgift prize = finalCurrentPrizePool.get(index);
            // 抽中该位置之后将该位置删除
            finalCurrentPrizePool.remove(index);
            // 构建返回值
            boxgiftVO.setGiftId(prize.getId());
            boxgiftVO.setPic(prize.getGiftPic());
            boxgiftVO.setGiftPrice(prize.getGiftPrice());
            boxgiftVO.setName(prize.getGiftName());
            boxgiftVO.setGiftSvg(prize.getGiftPicture());
            boxgiftVO.setDebutLogId(tresureboxDTO.getDebutLogId());
            ids.clear();
            ids.add(anchorId);
            boxgiftVO.setAnchorIds(ids);
            boxgiftVO.setRoomId(tresureboxDTO.getRoomId());
            boxgiftVO.setUserId(tresureboxDTO.getUserId());
            boxgiftVO.setBoxPrice(treasurebox.getTreasureboxPrice());
            boxgiftVO.setState(tresureboxDTO.getState());
            boxgiftVO.setRoomType(tresureboxDTO.getRoomType());
            boxgiftVO.setPayMethod(tresureboxDTO.getPayMethod());
            boxgiftVO.setBoxName(treasurebox.getBoxName());
            String nickName = sysUserInformationMapper.findNickName(anchorId);
            String userName = sysUserInformationMapper.findNickName(tresureboxDTO.getUserId());
            BoxVO boxVO = new BoxVO();
            GiftGift giftGift = giftGiftMapper.selectGiftGiftById(boxgiftVO.getGiftId());
            boxVO.setNickName(nickName);
            boxVO.setBoxPrice(boxgiftVO.getBoxPrice());
            boxVO.setName(boxgiftVO.getName());
            boxVO.setPic(boxgiftVO.getPic());
            boxVO.setState(boxgiftVO.getState());
            boxVO.setGiftId(boxgiftVO.getGiftId());
            boxVO.setBoxName(treasurebox.getBoxName());
            boxVO.setGiftSvg(boxgiftVO.getGiftSvg());
            boxVO.setAnchorId(anchorId);
            boxVO.setRoomId(boxgiftVO.getRoomId());
            boxVO.setDebutLogId(boxgiftVO.getDebutLogId());
            boxVO.setRoomType(boxgiftVO.getRoomType());
            boxVO.setPayMethod(boxgiftVO.getPayMethod());
            boxVO.setGiftKindId(boxgiftVO.getGiftKindId());
            boxVO.setUserId(boxgiftVO.getUserId());
            boxVO.setGiftLevel(giftGift.getGiftLevel());
            boxVO.setRetShow(userName + "送给了" + nickName + treasurebox.getBoxName() + "宝箱，里面开启了" + boxgiftVO.getName());
            boxVO.setGiftNumber(1);
            boxVO.setGiftPrice(giftGift.getGiftDiamond());
            vos.add(boxVO);
            // 发送消息到消息队列
            RabbitMessage rabbitMessage = new RabbitMessage(tresureboxDTO.getId(), userId, prize, treasurebox, tresureboxDTO, anchorId);
            rabbitTemplate.convertAndSend(GameRabbitmqConfig.TREASUREBOX_GAME_QUEUE, rabbitMessage);
            boxGiftFroms.add(boxgiftVO);


        }
        // 构建返回结果  keyouhua
        // 如果抽完之后空了，则将该奖池初始化
        if (currentPrizePool.isEmpty()) {
            initializePrizePool(tresureboxDTO.getId());
        } else {
            redisCache.deleteObject(LotteryParamConstant.PRIZE_POOL_PREFIX + tresureboxDTO.getId());
            redisCache.setCacheList(LotteryParamConstant.PRIZE_POOL_PREFIX + tresureboxDTO.getId(), finalCurrentPrizePool);
        }

        Map<String, Object> map = new HashMap<>();
        map.put("vos", vos);
        map.put("boxGiftFroms", boxGiftFroms);
        return map;
    }

    public Map<String, Object> roomBox(TresureboxDTO tresureboxDTO) {
        // 从reids中将对应奖池取出来
        List<Boxgift> currentPrizePool = redisCache.getCacheList(LotteryParamConstant.PRIZE_POOL_PREFIX + tresureboxDTO.getId());
        List<Long> temporaryUserIds = treasureboxMapper.selectTemporary();
        int temp = 0;
        if (temporaryUserIds.contains(tresureboxDTO.getUserId())) { // 特殊账户，进入另外的队列
            currentPrizePool = redisCache.getCacheList(LotteryParamConstant.PRIZE_POOL_INTERNAL_PREFIX + tresureboxDTO.getId());
            temp = 1;
        }
        // 如果奖池容量小或者等于1则初始化该奖池，并放到redis中
//        if (currentPrizePool.size() <= tresureboxDTO.getAnchors().size() || currentPrizePool.size() <= tresureboxDTO.getBoxNum()) {
//            initializePrizePool(tresureboxDTO.getId());
//            currentPrizePool = redisCache.getCacheList(LotteryParamConstant.PRIZE_POOL_PREFIX + tresureboxDTO.getId());
//        }
//        if (currentPrizePool.size() <= tresureboxDTO.getBoxNum().intValue()) {
//            MiaoYuAssert.isZero(BaseConstans.CONSTANT_ZERO, ResponseCode.RESPONSE_CODE_400);
//        }
        Long userId = tresureboxDTO.getUserId();
        // 根据宝箱id查询对应宝箱
        Treasurebox treasurebox = treasureboxMapper.selectTreasureboxById(tresureboxDTO.getId());
        BigDecimal multiply = null;
        BigDecimal coin = orderService.findCoin(userId);
        BigDecimal bigDecimal = orderService.userDiamondQuery(userId);
        multiply = treasurebox.getTreasureboxPrice().multiply(new BigDecimal(tresureboxDTO.getBoxNum()));
        multiply = multiply.multiply(new BigDecimal(tresureboxDTO.getAnchors().size()));
        redisTemplate.opsForZSet().incrementScore(BaseConstans.BaseGift.GIFT_REDIS_BILLBOARD + tresureboxDTO.getDebutLogId().toString() + ":" + tresureboxDTO.getDebutLogId().toString(), tresureboxDTO.getUserId().toString(), multiply.longValue());
        if (tresureboxDTO.getPayMethod().intValue() == 1) {
            if (bigDecimal.intValue() < multiply.intValue() && coin.intValue() >= multiply.intValue()) {
                MiaoYuAssert.isBoolean(true
                        , ResponseCode.RESPONSE_CODE_40042);
            }
            if (bigDecimal.intValue() < multiply.intValue() && coin.intValue() < multiply.intValue()) {
                MiaoYuAssert.insufficient(-1, ResponseCode.RESPONSE_CODE_40033);
            }
        }

        // 抽奖逻辑 currentPrizePool 奖池
        List<Boxgift> finalCurrentPrizePool = currentPrizePool;
        List<BoxGiftFrom> boxGiftFroms = new ArrayList<>();
        BoxGiftDTO boxGiftDTO = new BoxGiftDTO();
        boxGiftDTO.setTreasurebox(treasurebox);
        List<Anchors> anchorss = new ArrayList<>();

        Date nowDate = DateUtils.getNowDate();
        String format = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").format(nowDate);
        for (Anchors anchor : tresureboxDTO.getAnchors()) {
            int size = finalCurrentPrizePool.size();
            if (size <= tresureboxDTO.getBoxNum().intValue()) {
                List<Boxgift> boxgifts = initializePrizePool(tresureboxDTO);
                finalCurrentPrizePool.addAll(boxgifts);
//                initializePrizePool(tresureboxDTO.getId()); // finalCurrentPrizePool 是之前有的，全部消耗掉， 从新的中拿出
//                int surplus = tresureboxDTO.getBoxNum().intValue()-size; //需要开的 这一批剩下的
//                currentPrizePool = redisCache.getCacheList(LotteryParamConstant.PRIZE_POOL_PREFIX + tresureboxDTO.getId());

            }
            List<GiftAnchorProportion> giftAnchorProportions = giftAnchorProportionService.selectGiftAnchorProportionList(new GiftAnchorProportion());// 所有的抽成比例
            HallGuildForm hallGuildForm = giftGiftMapper.selectHallGuild(tresureboxDTO.getRoomId()); // 厅主和公会主
            MiaoYuAssert.isNotNull(hallGuildForm, ResponseCode.RESPONSE_CODE_400);
            Long id = anchor.getAnchorId();
            Long guild = giftGiftMapper.getBroadcastMemberGuild(id); // 主播公会
            int zero = 0;
            Long snowFlakeId = SnowFlakeUtil.getSnowFlakeId();
            Anchors anchors = new Anchors();
            Collections.shuffle(finalCurrentPrizePool); // 将保底池打乱
            List<Boxgift> boxgifts = finalCurrentPrizePool.subList(0, tresureboxDTO.getBoxNum().intValue());//用户中的,单个主播所开出的礼物
            Map<Long, List<Boxgift>> collect = boxgifts.stream().collect(Collectors.groupingBy(Boxgift::getId));
            System.out.println(collect);
            List<Boxgift> giftDTOS = new ArrayList<>();
            collect.entrySet().stream().forEach(c -> {
                List<Boxgift> value = c.getValue();
                Boxgift boxgift = value.get(0);
                boxgift.setGiftNumber(value.size());
                giftDTOS.add(boxgift);
            });
            anchors.setGiftGift(giftDTOS);
            anchors.setAnchorId(id);
            String nickName = sysUserInformationMapper.findNickName(anchor.getAnchorId()); // 主播昵称
//            BoxVO boxVO = new BoxVO();
//            GiftGift giftGift = giftGiftMapper.selectGiftGiftById(collect.get());
//            boxVO.setRetShow(userName + "送给了" + nickName + treasurebox.getBoxName() + "宝箱，里面开启了" + boxgiftVO.getName());
//            vos.add(boxVO);
            // 发送消息到消息队列
//            boxGiftFroms.add(boxgiftVO);
            StringBuilder msg = new StringBuilder(tresureboxDTO.getUserName() +
                    " 送给了 " + nickName + " " + tresureboxDTO.getBoxNum() + "个" + treasurebox.getBoxName() + "宝箱,开启了");
            BigDecimal giftTotalValue = new BigDecimal(0);
            for (Boxgift boxgift : anchors.getGiftGift()) {
                msg.append(boxgift.getGiftName() + "X" + boxgift.getGiftNumber() + " ");
                // 计算礼物总价值
                giftTotalValue = giftTotalValue.add(boxgift.getGiftPrice().multiply(new BigDecimal(boxgift.getGiftNumber())));
            }
            msg.append(";");
            anchors.setMessage(msg.toString());
            anchorss.add(anchors);
            List<Boxgift> boxgifts1 = finalCurrentPrizePool.subList(tresureboxDTO.getBoxNum().intValue(), finalCurrentPrizePool.size());
            List<Boxgift> currentPool = new ArrayList<>(boxgifts1);
            Collections.copy(currentPool, boxgifts1);
            System.out.println(currentPool);
            finalCurrentPrizePool = currentPool;
            BigDecimal userConsumption = treasurebox.getTreasureboxPrice();
            userConsumption = userConsumption.multiply(new BigDecimal(tresureboxDTO.getBoxNum()));

            BigDecimal anchorProportion = null; // 主播抽成
            BigDecimal platformProportion = null; // 平台抽成
            BigDecimal guildProportion = null; // 公会抽成
            BigDecimal hallProportion = null; // 厅主抽成
            // 计算抽成
            BigDecimal anchorSubtract = null;//主播
            BigDecimal platformSubtract = null; // 平台
            BigDecimal guildSubtract = null; // 公会
            BigDecimal hallSubtract = null; //厅主
            // 扣款，增加魅力值，增加财富值
            if (tresureboxDTO.getRoomType().equals(BaseConstans.BaseGift.GIFT_ROOM_TYPE)) { // 个播
                anchorProportion = giftAnchorProportions.get(0).getProportionPercentage();
                platformProportion = giftAnchorProportions.get(5).getProportionPercentage();
                anchorSubtract = giftTotalValue.multiply(anchorProportion); //主播得到
                platformSubtract = giftTotalValue.multiply(platformProportion); // 平台得到的
                if (tresureboxDTO.getPayMethod().intValue() == BaseConstans.CONSTANT_ZERO) {
                    zero = orderService.userCoinToAnchorBoxInRoom(userId, userConsumption, id, guild, tresureboxDTO.getRoomId(), anchorSubtract, format, snowFlakeId, giftTotalValue);
                } else {
                    zero = orderService.userToAnchorBoxInRoom(userId, userConsumption, id, guild, tresureboxDTO.getRoomId(), anchorSubtract, format, snowFlakeId, 0L, giftTotalValue);
                }
                MiaoYuAssert.isZero(zero, ResponseCode.RESPONSE_CODE_40033);
            } else { // 厅播
                if (Objects.nonNull(guild)) {
                    anchorProportion = giftAnchorProportions.get(1).getProportionPercentage();
                } else {
                    anchorProportion = giftAnchorProportions.get(0).getProportionPercentage();
                }
                hallProportion = giftAnchorProportions.get(2).getProportionPercentage();
                guildProportion = giftAnchorProportions.get(3).getProportionPercentage();
                hallSubtract = giftTotalValue.multiply(hallProportion); // 厅主所得
                guildSubtract = giftTotalValue.multiply(guildProportion); // 公会所得
                anchorSubtract = giftTotalValue.multiply(anchorProportion); //主播所得
                if (tresureboxDTO.getPayMethod().intValue() == BaseConstans.CONSTANT_ZERO) { //支付方式
                    zero = orderService.userCoinToManyBoxInRoom(userId, userConsumption, id, guild, anchorSubtract, hallGuildForm.getHallId(), hallGuildForm.getHallGuildId(), hallSubtract, hallGuildForm.getGuildHeadId(), hallGuildForm.getGuildHeadGuildId(), guildSubtract, tresureboxDTO.getRoomId(), snowFlakeId, giftTotalValue);
                } else {
                    zero = orderService.userToManyBoxInRoom(userId, userConsumption, id, guild, anchorSubtract, hallGuildForm.getHallId(), hallGuildForm.getHallGuildId(), hallSubtract, hallGuildForm.getGuildHeadId(), hallGuildForm.getGuildHeadGuildId(), guildSubtract, tresureboxDTO.getRoomId(), snowFlakeId, giftTotalValue);
                }
                MiaoYuAssert.isZero(zero, ResponseCode.RESPONSE_CODE_40033);
            }
            HashOperations hashOperations = redisTemplate.opsForHash();
            Object obj = hashOperations.get(BaseConstans.BaseGift.GIFT_REDIS_BILLBOARD + tresureboxDTO.getDebutLogId().toString(), id.toString());
            BigDecimal add = null;
            // 将数据放入redis给前端麦序上展示
            if (obj != null && obj instanceof BigDecimal) {
                BigDecimal anchorGift = (BigDecimal) obj;
                add = anchorGift.add(giftTotalValue);
            } else {
                BigDecimal anchorGift = new BigDecimal(0);
                add = anchorGift.add(giftTotalValue);
            }
            //        BigDecimal userDecimalLog = orderService.userDiamondQuery(userId);
            //        BigDecimal coinLog = orderService.findCoin(userId);
            BigDecimal userDecimalLog = orderService.userDiamondQuery(userId);
            BigDecimal coinLog = orderService.findCoin(userId);
            redisTemplate.opsForHash().put(BaseConstans.BaseGift.GIFT_REDIS_BILLBOARD + tresureboxDTO.getDebutLogId().toString(), id.toString(), add);
            // 发送消息队列
            RabbitMessage rabbitMessage = new RabbitMessage(tresureboxDTO.getId(), userId, anchors, treasurebox, tresureboxDTO, id, hallGuildForm.getHallGuildId(), tresureboxDTO.getPayMethod(), anchorSubtract, snowFlakeId, userDecimalLog, coinLog,guild);
            rabbitTemplate.convertAndSend(GameRabbitmqConfig.TREASUREBOX_GAME_GIFT_QUEUE, rabbitMessage);
        }
        boxGiftDTO.setAnchors(anchorss);
        currentPrizePool = finalCurrentPrizePool;
        // 构建返回结果  keyouhua
        // 如果抽完之后空了，则将该奖池初始化
        if (currentPrizePool.isEmpty()) {
            initializePrizePool(tresureboxDTO.getId());
        } else {
            if (temp == 0) {
                redisCache.deleteObject(LotteryParamConstant.PRIZE_POOL_PREFIX + tresureboxDTO.getId());
                redisCache.setCacheList(LotteryParamConstant.PRIZE_POOL_PREFIX + tresureboxDTO.getId(), finalCurrentPrizePool);
            }
        }
        Map<String, Object> map = new HashMap<>();
        map.put("boxGiftFroms", boxGiftFroms);
        map.put("boxGiftDTO", boxGiftDTO);
        return map;
    }

    /**
     * 消费者:宝箱抽奖记录持久化
     */


    /**
     * 调用礼物接口
     *
     * @param addGiftToAchorForm:送礼所需要的信息 roomId:房间id
     *                                    anchorIds:主播id(集合)
     *                                    giftId:礼物id
     *                                    debutLogId:开播id
     *                                    payMethod:支付方式
     *                                    userId:抽奖人id
     *                                    roomType:直播间类型
     *                                    state:麦序状态
     *                                    pic:礼物图片
     *                                    giftPrice:礼物价格
     *                                    name:礼物名字
     *                                    giftSvg:礼物的svg
     *                                    boxPrice:宝箱价格
     */
    private List<GiftGiftForm> addGiftToAchor(BoxGiftFrom addGiftToAchorForm) {
        try {
            List<GiftGiftForm> map = giftGiftService.boxGive(addGiftToAchorForm);
            return map;
        } catch (BusinessException e) {
            e.printStackTrace();
            throw new BusinessException(e.getCode(), e.getMessage());
//            MiaoYuAssert.isBoolean(true,ResponseCode(e.getCode(),e.getMessage()));
        }
    }
}
////
////        /**
////         * 抽奖接口
////         *
////         * @param tresureboxDTO:前端传来参数 userId:抽奖用户id
////         *                             id:宝箱id
////         *                             roomId:房间id
////         *                             anchorId:主播id
////         *                             debutLogId:开播id
////         *                             roomType:房间类型
////         *                             state:送礼方式
////         *                             payMethod:支付方式
////         *                             boxNum：宝箱个数
////         * @return
////         */
////        public List<BoxVO> doDrawPrize(TresureboxDTO tresureboxDTO) {
////            Date startDate = new Date();
////            BoxGiftFrom boxgiftVO = new BoxGiftFrom();
////            Long userId = SecurityUtils.getUserId();
////            // 根据宝箱id查询对应宝箱
////            Treasurebox treasurebox = treasureboxMapper.selectTreasureboxById(tresureboxDTO.getId());
////            if (tresureboxDTO.getAnchorIds().size() <= 0) {
////                throw new DrawException(DrawExceptionCode.ANCHOR_IS_EMPTY);
////            }
////            LoginUser loginUser = SecurityUtils.getLoginUser();
////            // 判断账户是否异常
////            BigDecimal LoginUserremainingSum = orderService.userDiamondQuery(loginUser.getUserId());
////            if (LoginUserremainingSum == null) {
////                throw new DrawException(DrawExceptionCode.CURRENT_NETWORK_EXCEPTION);
////            }
////            // 判断余额是否充足
////            if (treasurebox.getTreasureboxPrice()
////                    .multiply(BigDecimal.valueOf(tresureboxDTO.getAnchorIds().size()))
////                    .compareTo(LoginUserremainingSum) > 0) {
////                throw new DrawException(DrawExceptionCode.RABBIT_COIN_NOT_SUFFICIENT_FUNDS);
////            }
////            // 从reids中将对应奖池取出来
////            List<Boxgift> currentPrizePool = redisCache.getCacheList(LotteryParamConstant.PRIZE_POOL_PREFIX + tresureboxDTO.getId());
////            // 如果奖池容量小或者等于1则初始化该奖池，并放到redis中
////            if (currentPrizePool.size() <= tresureboxDTO.getAnchorIds().size()) {
////                initializePrizePool(tresureboxDTO.getId());
////                currentPrizePool = redisCache.getCacheList(LotteryParamConstant.PRIZE_POOL_PREFIX + tresureboxDTO.getId());
////            }
////            List<Long> anchorIds = tresureboxDTO.getAnchorIds();
////            Random random = new Random();
////            List<BoxVO> vos = new ArrayList<>();
////            List<Long> ids = new ArrayList<>();
////            // 抽奖逻辑
//////        for (Long anchorId : anchorIds) {
////            List<Boxgift> finalCurrentPrizePool = currentPrizePool;
////            List<BoxGiftFrom> boxGiftFroms = new ArrayList<>();
////            BoxVO boxVO = new BoxVO();
////            anchorIds.stream().forEach(anchorId -> {
////                // 获取主播昵称
////                // 抽奖，通过下标抽奖
////                int index = random.nextInt(finalCurrentPrizePool.size());
////                Boxgift prize = finalCurrentPrizePool.get(index);
////                // 抽中该位置之后将该位置删除
////                finalCurrentPrizePool.remove(index);
////                // 构建返回值
////                String nickName = sysUserInformationMapper.findNickName(anchorId);
////                String userName = sysUserInformationMapper.findNickName(tresureboxDTO.getUserId());
////                GiftGift giftGift = giftGiftMapper.selectGiftGiftById(prize.getId());
////                boxVO.setNickName(nickName);
////                boxVO.setBoxPrice(treasurebox.getTreasureboxPrice());
////                boxVO.setName(prize.getGiftName());
////                boxVO.setPic(prize.getGiftPic());
////                boxVO.setState(tresureboxDTO.getState());
////                boxVO.setGiftId(prize.getId());
////                boxVO.setBoxName(treasurebox.getBoxName());
////                boxVO.setGiftSvg(prize.getGiftPicture());
////                boxVO.setAnchorId(anchorId);
////                boxVO.setRoomId(tresureboxDTO.getRoomId());
////                boxVO.setDebutLogId(tresureboxDTO.getDebutLogId());
////                boxVO.setRoomType(tresureboxDTO.getRoomType());
////                boxVO.setPayMethod(tresureboxDTO.getPayMethod());
////                boxVO.setGiftKindId(giftGift.getGiftKindId());
////                boxVO.setUserId(tresureboxDTO.getUserId());
////                boxVO.setGiftLevel(giftGift.getGiftLevel());
////                boxVO.setRetShow(userName + "送给了" + nickName + treasurebox.getBoxName() + "宝箱，里面开启了" + boxVO.getName());
////                boxVO.setBoxId(treasurebox.getId());
////                vos.add(boxVO);
////                // 发送消息到消息队列
////            });
////            RabbitMessage rabbitMessage = new RabbitMessage(vos);
////            rabbitTemplate.convertAndSend(GameRabbitmqConfig.TREASUREBOX_GAME_QUEUE, rabbitMessage);
////            // 构建返回结果
////            // 如果抽完之后空了，则将该奖池初始化
////            if (currentPrizePool.isEmpty()) {
////                initializePrizePool(tresureboxDTO.getId());
////            } else {
////                redisCache.deleteObject(LotteryParamConstant.PRIZE_POOL_PREFIX + tresureboxDTO.getId());
////                redisCache.setCacheList(LotteryParamConstant.PRIZE_POOL_PREFIX + tresureboxDTO.getId(), currentPrizePool);
////            }
////            Date endDate = new Date();
////            long l = endDate.getTime() - startDate.getTime();
////            System.out.println(l + "===========================================================================");
////            return vos;
////        }
////
////        /**
////         * 消费者:宝箱抽奖记录持久化
////         */
////        @Component
////        public class GiftMessageHandler {
////            @RabbitListener(queues = GameRabbitmqConfig.TREASUREBOX_GAME_QUEUE, containerFactory = "boxContainerFactory")
////            public void handleMessage(RabbitMessage giftMessage) {
////                System.out.println("我是宝箱的消费者");
////                List<BoxVO> vos = giftMessage.getVos();
////                for (BoxVO vo : vos) {
////                    // 赠送礼物构建
////                    BoxGiftFrom boxGiftFrom = new BoxGiftFrom();
////                    boxGiftFrom.setGiftPrice(vo.getGiftPrice());
////                    boxGiftFrom.setGiftSvg(vo.getGiftSvg());
////                    boxGiftFrom.setGiftId(vo.getGiftId());
////                    boxGiftFrom.setName(vo.getName());
////                    boxGiftFrom.setGiftKindId(vo.getGiftKindId());
////                    boxGiftFrom.setBoxName(vo.getBoxName());
////                    boxGiftFrom.setPic(vo.getPic());
////                    boxGiftFrom.setState(vo.getState());
////                    List<Long> ids = new ArrayList<>();
////                    ids.add(vo.getAnchorId());
////                    boxGiftFrom.setAnchorIds(ids);
////                    boxGiftFrom.setDebutLogId(vo.getDebutLogId());
////                    boxGiftFrom.setPayMethod(vo.getPayMethod());
////                    boxGiftFrom.setRoomId(vo.getRoomId());
////                    boxGiftFrom.setRoomType(vo.getRoomType());
////                    boxGiftFrom.setUserId(vo.getUserId());
////                    boxGiftFrom.setBoxPrice(vo.getBoxPrice());
////                    addGiftToAchor(boxGiftFrom);
////                    // 持久化对象构建
////                    Boxrecord boxrecord = new Boxrecord();
////                    Treasurebox treasurebox = treasureboxMapper.selectTreasureboxById(vo.getBoxId());
////                    boxrecord.setUserId(vo.getUserId()); // 抽奖人
////                    boxrecord.setAnchorId(vo.getAnchorId()); // 主播id（在哪个主播那里抽得奖）
////                    boxrecord.setLiveRoomId(vo.getRoomId()); // 直播间id
////                    boxrecord.setTreasureboxId(vo.getBoxId()); // 宝箱id
////                    boxrecord.setGiftPrice(vo.getGiftPrice()); // 礼物价格
////                    boxrecord.setTreasureboxPrice(treasurebox.getTreasureboxPrice()); // 宝箱价格
////                    boxrecord.setBoxPic(treasurebox.getBoxPic()); // 宝箱图片
////                    boxrecord.setDrawTime(new Date()); // 抽奖时间
////                    boxrecord.setBoxgiftId(vo.getGiftId()); // 宝箱礼物id
////                    boxrecord.setGiftName(vo.getName()); // 礼物名字
////                    boxrecord.setGiftPic(vo.getPic()); // 礼物图片
////                    boxrecordMapper.insertBoxrecord(boxrecord);
////                }
////            }
////        }
////
////        /**
////         * 调用礼物接口
////         *
////         * @param addGiftToAchorForm:送礼所需要的信息 roomId:房间id
////         *                                    anchorIds:主播id(集合)
////         *                                    giftId:礼物id
////         *                                    debutLogId:开播id
////         *                                    payMethod:支付方式
////         *                                    userId:抽奖人id
////         *                                    roomType:直播间类型
////         *                                    state:麦序状态
////         *                                    pic:礼物图片
////         *                                    giftPrice:礼物价格
////         *                                    name:礼物名字
////         *                                    giftSvg:礼物的svg
////         *                                    boxPrice:宝箱价格
////         */
////        private List<GiftGiftForm> addGiftToAchor(BoxGiftFrom addGiftToAchorForm) {
////            try {
////                List<GiftGiftForm> map = giftGiftService.boxGive(addGiftToAchorForm);
////                return map;
////            } catch (Exception e) {
////                e.printStackTrace();
////                throw new RuntimeException(e);
////            }
////        }
//
//}

