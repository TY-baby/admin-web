package com.feitu.board.config;

import org.springframework.amqp.core.Binding;
import org.springframework.amqp.core.BindingBuilder;
import org.springframework.amqp.core.Queue;
import org.springframework.amqp.core.TopicExchange;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class RoomTemporarilyConfig {
    public static final String QUEUE_NAME_TEMPORARILY = "CreateTemporarilyDailyRoomDataQueue123";
    public static final String EXCHANGE_NAME = "CreateTemporarilyDailyRoomDataExchange123";
    public static final String ROUTING_KEY = "CreateTemporarilyDailyRoomDataKey123";

    @Bean
    public Queue queueTemporarilyDailyRoomData() {
        return new Queue(QUEUE_NAME_TEMPORARILY, true);
    }

    @Bean
    public TopicExchange exchangeTemporarilyDailyRoomData() {
        return new TopicExchange(EXCHANGE_NAME);
    }

    @Bean
    public Binding bindingTemporarilyDailyRoomData(Queue queueTemporarilyDailyRoomData, TopicExchange exchangeTemporarilyDailyRoomData) {
        return BindingBuilder.bind(queueTemporarilyDailyRoomData).to(exchangeTemporarilyDailyRoomData).with(ROUTING_KEY);
    }
}
