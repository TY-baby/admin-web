package com.feitu.broadcast.config;

import com.feitu.broadcast.domain.BroadcastCardUsingLog;
import com.feitu.broadcast.domain.BroadcastRoom;
import com.feitu.broadcast.domain.BroadcastSpecial;
import com.feitu.broadcast.mapper.BroadcastSpecialMapper;
import com.feitu.broadcast.service.IBroadcastRoomService;
import com.feitu.broadcast.utils.ResultUtiles;
import com.feitu.common.rabbitmq.TitivateRoomRabbitMQConfiguration;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;

import static com.feitu.broadcast.constant.CURDConstant.UPDATE;
import static com.feitu.common.constant.NumberConstant.ZERO_STRING;

/**
 * 消息接收者,装扮过期
 *
 * @author pan_junbiao
 **/
@Component
public class RoomCustomReceiver {

    @Autowired
    private BroadcastSpecialMapper broadcastSpecialMapper;
    @Autowired
    private IBroadcastRoomService broadcastRoomService;
    //靓号消费者
    @RabbitListener(queues = TitivateRoomRabbitMQConfiguration.DELAY_SPECIAL_QUEUE)
    public void receive(BroadcastSpecial msg) {
        LocalDateTime date = LocalDateTime.now();
        if(date.isAfter(msg.getExpireTime())){
            msg.setExpireTime(date);
            msg.setIsDelete(1);
            int i = broadcastSpecialMapper.specialExpireTime(msg);
        }
    }
    //热门消费者
    @RabbitListener(queues = TitivateRoomRabbitMQConfiguration.DELAY_CARD_QUEUE)
    @CacheEvict(value = {"ROOM_LIST","ROOM_INFO","ROOM_LABEL"}, allEntries = true )
    public void receiveCard(BroadcastCardUsingLog msg) {
        //修改热门状态
        BroadcastRoom br = new BroadcastRoom();
        br.setRoomId(msg.getRoomId());
        br.setRoomActive(ZERO_STRING);
       int i = ResultUtiles.resultNumber(broadcastRoomService.updateById(br), UPDATE);

        }
    }

