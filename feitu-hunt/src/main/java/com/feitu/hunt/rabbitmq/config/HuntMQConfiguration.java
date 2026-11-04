package com.feitu.hunt.rabbitmq.config;

import org.springframework.amqp.core.Binding;
import org.springframework.amqp.core.BindingBuilder;
import org.springframework.amqp.core.DirectExchange;
import org.springframework.amqp.core.Queue;
import org.springframework.amqp.rabbit.config.SimpleRabbitListenerContainerFactory;
import org.springframework.amqp.rabbit.connection.ConnectionFactory;
import org.springframework.amqp.rabbit.listener.RabbitListenerContainerFactory;
import org.springframework.amqp.support.converter.Jackson2JsonMessageConverter;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class HuntMQConfiguration {

    // 直连交换机
    public static final String HUNT_EXCHANGE_NAME = "hunt_exchange301";

    // 抽奖后续操作
    public static final String HUNT_AFTER_QUEUE = "hunt_after_queue301";

    // 直接路由键
    public static final String HUNT_AFTER_QUEUE_ROUTING_KEY = "hunt_after_queue_routing_key301";


    /**
     * 直接交换机
     *
     * @return
     */
    @Bean("huntExchange")
    public DirectExchange huntExchange() {
        return new DirectExchange(HUNT_EXCHANGE_NAME);
    }

    @Bean("huntAfterQueue")
    public Queue huntAfterQueue() {
        return new Queue(HUNT_AFTER_QUEUE, true);
    }

    @Bean("huntBinding")
    public Binding huntBinding(@Qualifier("huntAfterQueue") Queue queue, @Qualifier("huntExchange") DirectExchange exchange) {
        return BindingBuilder.bind(queue).to(exchange).with(HUNT_AFTER_QUEUE_ROUTING_KEY);
    }


    @Bean
    public RabbitListenerContainerFactory<?> rabbitHuntListenerContainerFactory(ConnectionFactory connectionFactory) {
        SimpleRabbitListenerContainerFactory factory = new SimpleRabbitListenerContainerFactory();
        factory.setConnectionFactory(connectionFactory);
        factory.setMessageConverter(new Jackson2JsonMessageConverter());
        return factory;
    }

}
