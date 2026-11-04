package com.feitu.gift.rabbitmq;

import com.feitu.common.utils.zego.message.MessageBody;
import com.feitu.gift.rabbitmq.config.GiftRabbitMQConfiguration;
import com.feitu.gift.service.impl.GiftGiftServiceImpl;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Map;

/**
 * 消息发送者
 * @author pan_junbiao
 **/
@Service
public class GiftCustomSender
{
    @Autowired
    private RabbitTemplate rabbitTemplate;

    public void sendMes(Object msg){
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
        System.out.println("消息发送时间：" + sdf.format(new Date()));
        rabbitTemplate.convertAndSend(GiftRabbitMQConfiguration.GIFT_EXCHANGE_NAME, GiftRabbitMQConfiguration.GIFT_RECORD_QUEUE_ROUTING_KEY,msg, message ->message);
    }

    public void sendMsg(Object msg){
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
        System.out.println("消息发送时间：" + sdf.format(new Date()));
        rabbitTemplate.convertAndSend(GiftRabbitMQConfiguration.GIFT_EXCHANGE_NAME, GiftRabbitMQConfiguration.GIFT_GIVE_GIFT_QUEUE_ROUTING_KEY,msg, message ->message);
    }

    public void sendZEGOMessage(Map<String,Object> messageBody){
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
        System.out.println("消息发送时间：" + sdf.format(new Date()));
        rabbitTemplate.convertAndSend(GiftRabbitMQConfiguration.GIFT_EXCHANGE_NAME, GiftRabbitMQConfiguration.GIFT_SENDZEGO_QUEUE_ROUTING_KEY,messageBody, message ->message);
    }

}
