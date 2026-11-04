package com.feitu.broadcast.producer;

import com.feitu.broadcast.domain.es.MQMessage;
import com.feitu.broadcast.enums.CRUDEnum;
import com.feitu.common.rabbitmq.TitivateRoomRabbitMQConfiguration;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

/**
 *
 *@author LJ
 *@date 2023/12/7
 */
@Component
public class EsMQSend {
    @Value("${spring.elasticsearch.custom.enable-es-creates-auto}")
    private Boolean enableESCreatesAuto;
    @Autowired
    private RabbitTemplate rabbitTemplate;

    /**
     *
     * @param index 索引名
     * @param id 文档id
     * @param type 操作类型
     */
    public void sendMsg(String index, Long id, CRUDEnum type){
        enableESCreatesAuto = false;
          if (enableESCreatesAuto) rabbitTemplate.convertAndSend(TitivateRoomRabbitMQConfiguration.DELAY_SPECIAL_EXCHANGE, TitivateRoomRabbitMQConfiguration.DELAY_SPECIAL_QUEUE_ROUTING_KEY, new MQMessage(index,id,type));
        }
}
