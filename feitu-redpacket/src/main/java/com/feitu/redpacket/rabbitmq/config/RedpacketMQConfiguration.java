package com.feitu.redpacket.rabbitmq.config;

import org.springframework.amqp.core.*;
import org.springframework.amqp.rabbit.config.SimpleRabbitListenerContainerFactory;
import org.springframework.amqp.rabbit.connection.ConnectionFactory;
import org.springframework.amqp.rabbit.listener.RabbitListenerContainerFactory;
import org.springframework.amqp.support.converter.Jackson2JsonMessageConverter;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class RedpacketMQConfiguration {
    //延迟交换机
    public static final String DELAY_RED_EXCHANGE = "delay_red_exchange"; // 红包
    // 直连交换机
    public static final String RED_PACKET_EXCHANGE_NAME = "redpacket_exchange301";
    // 红包延迟队列
    public static final String DELAY_RED_QUEUE = "delay_red_queue";


    // 红包后续操作
    public static final String RED_PACKET_AFTER_QUEUE = "redpacket_after_queue301";

    // 直接路由键
    public static final String RED_PACKET_AFTER_QUEUE_ROUTING_KEY = "redpacket_after_queue_routing_key301";
    //延迟键
    public static final String DELAY_RED_QUEUE_ROUTING_KEY = "delay_red_queue_routing_key";

    /**
     * 直接交换机
     *
     * @return
     */
    @Bean("redpacketExchange")
    public DirectExchange huntExchange() {
        return new DirectExchange(RED_PACKET_EXCHANGE_NAME);
    }

    @Bean("redpacketAfterQueue")
    public Queue huntAfterQueue() {
        return new Queue(RED_PACKET_AFTER_QUEUE, true);
    }

    @Bean("redpacketBinding")
    public Binding huntBinding(@Qualifier("redpacketAfterQueue") Queue queue, @Qualifier("redpacketExchange") DirectExchange exchange) {
        return BindingBuilder.bind(queue).to(exchange).with(RED_PACKET_AFTER_QUEUE_ROUTING_KEY);
    }

    @Bean("delayRedExchange")
    public DirectExchange delayRedExchange(){
        return ExchangeBuilder
                .directExchange(DELAY_RED_EXCHANGE)
                //delayed标记当前交换机是一个具备延迟效果的交换机，类型默认是direct直接模式
                .delayed()
                .durable(true)
                .build();
    }

    @Bean("delayRedQueue")
    public Queue delayNobleQueue(){
        return new Queue(DELAY_RED_QUEUE, true, false, false);
    }

    @Bean("delayRedBinding")
    public Binding delayNobleBinding(@Qualifier("delayRedQueue")Queue queue,
                                     @Qualifier("delayRedExchange")DirectExchange exchange){
        return BindingBuilder.bind(queue).to(exchange).with(DELAY_RED_QUEUE_ROUTING_KEY);
    }





    @Bean
    public RabbitListenerContainerFactory<?> rabbitRedpacketListenerContainerFactory(ConnectionFactory connectionFactory) {
        SimpleRabbitListenerContainerFactory factory = new SimpleRabbitListenerContainerFactory();
        factory.setConnectionFactory(connectionFactory);
        factory.setMessageConverter(new Jackson2JsonMessageConverter());
        return factory;
    }
}
