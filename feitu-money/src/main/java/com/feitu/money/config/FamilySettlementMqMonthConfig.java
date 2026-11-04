package com.feitu.money.config;

import org.springframework.amqp.core.Binding;
import org.springframework.amqp.core.BindingBuilder;
import org.springframework.amqp.core.Queue;
import org.springframework.amqp.core.TopicExchange;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class FamilySettlementMqMonthConfig {
    public static final String QUEUE_NAME_MONTH = "FamilySettlementMonthQueue";
    public static final String EXCHANGE_NAME = "FamilySettlementMonthExchange";
    public static final String ROUTING_KEY = "FamilySettlementMonthKey";

    @Bean
    public Queue queueMonth() {
        return new Queue(QUEUE_NAME_MONTH, true);
    }

    @Bean
    public TopicExchange exchangeMonth() {
        return new TopicExchange(EXCHANGE_NAME);
    }

    @Bean
    public Binding bindingMonth(Queue queueMonth, TopicExchange exchangeMonth) {
        return BindingBuilder.bind(queueMonth).to(exchangeMonth).with(ROUTING_KEY);
    }
}
