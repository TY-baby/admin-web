package com.feitu.redpacket.rabbitmq;

import com.feitu.common.rabbitmq.TitivateRoomRabbitMQConfiguration;
import com.feitu.redpacket.rabbitmq.config.RedpacketMQConfiguration;
import com.feitu.redpacket.rabbitmq.dto.RedpacketMQDTO;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.text.SimpleDateFormat;
import java.util.Date;

@Component
public class RedpacketCustomSender {
    @Autowired
    private RabbitTemplate rabbitTemplate;

    public void sendMsg(Object msg) {
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
        System.out.println("消息发送时间：" + sdf.format(new Date()));
        rabbitTemplate.convertAndSend(RedpacketMQConfiguration.RED_PACKET_EXCHANGE_NAME, RedpacketMQConfiguration.RED_PACKET_AFTER_QUEUE_ROUTING_KEY, msg, message -> message);
    }

    public void sendMsg(Long id, Long time)
    {
        rabbitTemplate.convertAndSend(RedpacketMQConfiguration.DELAY_RED_EXCHANGE, RedpacketMQConfiguration.DELAY_RED_QUEUE_ROUTING_KEY, id, message -> {
            //消息延迟  毫秒
            message.getMessageProperties().setHeader("x-delay", time);
            return message;
        });
    }

}
