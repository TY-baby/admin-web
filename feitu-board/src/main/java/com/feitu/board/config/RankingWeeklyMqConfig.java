package com.feitu.board.config;

import org.springframework.amqp.core.Binding;
import org.springframework.amqp.core.BindingBuilder;
import org.springframework.amqp.core.Queue;
import org.springframework.amqp.core.TopicExchange;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class RankingWeeklyMqConfig {
    public static final String QUEUE_NAME_WEEKLY = "RankingWeeklyQueue";
    public static final String EXCHANGE_NAME = "RankingWeeklyExchange";
    public static final String ROUTING_KEY = "RankingWeeklyKey";

    @Bean
    public Queue queueRankingWeekly() {
        return new Queue(QUEUE_NAME_WEEKLY, true);
    }

    @Bean
    public TopicExchange exchangeRankingWeekly() {
        return new TopicExchange(EXCHANGE_NAME);
    }

    @Bean
    public Binding bindingRankingWeekly(Queue queueRankingWeekly, TopicExchange exchangeRankingWeekly) {
        return BindingBuilder.bind(queueRankingWeekly).to(exchangeRankingWeekly).with(ROUTING_KEY);
    }
}
