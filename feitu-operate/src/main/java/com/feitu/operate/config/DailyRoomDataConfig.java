package com.feitu.operate.config;

import org.springframework.amqp.core.Binding;
import org.springframework.amqp.core.BindingBuilder;
import org.springframework.amqp.core.Queue;
import org.springframework.amqp.core.TopicExchange;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

//@Configuration
//public class DailyRoomDataConfig {
//    public static final String QUEUE_NAME_DAILY = "CreateDailyRoomDataQueue";
//    public static final String EXCHANGE_NAME = "CreateDailyRoomDataExchange";
//    public static final String ROUTING_KEY = "CreateDailyRoomDataKey";
//
//    @Bean
//    public Queue queueDailyRoomData() {
//        return new Queue(QUEUE_NAME_DAILY, true);
//    }
//
//    @Bean
//    public TopicExchange exchangeDailyRoomData() {
//        return new TopicExchange(EXCHANGE_NAME);
//    }
//
//    @Bean
//    public Binding bindingCycle(Queue queueDailyRoomData, TopicExchange exchangeDailyRoomData) {
//        return BindingBuilder.bind(queueDailyRoomData).to(exchangeDailyRoomData).with(ROUTING_KEY);
//    }
//}
