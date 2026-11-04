package com.feitu.noble.rabbitmq.config;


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

/**
 * 消息的配置类
 */
@Configuration
public class NobleRabbitMQConfiguration {


    // 直连交换机
    public static final String NOBLE_EXCHANGE_NAME = "noble_exchange";


    public static final String NOBLE_RECORD_QUEUE = "noble_record_queue";


    // 直接路由键
    public static final String NOBLE_RECORD_QUEUE_ROUTING_KEY = "noble_record_queue_routing_key";

    /**
     * 直接交换机
     *
     * @return
     */
    @Bean("nobleExchange")
    public DirectExchange nobleExchange() {
        return new DirectExchange(NOBLE_EXCHANGE_NAME);
    }

    /**
     * 贵族队列
     *
     * @return
     */
    @Bean("nobleRecordQueue")
    public Queue nobleRecordQueue() {
        return new Queue(NOBLE_RECORD_QUEUE, true);
    }

    @Bean("nobleBinding")
    public Binding nobleBinding(@Qualifier("nobleRecordQueue") Queue queue, @Qualifier("nobleExchange") DirectExchange exchange) {
        return BindingBuilder.bind(queue).to(exchange).with(NOBLE_RECORD_QUEUE_ROUTING_KEY);
    }


    @Bean
    public RabbitListenerContainerFactory<?> rabbitNobleListenerContainerFactory(ConnectionFactory connectionFactory){
        SimpleRabbitListenerContainerFactory factory = new SimpleRabbitListenerContainerFactory();
        factory.setConnectionFactory(connectionFactory);
        factory.setMessageConverter(new Jackson2JsonMessageConverter());
        return factory;
    }





}
