package com.feitu.operate.config;

import org.springframework.amqp.core.Binding;
import org.springframework.amqp.core.BindingBuilder;
import org.springframework.amqp.core.Queue;
import org.springframework.amqp.core.TopicExchange;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

//@Configuration
//public class WeeklyRoomRewardsConfig {
//    public static final String QUEUE_NAME_WEEKLY = "CreateWeeklyRoomRewardsQueue";
//    public static final String EXCHANGE_NAME = "CreateWeeklyRoomRewardsExchange";
//    public static final String ROUTING_KEY = "CreateWeeklyRoomRewardsMonthKey";
//
//    @Bean
//    public Queue queueWeeklyRoomRewards() {
//        return new Queue(QUEUE_NAME_WEEKLY, true);
//    }
//
//    @Bean
//    public TopicExchange exchangeWeeklyRoomRewards() {
//        return new TopicExchange(EXCHANGE_NAME);
//    }
//
//    @Bean
//    public Binding bindingWeeklyRoomRewards(Queue queueWeeklyRoomRewards, TopicExchange exchangeWeeklyRoomRewards) {
//        return BindingBuilder.bind(queueWeeklyRoomRewards).to(exchangeWeeklyRoomRewards).with(ROUTING_KEY);
//    }
//}
