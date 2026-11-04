package com.feitu.gift.rabbitmq;


import com.feitu.common.constant.BaseConstans;
import com.feitu.common.constant.RedisKeyConstant;
import com.feitu.common.core.domain.entity.SysUserInformation;
import com.feitu.common.enums.ActionEnum;
import com.feitu.common.exception.MiaoYuAssert;
import com.feitu.common.exception.ResponseCode;
import com.feitu.common.utils.ConversionTypeUtiles;
import com.feitu.common.utils.DateUtils;
import com.feitu.common.utils.zego.Rest;
import com.feitu.gift.domain.GiftOrderLog;
import com.feitu.gift.domain.TemporaryList;
import com.feitu.common.domain.MessageDTO;
import com.feitu.gift.domain.form.ContributeForm;
import com.feitu.gift.mapper.GiftGiftMapper;
import com.feitu.gift.rabbitmq.config.GiftRabbitMQConfiguration;
import com.feitu.gift.service.IGiftBackpackService;
import com.feitu.gift.service.IGiftGiftService;
import com.feitu.gift.service.IGiftOrderLogService;
import com.feitu.money.service.OrderService;
import com.feitu.system.service.SysUserInformationService;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.data.redis.core.HashOperations;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.*;

import static com.feitu.common.enums.ZegoProductEnum.ZIM;

/**
 * 消息接收者,礼物日志写入
 *
 * @author pan_junbiao
 **/
@Component
public class GiftCustomReceiver {
    @Autowired
    private IGiftGiftService giftGiftService;
    @Autowired
    private GiftGiftMapper giftGiftMapper;
    @Autowired
    private IGiftOrderLogService giftOrderLogService;
    @Autowired
    private RedisTemplate redisTemplate;
    @Autowired
    private SysUserInformationService sysUserInformationService;
    @Autowired
    private IGiftBackpackService giftBackpackService;
    @Autowired
    private OrderService orderService;

    @Autowired
    private Rest rest;

    @RabbitListener(queues = GiftRabbitMQConfiguration.GIFT_RECORD_QUEUE)
    @Transactional
    @CacheEvict(value = {"ROOM_LIST", "ROOM_INFO", "ROOM_LABEL"}, allEntries = true)
    public void receive(MessageDTO messageDTO) {
        int temp = 0;
        if (!messageDTO.getGiftDTO().getPayMethod().equals(1L)) {
            temp = 2;
        } else {
            temp = 1;
        }
//        if (messageDTO.getGiftGiftForms() != null && messageDTO.getGiftGiftForms().size() > 0) {
//            temp = 3;
//            int i = giftBackpackService.updateUserBack(messageDTO.getGiftGiftForms().get(BaseConstans.CONSTANT_ZERO).getId(), messageDTO.getUserId(), messageDTO.getGiftDTO().getNumber());
//        }
        HashOperations hashOperations = redisTemplate.opsForHash();
        TemporaryList temporaryList1 = giftGiftService.selectChram(messageDTO.getAnchorId(), messageDTO.getGiftDTO().getDebutLogId());
        int i = 0;
        i = Objects.isNull(temporaryList1) ?
                giftGiftMapper.insertChram(messageDTO.getGiftDTO().getDebutLogId(), messageDTO.getAnchorId(), messageDTO.getGiftMultiply()) :
                giftGiftMapper.updateChram(messageDTO, temporaryList1);
        TemporaryList temporaryList2 = giftGiftMapper.selectContribute(messageDTO.getUserId(), messageDTO.getGiftDTO().getDebutLogId());
        // 贡献
        ContributeForm contribute = new ContributeForm();
        if (temporaryList2 != null) {
            contribute.setId(temporaryList2.getId());
        }
        SysUserInformation informationAXNByID = sysUserInformationService.getInformationAXNByID(messageDTO.getUserId());
        contribute.setDebutLogId(messageDTO.getGiftDTO().getDebutLogId());
        contribute.setUserId(messageDTO.getUserId());
        contribute.setUserNickName(informationAXNByID.getNickName());
        contribute.setUserAvatar(informationAXNByID.getAvatar());
        contribute.setContributeSum(messageDTO.getGiftMultiply());
        i = !messageDTO.getGiftDTO().getGiftKindId().equals(99L) ?
                Objects.isNull(temporaryList2) ?
                        giftGiftMapper.insertContribute(contribute) :
                        giftGiftMapper.updateContribute(messageDTO, temporaryList2) : 1;


        redisTemplate.opsForZSet().incrementScore(BaseConstans.BaseGift.GIFT_REDIS_BILLBOARD + messageDTO.getGiftDTO().getDebutLogId().toString() + ":" + messageDTO.getGiftDTO().getDebutLogId(), contribute.getUserId().toString(), contribute.getContributeSum().intValue());
            sysUserInformationService.increaseCharmValue(messageDTO.getAnchorId(), messageDTO.getGiftMultiply().longValue());
        if (messageDTO.getGiftDTO().getGiftKindId().equals(99L)) {
            temp = 3;
        }
        // 用户赠送记录
        int i1 = giftOrderLogService.insertGiftUserLog(messageDTO.getGiftDTO(), messageDTO.getUserId(), messageDTO.getAnchorId(), messageDTO.getGiftMultiply(), temp, messageDTO.getSnowFlakeId(), messageDTO.getGiftDTO().getGiftKindId());
        MiaoYuAssert.isZero(i1, ResponseCode.RESPONSE_CODE_500);
        Object value = null;
        BigDecimal bigDecimal = null;
        try {
            value = hashOperations.get(String.format(RedisKeyConstant.ROOM_COUNT, messageDTO.getGiftDTO().getDebutLogId()), RedisKeyConstant.GIFT_NUMBER);
            if (value == null) {
                value = 0;
            }
            bigDecimal = ConversionTypeUtiles.getBigDecimal(value);
            hashOperations.put(String.format(RedisKeyConstant.ROOM_COUNT, messageDTO.getGiftDTO().getDebutLogId()), RedisKeyConstant.GIFT_NUMBER, bigDecimal.add(messageDTO.getGiftMultiply()));
        } catch (Exception e) {
            e.printStackTrace();
        }
        if(!messageDTO.getGiftDTO().getGiftKindId().equals(99L))
        {
            sysUserInformationService.increaseWealthValue(messageDTO.getUserId(),messageDTO.getGiftMultiply().longValue());//增加财富值
        }
            // 主播收礼记录
        int i2 = giftOrderLogService.insertGiftAnchorLog(messageDTO.getGiftDTO(), messageDTO.getAnchorId(), messageDTO.getUserId(), messageDTO.getGiftMultiply(), messageDTO.getGiftDTO().getDebutLogId(), temp, messageDTO.getAnchorObtain(), messageDTO.getGiftDTO().getState(), messageDTO.getSnowFlakeId(), messageDTO.getGiftDTO().getGiftKindId());
        MiaoYuAssert.isZero(i2, ResponseCode.RESPONSE_CODE_500);
    }


    @RabbitListener(queues = GiftRabbitMQConfiguration.GIFT_GIVE_QUEUE)
    @Transactional
    public void giveReceiver(MessageDTO messageDTO) {
        int temp = 0;
        if (!messageDTO.getPayMethod().equals(1L)) {
            temp = 2;
        } else {
            temp = 1;
        }
        int i = 0;
        // 检查是否存在相同 的userId
//        GiftOrderLog giftOrderLog = new GiftOrderLog();
        sysUserInformationService.increaseCharmValue(messageDTO.getAnchorId(), messageDTO.getGiftMultiply().longValue());
        // 提交日志
//        i = giftOrderLogService.insertBatchGiftOrderLog(giftOrderLog);
//        MiaoYuAssert.isZero(i, ResponseCode.RESPONSE_CODE_500);
        // 用户赠送记录
        sysUserInformationService.increaseWealthValue(messageDTO.getUserId(), messageDTO.getGiftMultiply().longValue());//增加财富值
        // 主播收礼记录
        int i2 = giftOrderLogService.insertGiftAnchorLog(messageDTO.getGiftDTO(), messageDTO.getAnchorId(), messageDTO.getUserId(), messageDTO.getGiftDiamond(), messageDTO.getGiftDTO().getDebutLogId(), temp, messageDTO.getAnchorObtain(), messageDTO.getGiftDTO().getState(), messageDTO.getSnowFlakeId(), messageDTO.getGiftDTO().getGiftKindId());
        MiaoYuAssert.isZero(i2, ResponseCode.RESPONSE_CODE_500);
    }


    @RabbitListener(queues = GiftRabbitMQConfiguration.GIFT_SENDZEGO_QUEUE)
    @Transactional
    public void zeGoReceiver(Map<String, Object> map) {
        try {
            Thread.sleep(2500);
            String s = rest.requestPost(ZIM, ActionEnum.SENDMESSAGETOALLUSERS, map);
        } catch (InterruptedException e) {
//            throw new RuntimeException(e);
            e.printStackTrace();
        }
    }
}
