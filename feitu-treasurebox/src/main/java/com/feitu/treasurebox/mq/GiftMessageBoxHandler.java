package com.feitu.treasurebox.mq;

import com.feitu.common.constant.RedisKeyConstant;
import com.feitu.common.domain.GiftDTO;
import com.feitu.common.exception.MiaoYuAssert;
import com.feitu.common.exception.ResponseCode;
import com.feitu.common.utils.ConversionTypeUtiles;
import com.feitu.common.utils.DateUtils;
import com.feitu.gift.domain.GiftOrderLog;
import com.feitu.gift.service.IGiftOrderLogService;
import com.feitu.lottery.config.GameRabbitmqConfig;
import com.feitu.lottery.domain.RabbitMessage;
import com.feitu.money.service.OrderService;
import com.feitu.system.service.SysUserInformationService;
import com.feitu.treasurebox.domain.Boxgift;
import com.feitu.treasurebox.domain.Boxrecord;
import com.feitu.treasurebox.domain.Treasurebox;
import com.feitu.treasurebox.mapper.BoxrecordMapper;
import com.feitu.treasurebox.mapper.TreasureboxMapper;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.HashOperations;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.util.Date;
import java.util.Objects;

@Component
public class GiftMessageBoxHandler {

    @Autowired
    private TreasureboxMapper treasureboxMapper;

    @Autowired
    private BoxrecordMapper boxrecordMapper;
    @Autowired
    private IGiftOrderLogService giftOrderLogService;

    @Autowired
    private RedisTemplate redisTemplate;

    @Autowired
    private SysUserInformationService sysUserInformationService;

    @Autowired
    private OrderService orderService;


    @RabbitListener(queues = GameRabbitmqConfig.TREASUREBOX_GAME_QUEUE, containerFactory = "boxContainerFactory")
    public void handleMessage(RabbitMessage giftMessage) {

        System.out.println("我是宝箱的消费者");
        Boxrecord boxrecord = new Boxrecord();
        Treasurebox treasurebox = treasureboxMapper.selectTreasureboxById(giftMessage.getId());
        boxrecord.setUserId(giftMessage.getUserId()); // 抽奖人
        boxrecord.setAnchorId(giftMessage.getAnchorId()); // 主播id（在哪个主播那里抽得奖）
        if (Objects.nonNull(giftMessage.getTresureboxDTO().getRoomId())) {
            boxrecord.setLiveRoomId(giftMessage.getTresureboxDTO().getRoomId()); // 直播间id
        }
        boxrecord.setTreasureboxId(giftMessage.getId()); // 宝箱id
        boxrecord.setGiftPrice(giftMessage.getPrize().getGiftPrice()); // 礼物价格
        boxrecord.setTreasureboxPrice(treasurebox.getTreasureboxPrice()); // 宝箱价格
        boxrecord.setBoxPic(treasurebox.getBoxPic()); // 宝箱图片
        boxrecord.setDrawTime(new Date()); // 抽奖时间
        boxrecord.setBoxgiftId(giftMessage.getPrize().getId()); // 宝箱礼物id
        boxrecord.setGiftName(giftMessage.getPrize().getGiftName()); // 礼物名字
        boxrecord.setGiftPic(giftMessage.getPrize().getGiftPic()); // 礼物图片
        boxrecordMapper.insertBoxrecord(boxrecord);
    }

    @RabbitListener(queues = GameRabbitmqConfig.TREASUREBOX_GAME_GIFT_QUEUE, containerFactory = "boxContainerFactory")
    public void handleBoxGiftMessage(RabbitMessage giftMessage) {
        HashOperations hashOperations = redisTemplate.opsForHash();
        System.out.println("我是宝箱的消费者");
        Boxrecord boxrecord = new Boxrecord();
        System.out.println(giftMessage);
        Long id = giftMessage.getId();
        Treasurebox treasurebox = treasureboxMapper.selectTreasureboxById(id);
        boxrecord.setUserId(giftMessage.getUserId()); // 抽奖人
        boxrecord.setAnchorId(giftMessage.getAnchorId()); // 主播id（在哪个主播那里抽得奖）
        if (Objects.nonNull(giftMessage.getTresureboxDTO().getRoomId())) {
            boxrecord.setLiveRoomId(giftMessage.getTresureboxDTO().getRoomId()); // 直播间id
        }
        boxrecord.setTreasureboxId(giftMessage.getId()); // 宝箱id


        Object value = null;
        BigDecimal bigDecimal = null;
//        GiftOrderLog giftOrderLog = new GiftOrderLog();
//        giftOrderLog.setUserId(giftMessage.getUserId());
//        giftOrderLog.setAnchorId(giftMessage.getAnchorId());
//        giftOrderLog.setOrderNum(giftMessage.getSnowFlakeId().toString());
//        giftOrderLog.setConsumptionMode(giftMessage.getTemp().intValue());
        BigDecimal giftSum =null;
        for (Boxgift boxgift : giftMessage.getAnchors().getGiftGift()) {
            boxrecord.setGiftPrice(boxgift.getGiftPrice()); // 礼物价格
            boxrecord.setBoxgiftId(boxgift.getId()); // 宝箱礼物id
            boxrecord.setGiftName(boxgift.getGiftName()); // 礼物名字
            boxrecord.setGiftPic(boxgift.getGiftPic()); // 礼物图片
            // 主播收礼记录
            Integer giftNumber = boxgift.getGiftNumber();
            BigDecimal giftPrice = boxgift.getGiftPrice();
            giftSum = giftPrice.multiply(new BigDecimal(giftNumber));
            BigDecimal multiply = boxgift.getGiftPrice().multiply(BigDecimal.valueOf(giftNumber)).multiply(new BigDecimal(0.65));
            if(Objects.isNull(giftMessage.getGuildId())){
                multiply = boxgift.getGiftPrice().multiply(BigDecimal.valueOf(giftNumber)).multiply(new BigDecimal(0.5));
            }
            // 用户送礼
            int i1 = giftOrderLogService.insertBoxGiftUserLog(giftMessage.getAnchorGuildId(), giftMessage.getTresureboxDTO().getRoomId(), giftMessage.getTresureboxDTO().getUserId(),giftMessage.getAnchorId(), giftPrice,  giftMessage.getTemp(),giftMessage.getSnowFlakeId(),98L,boxgift.getId(), Long.valueOf(giftNumber));
            // 主播收礼
            giftOrderLogService.insertBoxGiftAnchorLog(giftMessage.getAnchorId(),
                    giftMessage.getAnchorGuildId(),
                    giftMessage.getTresureboxDTO().getRoomId(),
                    giftMessage.getTresureboxDTO().getUserId(),
                    boxgift.getId(),
                    giftMessage.getTresureboxDTO().getDebutLogId(),
                    giftMessage.getTemp(),
                    multiply, 1, giftMessage.getSnowFlakeId(), 98,giftNumber,giftPrice);
        }
        try {
            value = hashOperations.get(String.format(RedisKeyConstant.ROOM_COUNT, giftMessage.getTresureboxDTO().getDebutLogId().toString()), RedisKeyConstant.GIFT_NUMBER);
            if (value == null) {
                value = 0;
            }
            bigDecimal = ConversionTypeUtiles.getBigDecimal(value);
            hashOperations.put(String.format(RedisKeyConstant.ROOM_COUNT, giftMessage.getTresureboxDTO().getDebutLogId().toString()), RedisKeyConstant.GIFT_NUMBER, bigDecimal.add(giftSum));
        } catch (Exception e) {
            e.printStackTrace();
        }
        BigDecimal multiply = treasurebox.getTreasureboxPrice().multiply(new BigDecimal(giftMessage.getTresureboxDTO().getBoxNum()));
        sysUserInformationService.increaseCharmValue(giftMessage.getAnchorId(), giftSum.longValue());
        sysUserInformationService.increaseWealthValue(giftMessage.getUserId(),multiply.longValue());//增加财富值

//        giftOrderLog.setUserDecreaseDiamond(multiply);
//        if(giftMessage.getTemp().intValue()==1){
//            giftOrderLog.setUserCurrentDiamond(giftMessage.getUserDecimalLog().add(multiply));
//            giftOrderLog.setUserDiamondNow(giftMessage.getUserDecimalLog());
//        }else{
//            giftOrderLog.setUserCurrentDiamond(giftMessage.getUserDecimalLog());
//            giftOrderLog.setUserCoinDiamond(giftMessage.getCoinLog().add(multiply));
//            giftOrderLog.setUserDiamondNow(giftMessage.getCoinLog());
//        }
//        giftOrderLog.setAnchorIncreaseDiamond(giftSum);
//        giftOrderLog.setOperTime(DateUtils.getNowDate());
//        giftOrderLog.setOperTime(DateUtils.getNowDate());
//        BigDecimal anchorDecimal = orderService.userDiamondQuery(giftMessage.getAnchorId());
//        giftOrderLog.setAnchorBeanNow(anchorDecimal);
//        String anchorName = sysUserInformationService.getInformationAXNByID(giftMessage.getAnchorId()).getNickName();
//        giftOrderLog.setOperContent(giftMessage.getUserId() + ":向主播：" + anchorName + " 赠送了价值" + multiply + "的宝箱礼物");
//        giftOrderLogService.insertBatchGiftOrderLog(giftOrderLog);
        boxrecord.setTreasureboxPrice(treasurebox.getTreasureboxPrice()); // 宝箱价格
        boxrecord.setBoxPic(treasurebox.getBoxPic()); // 宝箱图片
        boxrecord.setDrawTime(new Date()); // 抽奖时间
        boxrecordMapper.insertBoxrecord(boxrecord);

    }

}
