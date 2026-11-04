package com.feitu.broadcast.consumer;

import com.feitu.broadcast.domain.dto.BroadcastRoomDto;
import com.feitu.broadcast.domain.es.BroadcastAnchorEs;
import com.feitu.broadcast.domain.es.BroadcastRoomEs;
import com.feitu.broadcast.domain.es.MQMessage;
import com.feitu.broadcast.domain.vo.BroadcastRoomVo;
import com.feitu.broadcast.service.IBroadcastCardUsingLogService;
import com.feitu.broadcast.service.IBroadcastRoomService;
import com.feitu.broadcast.service.es.ESSearchService;
import com.feitu.broadcast.utils.ESUtiles;
import org.springframework.amqp.core.ExchangeTypes;
import org.springframework.amqp.rabbit.annotation.Exchange;
import org.springframework.amqp.rabbit.annotation.Queue;
import org.springframework.amqp.rabbit.annotation.QueueBinding;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.io.IOException;
import java.util.List;

import static com.feitu.broadcast.config.RabbitMQConfig.*;
import static com.feitu.common.constant.ESconstant.BROADCAST_ANCHOR;
import static com.feitu.common.constant.ESconstant.BROADCAST_ROOM;

/**
 *mq消息消费者
 *@author LJ
 *@date
 */
@Component
public class EsMQHandler {
    @Autowired
    private IBroadcastCardUsingLogService broadcastCardUsingLogService;

    @Autowired
    private IBroadcastRoomService broadcastRoomService;
    @Autowired
    private ESSearchService esSearchService;
    @Autowired
    private ESUtiles esUtiles;

    /**
     * 房间列表
     * @param mes
     */
    @RabbitListener(bindings = @QueueBinding(
            value = @Queue(name = ROOM_LIST_QUEUE,durable = "true"),
            exchange = @Exchange(name = ES_EXCHANGE,type=ExchangeTypes.TOPIC),
            key = ROOM_LIST_KEY
    ))
    public void handleMessageRoomList(MQMessage mes) throws IOException {
        //判断type的操作
        //修改和删除操作就删除es原有数据
        if (mes.getType().getCode()==3 || mes.getType().getCode()==1){
            esUtiles.deleteDoc(BROADCAST_ROOM, mes.getId());
        }
        //修改和新增操作就向es插入数据
        if (mes.getType().getCode()==2  || mes.getType().getCode()==1) {
            //根据roomId查询mysql的的数据
            BroadcastRoomDto broadcastRoomDto = new BroadcastRoomDto();
            broadcastRoomDto.setRoomId( mes.getId());
            List<BroadcastRoomVo> list = broadcastRoomService.selectBroadcastRoomList(broadcastRoomDto);
            //插入es中
            esUtiles.addEsInfo(list,new BroadcastRoomEs());

        }

    }

    /**
     * 主播列表
     * @param mes
     */
    @RabbitListener(bindings = @QueueBinding(
            value = @Queue(name = ANCHOR_LIST_QUEUE,durable = "true"),
            exchange = @Exchange(name = ES_EXCHANGE,type=ExchangeTypes.TOPIC),
            key = ANCHOR_LIST_KEY
    ))
    public void handleMessageAnchorList(MQMessage mes) throws IOException {
        //判断type的操作
        //修改和删除操作就删除es原有数据
        if (mes.getType().getCode()==3 || mes.getType().getCode()==1){
            esUtiles.deleteDoc(BROADCAST_ANCHOR,mes.getId());
        }
        //修改和新增操作就向es插入数据
        if (mes.getType().getCode()==2  || mes.getType().getCode()==1) {
            //根据userId查询mysql的的数据
            List<BroadcastAnchorEs> byUserInfo = esSearchService.findByUserInfo(null,mes.getId());
            //插入es中
            esUtiles.addEsInfo(byUserInfo,new BroadcastRoomEs());
        }

    }
}
