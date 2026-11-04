package com.feitu.hunt.rabbitmq;

import com.feitu.hunt.rabbitmq.config.HuntMQConfiguration;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.text.SimpleDateFormat;
import java.util.Date;

@Component
public class HuntCustomSender {
    @Autowired
    private RabbitTemplate rabbitTemplate;

    public void sendMsg(Object msg) {
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
        System.out.println("消息发送时间：" + sdf.format(new Date()));
        rabbitTemplate.convertAndSend(HuntMQConfiguration.HUNT_EXCHANGE_NAME, HuntMQConfiguration.HUNT_AFTER_QUEUE_ROUTING_KEY, msg, message -> message);
    }
}
