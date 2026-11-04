package com.feitu.money.config;

import org.springframework.amqp.core.Binding;
import org.springframework.amqp.core.BindingBuilder;
import org.springframework.amqp.core.Queue;
import org.springframework.amqp.core.TopicExchange;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class FamilySettlementMqCycleConfig {
    public static final String QUEUE_NAME_CYCLE = "FamilySettlementCycleQueue";
    public static final String EXCHANGE_NAME = "FamilySettlementCycleExchange";
    public static final String ROUTING_KEY = "FamilySettlementCycleKey";

    @Bean
    public Queue queueCycle() {
        return new Queue(QUEUE_NAME_CYCLE, true);
    }

    @Bean
    public TopicExchange exchangeCycle() {
        return new TopicExchange(EXCHANGE_NAME);
    }

    @Bean
    public Binding bindingCycle(Queue queueCycle, TopicExchange exchangeCycle) {
        return BindingBuilder.bind(queueCycle).to(exchangeCycle).with(ROUTING_KEY);
    }
}
