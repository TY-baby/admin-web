package com.feitu.law.config;


import com.feitu.common.constant.BaseConstans;
import com.feitu.common.rabbitmq.TitivateRoomRabbitMQConfiguration;
import com.feitu.common.utils.DateUtils;
import com.feitu.law.domain.LawRoomSpecial;
import com.feitu.law.service.ILawRoomSpecialService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.time.Duration;
import java.time.LocalDateTime;
import java.time.Period;
import java.time.ZoneId;
import java.util.Calendar;

import static com.feitu.common.constant.NumberConstant.THIRTY;
import static com.feitu.law.constant.NumberConstant.*;

/**
 * 消息接收者,装扮过期
 *
 * @author pan_junbiao
 **/
@Component
@Slf4j
public class LawCustomReceiver {

    @Autowired
    private ILawRoomSpecialService lawRoomSpecialService;
    @Autowired
    private LawCustomSender lawCustomSender;
    //靓号消费者
    @RabbitListener(queues = TitivateRoomRabbitMQConfiguration.DELAY_SPECIAL_QUEUE)
    public void receive(LawRoomSpecial msg) {
//        Date date = new Date();
        log.info(String.format("处理靓号过期,靓号Id：%s,房间号：%s",msg.getSpecialId(),msg.getRoomId()));
        LocalDateTime dateTime = LocalDateTime.now();

        LawRoomSpecial lawRoomSpecial = lawRoomSpecialService.selectBroadcastRoomSpecialBySpecialRoomId(msg.getSpecialRoomId());
        LocalDateTime  expireTime =lawRoomSpecial.getExpireTime();
        Duration duration = Duration.between(expireTime, dateTime );
        //相差秒数
        long timeMill = duration.getSeconds();
        if(timeMill>TEN){
            log.info(String.format("未过期塞入队列过期,靓号Id：%s,房间号：%s",msg.getSpecialId(),msg.getRoomId()));
            // 使用 Period 的 between() 方法计算两个日期之间的差异
            Period period = Period.between( expireTime.toLocalDate(),dateTime.toLocalDate());
            // 获取相差的天数
            int daysDiff = period.getDays();
            if (daysDiff>THIRTY){
                Duration.between(LocalDateTime.now().plusDays(THIRTY) ,  LocalDateTime.now());
                timeMill= duration.getSeconds();
            }
            lawCustomSender.sendMsg(lawRoomSpecial,timeMill);
        }else{
            lawRoomSpecial.setIsDelete(ONE);
            lawRoomSpecial.setUseStatus(ZERO_STRING);
            lawRoomSpecialService.specialExpireTime(lawRoomSpecial);
            log.info(String.format("处理靓号过期成功,靓号Id：%s,房间号：%s",msg.getSpecialId(),msg.getRoomId()));
        }
//        LocalDateTime date = LocalDateTime.now();
//        if(date.isAfter(msg.getExpireTime())){
//            msg.setExpireTime(date);
//            msg.setIsDelete(1);
//            int i = lawRoomSpecialService.specialExpireTime(msg);
//        }
    }



    }

