package com.feitu.noble.rabbitmq;

import com.alibaba.fastjson.JSON;
import com.feitu.common.constant.BaseConstans;
import com.feitu.common.core.domain.entity.SysUserInformation;
import com.feitu.common.domain.AttireMyattire;
import com.feitu.common.enums.ActionEnum;
import com.feitu.common.rabbitmq.TitivateRoomRabbitMQConfiguration;
import com.feitu.framework.web.domain.server.Sys;
import com.feitu.gift.rabbitmq.config.GiftRabbitMQConfiguration;
import com.feitu.noble.domain.NobleMyPurchase;
import com.feitu.noble.domain.NobleNoble;
import com.feitu.noble.mapper.NobleMyPurchaseMapper;
import com.feitu.noble.mapper.NobleNobleMapper;
import com.feitu.system.service.SysUserInformationService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.util.Calendar;
import java.util.Date;
import java.util.List;
import java.util.Map;

import static com.feitu.common.enums.ZegoProductEnum.ZIM;

/**
 * 消息接收者,装扮过期
 *
 * @author pan_junbiao
 **/
@Component
public class NobleCustomReceiver {
    private static Logger log = LoggerFactory.getLogger(NobleCustomReceiver.class);
    @Autowired
    private NobleMyPurchaseMapper nobleMyPurchaseMapper;
    @Autowired
    private NobleCustomSender nobleCustomSender;
    @Autowired
    private SysUserInformationService sysUserInformationService;

    @RabbitListener(queues = TitivateRoomRabbitMQConfiguration.DELAY_NOBLE_QUEUE)
    // 延迟
    @Transactional
    public void receive(NobleMyPurchase msg) {
        Date date = new Date();
        Calendar rightNow = Calendar.getInstance();
        // 查询库中日期
        NobleMyPurchase nobleMyPurchase = nobleMyPurchaseMapper.selectNobleMyPurchase(msg.getNobleUserId(), BaseConstans.BaseNoble.NOBLE_NOBLE_NOT_DELETE, BaseConstans.BaseNoble.NOBLE_NOBLE_NOT_DELETE);
        if ((nobleMyPurchase.getExpirationTime().getTime() - date.getTime()) > BaseConstans.THREE_DAY) { // 使用的贵族大于3天,未过期
            rightNow.setTime(nobleMyPurchase.getExpirationTime());
//            rightNow.add(Calendar.DAY_OF_MONTH, -30);
            if (rightNow.getTimeInMillis() - date.getTime() > BaseConstans.THIRTY_THREE_DAY) { //大于33天按照30天发送消息
                rightNow.setTime(date);
                rightNow.add(Calendar.DAY_OF_MONTH, 30);
                long time1 = rightNow.getTimeInMillis() - date.getTime();
                nobleCustomSender.sendMsg(nobleMyPurchase, time1);
            } else {
                // 小于33天，发送一个距离过期前3天的消息
                rightNow.setTime(nobleMyPurchase.getExpirationTime());
                rightNow.add(Calendar.MINUTE, -10);
                Long timeMill = rightNow.getTimeInMillis() - date.getTime();
                nobleCustomSender.sendMsg(nobleMyPurchase, timeMill);
            }
        } else {
            if(nobleMyPurchase.getExpirationTime().getTime()-date.getTime()>BaseConstans.ONE_DAY){
                // 发送短信,
                log.info("-------------------发送短信 = " + nobleMyPurchase.toString()+",发送时间："+date);
                // 发送延迟消息，等待最后消费
                rightNow.setTime(nobleMyPurchase.getExpirationTime());
                Long timeMill = rightNow.getTimeInMillis() - date.getTime();
                nobleCustomSender.sendMsg(nobleMyPurchase, timeMill);
            }else{
                // 使用的贵族过期了，下一个贵族是否存在，存在就把贵族再次扔进延迟队列
                nobleMyPurchase.setIsDelete(BaseConstans.BaseNoble.NOBLE_NOBLE_IS_DELETE);
                nobleMyPurchase.setUseStatus(BaseConstans.BaseNoble.NOBLE_NOBLE_TWO);
                nobleMyPurchaseMapper.updateNobleMyPurchase(nobleMyPurchase);
                List<NobleMyPurchase> list = nobleMyPurchaseMapper.selectUseStatusOne(msg.getNobleUserId(), BaseConstans.BaseNoble.NOBLE_NOBLE_IS_DELETE);
                SysUserInformation sysUserInformation = new SysUserInformation();
                sysUserInformation.setId(msg.getNobleUserId());
                if (list.size() > BaseConstans.CONSTANT_ZERO) { // list中有数据证明未过期
                    nobleMyPurchase = list.get(BaseConstans.CONSTANT_ZERO);
                    Long timeMill = nobleMyPurchase.getExpirationTime().getTime() - date.getTime();
                    nobleMyPurchase.setUseStatus(BaseConstans.BaseNoble.NOBLE_NOBLE_NOT_DELETE);
                    nobleMyPurchaseMapper.updateNobleMyPurchase(nobleMyPurchase);
                    nobleCustomSender.sendMsg(nobleMyPurchase, timeMill);
                    sysUserInformation.setNobleId(nobleMyPurchase.getNobleId().toString());
                } else {
                    sysUserInformation.setNobleId(null);
                }
                sysUserInformation.setAttire("");
                sysUserInformationService.updateDressUp(sysUserInformation);
            }
        }
    }


}
