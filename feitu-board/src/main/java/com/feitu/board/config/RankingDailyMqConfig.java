package com.feitu.board.config;

import org.springframework.amqp.core.Binding;
import org.springframework.amqp.core.BindingBuilder;
import org.springframework.amqp.core.Queue;
import org.springframework.amqp.core.TopicExchange;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class RankingDailyMqConfig {
    public static final String QUEUE_NAME_DAILY = "RankingDailyQueue";
    public static final String EXCHANGE_NAME = "RankingDailyExchange";
    public static final String ROUTING_KEY = "RankingDailyKey";

    @Bean
    public Queue queueRankingDaily() {
        return new Queue(QUEUE_NAME_DAILY, true);
    }

    @Bean
    public TopicExchange exchangeRankingDaily() {
        return new TopicExchange(EXCHANGE_NAME);
    }

    @Bean
    public Binding bindingRankingDaily(Queue queueRankingDaily, TopicExchange exchangeRankingDaily) {
        return BindingBuilder.bind(queueRankingDaily).to(exchangeRankingDaily).with(ROUTING_KEY);
    }
}
