package com.feitu.law.config;

import com.feitu.law.domain.LawRoomSpecial;
import com.feitu.law.domain.LawSpecial;
import com.feitu.common.rabbitmq.TitivateRoomRabbitMQConfiguration;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

/**
 * 消息发送者
 * @author pan_junbiao
 **/
@Service
public class LawCustomSender
{
    @Autowired
    private RabbitTemplate rabbitTemplate;
    // 靓号发送者
    public void sendMsg(LawRoomSpecial lawRoomSpecial, Long time)
    {
        rabbitTemplate.convertAndSend(TitivateRoomRabbitMQConfiguration.DELAY_SPECIAL_EXCHANGE, TitivateRoomRabbitMQConfiguration.DELAY_SPECIAL_QUEUE_ROUTING_KEY, lawRoomSpecial, message -> {
            //消息延迟  毫秒
            message.getMessageProperties().setHeader("x-delay", time);
            return message;
        });
    }



}
