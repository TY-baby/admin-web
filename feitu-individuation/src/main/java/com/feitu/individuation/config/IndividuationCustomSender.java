package com.feitu.individuation.config;

import com.feitu.common.rabbitmq.TitivateRoomRabbitMQConfiguration;
import com.feitu.individuation.domain.IndividuationUserVip;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

/**
 * 消息发送者
 * @author pan_junbiao
 **/
@Service
public class IndividuationCustomSender
{
    @Autowired
    private RabbitTemplate rabbitTemplate;
    // vip发送者
    public void sendMsg(IndividuationUserVip individuationUserVip, Long time)
    {
        rabbitTemplate.convertAndSend(TitivateRoomRabbitMQConfiguration.DELAY_VIP_EXCHANGE, TitivateRoomRabbitMQConfiguration.DELAY_VIP_QUEUE_ROUTING_KEY, individuationUserVip, message -> {
            //消息延迟  毫秒
            message.getMessageProperties().setHeader("x-delay", time);
            return message;
        });
    }



}
