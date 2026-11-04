package com.feitu.broadcast.config;

import com.feitu.broadcast.domain.BroadcastCardUsingLog;
import com.feitu.broadcast.domain.BroadcastSpecial;
import com.feitu.common.rabbitmq.TitivateRoomRabbitMQConfiguration;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

/**
 * 消息发送者
 * @author pan_junbiao
 **/
@Service
public class RoomCustomSender
{
    @Autowired
    private RabbitTemplate rabbitTemplate;
    // 靓号发送者
    public void sendMsg(BroadcastSpecial broadcastSpecial, Long time)
    {
        rabbitTemplate.convertAndSend(TitivateRoomRabbitMQConfiguration.DELAY_SPECIAL_EXCHANGE, TitivateRoomRabbitMQConfiguration.DELAY_SPECIAL_QUEUE_ROUTING_KEY, broadcastSpecial, message -> {
            //消息延迟  毫秒
            message.getMessageProperties().setHeader("x-delay", time);
            return message;
        });
    }

    // 热门发送者
    public void sendMsgCard(BroadcastCardUsingLog broadcastCardUsingLog, Long time)
    {
        rabbitTemplate.convertAndSend(TitivateRoomRabbitMQConfiguration.DELAY_CARD_EXCHANGE, TitivateRoomRabbitMQConfiguration.DELAY_CARD_QUEUE_ROUTING_KEY, broadcastCardUsingLog, message -> {
            //消息延迟  毫秒
            message.getMessageProperties().setHeader("x-delay", time);
            return message;
        });
    }

}
