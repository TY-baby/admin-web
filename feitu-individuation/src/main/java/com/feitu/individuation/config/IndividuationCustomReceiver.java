package com.feitu.individuation.config;


import com.feitu.common.rabbitmq.TitivateRoomRabbitMQConfiguration;
import com.feitu.individuation.domain.IndividuationUserVip;
import com.feitu.individuation.service.IIndividuationUserVipService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.time.Duration;
import java.time.LocalDateTime;
import java.time.Period;

import static com.feitu.common.constant.NumberConstant.THIRTY;
import static com.feitu.individuation.constant.BaseConstans.ONE_STRING;
import static com.feitu.individuation.constant.BaseConstans.TEN;

/**
 * 消息接收者
 *
 * @author pan_junbiao
 **/
@Component
@Slf4j
public class IndividuationCustomReceiver {

    @Autowired
    private IIndividuationUserVipService iIndividuationUserVipService;
    @Autowired
    private IndividuationCustomSender individuationCustomSender;
    //vip消费者
    @RabbitListener(queues = TitivateRoomRabbitMQConfiguration.DELAY_VIP_QUEUE)
    public void receive(IndividuationUserVip msg) {
        try {
            log.info("处理vip过期,用户id：{}---vipId:{}---订单号：{}", msg.getUserId(), msg.getVipId(), msg.getOrderNo());
            LocalDateTime dateTime = LocalDateTime.now();
            IndividuationUserVip vip = iIndividuationUserVipService.getById(msg.getVipId());
            LocalDateTime expireTime = vip.getEndTime();
            Duration duration = Duration.between(expireTime, dateTime);
            //相差秒数
            long timeMill = duration.getSeconds();
            if (timeMill > TEN) {
                log.info("未过期塞入队列过期,用户id：{}---vipId:{}---订单号：{}", msg.getUserId(), msg.getVipId(), msg.getOrderNo());
                // 使用 Period 的 between() 方法计算两个日期之间的差异
                Period period = Period.between(expireTime.toLocalDate(), dateTime.toLocalDate());
                // 获取相差的天数
                int daysDiff = period.getDays();
                if (daysDiff > THIRTY) {
                    Duration.between(LocalDateTime.now().plusDays(THIRTY), LocalDateTime.now());
                    timeMill = duration.getSeconds();
                }
                individuationCustomSender.sendMsg(vip, timeMill);
            } else {
                vip.setDelFlag(ONE_STRING);
                iIndividuationUserVipService.updateById(vip);
                log.info("处理vip过期成功,用户id：{}---vipId:{}---订单号：{}", msg.getUserId(), msg.getVipId(), msg.getOrderNo());
            }
        } catch (Exception e) {
            Long userId=null;
            Long vipId=null;
            String orderNo=null;
            if (msg!=null){
                userId = msg.getUserId();
                vipId = msg.getVipId();
                orderNo = msg.getOrderNo();
            }
            log.info("MQ处理vip过期异常,用户id：{}---vipId:{}---订单号：{}",userId,vipId,orderNo);
        }

    }



    }

