package com.feitu.broadcast.config;

import org.springframework.amqp.support.converter.Jackson2JsonMessageConverter;
import org.springframework.amqp.support.converter.MessageConverter;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
@Configuration
public class RabbitMQConfig {
    /**
     * 交换机
     */
    public static final String ES_EXCHANGE = "es_exchange";
    /**
     * key
     */

    //房间列表key
    public static final String ROOM_LIST_KEY = "room_list_key";
    //房间列表key
    public static final String ANCHOR_LIST_KEY = "anchor_list_key";

    /**
     * 队列
     */

    //房间列表队列
    public static final String ROOM_LIST_QUEUE = "room_list_queue";
    //主播列表队列
    public static final String ANCHOR_LIST_QUEUE = "anchor_list_queue";



    @Bean
    public MessageConverter jacksonMessageConvertor(){
        return new Jackson2JsonMessageConverter();
    }
}
