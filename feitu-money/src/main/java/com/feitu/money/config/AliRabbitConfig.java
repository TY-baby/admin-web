package com.feitu.money.config;

import org.springframework.amqp.core.Binding;
import org.springframework.amqp.core.BindingBuilder;
import org.springframework.amqp.core.Queue;
import org.springframework.amqp.core.TopicExchange;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class AliRabbitConfig {

    public static final String EXCHANGE_NAME = "alipay_exchange";
    public static final String QUEUE_NAME_1 = "alipay_company_balance_update_queue";
    public static final String QUEUE_NAME_2 = "alipay_update_top_up_order_queue";
    public static final String QUEUE_NAME_3 = "alipay_update_index_queue";

    public static final String ROUTING_KEY = "alipay_callback_key";

    @Bean
    public TopicExchange aliExchange() {
        return new TopicExchange(EXCHANGE_NAME);
    }

    @Bean
    public Queue aliQueue1() {
        return new Queue(QUEUE_NAME_1, true);
    }

    @Bean
    public Queue aliQueue2() {
        return new Queue(QUEUE_NAME_2, true);
    }

    @Bean
    public Queue aliQueue3() {
        return new Queue(QUEUE_NAME_3, true);
    }
    @Bean
    public Binding aliBinding1(Queue aliQueue1, TopicExchange aliExchange) {
        return BindingBuilder.bind(aliQueue1).to(aliExchange).with(ROUTING_KEY);
    }

    @Bean
    public Binding aliBinding2(Queue aliQueue2, TopicExchange aliExchange) {
        return BindingBuilder.bind(aliQueue2).to(aliExchange).with(ROUTING_KEY);
    }

    @Bean
    public Binding aliBinding3(Queue aliQueue3, TopicExchange aliExchange) {
        return BindingBuilder.bind(aliQueue3).to(aliExchange).with(ROUTING_KEY);
    }
}
