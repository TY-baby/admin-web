package com.feitu.titivate.rabbitmq;

import com.feitu.common.domain.AttireMyattire;
import com.feitu.common.rabbitmq.TitivateRoomRabbitMQConfiguration;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.amqp.core.AmqpTemplate;
import org.springframework.amqp.core.MessageDeliveryMode;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;


/**
 * 消息发送者
 * @author pan_junbiao
 **/
@Service
public class TitivateCustomSender
{

    private static Logger log = LoggerFactory.getLogger(TitivateCustomSender.class);
    @Autowired
    private RabbitTemplate rabbitTemplate;

    @Autowired
    private AmqpTemplate amqpTemplate;

    public void sendMsg(AttireMyattire attireMyattire, Long time)
    {
        log.info("-------------------发送延时短信 = " + attireMyattire.toString()+",延迟时间："+time);
        amqpTemplate.convertAndSend(TitivateRoomRabbitMQConfiguration.DELAY_ATTIRE_EXCHANGE, TitivateRoomRabbitMQConfiguration.DELAY_QUEUE_ROUTING_KEY, attireMyattire, message -> {
            //消息延迟  毫秒
            message.getMessageProperties().setDeliveryMode(MessageDeliveryMode.PERSISTENT);
            message.getMessageProperties().setHeader("x-delay", time);
            return message;
        });
    }


}
