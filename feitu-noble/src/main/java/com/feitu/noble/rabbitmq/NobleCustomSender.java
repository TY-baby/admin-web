package com.feitu.noble.rabbitmq;

import com.feitu.common.constant.BaseConstans;
import com.feitu.common.core.domain.entity.SysUserInformation;
import com.feitu.common.domain.AttireMyattire;
import com.feitu.common.rabbitmq.TitivateRoomRabbitMQConfiguration;
import com.feitu.common.utils.zego.message.MessageBody;
import com.feitu.gift.rabbitmq.config.GiftRabbitMQConfiguration;
import com.feitu.noble.domain.NobleMyPurchase;
import com.feitu.noble.domain.NobleNoble;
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
public class NobleCustomSender
{
    @Autowired
    private RabbitTemplate rabbitTemplate;

    public void sendMsg(NobleMyPurchase nobleMyPurchase, Long time)
    {
        rabbitTemplate.convertAndSend(TitivateRoomRabbitMQConfiguration.DELAY_NOBLE_EXCHANGE, TitivateRoomRabbitMQConfiguration.DELAY_NOBLE_QUEUE_ROUTING_KEY, nobleMyPurchase, message -> {
            //消息延迟  毫秒
            message.getMessageProperties().setHeader("x-delay", time);
            return message;
        });
    }

    public void sendZEGOMessage(Map<String,Object> messageBody){
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
        System.out.println("消息发送时间：" + sdf.format(new Date()));
        rabbitTemplate.convertAndSend(GiftRabbitMQConfiguration.GIFT_EXCHANGE_NAME, GiftRabbitMQConfiguration.GIFT_SENDZEGO_QUEUE_ROUTING_KEY,messageBody, message ->message);
    }


}
