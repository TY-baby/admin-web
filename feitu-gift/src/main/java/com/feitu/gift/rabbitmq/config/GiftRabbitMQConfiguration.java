package com.feitu.gift.rabbitmq.config;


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
public class GiftRabbitMQConfiguration {


    // 直连交换机
    public static final String GIFT_EXCHANGE_NAME = "gift_exchange";

    // 赠送礼物队列 厅内
    public static final String GIFT_RECORD_QUEUE = "gift_record_queue";

    // 厅外
    public static final String GIFT_GIVE_QUEUE = "gift_give_queue";
    public static final String GIFT_SENDZEGO_QUEUE = "GIFT_SENDZEGO_QUEUE";

    // 直接路由键
    public static final String GIFT_RECORD_QUEUE_ROUTING_KEY = "gift_record_queue_routing_key";
    public static final String GIFT_GIVE_GIFT_QUEUE_ROUTING_KEY = "gift_give_gift_queue_routing_key";
    public static final String GIFT_SENDZEGO_QUEUE_ROUTING_KEY = "gift_sendzego_queue_routing_key";


    /**
     * 直接交换机
     *
     * @return
     */
    @Bean("giftExchange")
    public DirectExchange giftExchange() {
        return new DirectExchange(GIFT_EXCHANGE_NAME);
    }

    /**
     * 礼物赠送队列
     *
     * @return
     */
    @Bean("giftSendzegoQueue")
    public Queue giftSendzegoQueue() {
        return new Queue(GIFT_SENDZEGO_QUEUE, true);
    }

    @Bean("giftSendZEGOgiftBinding")
    public Binding giftSendZEGOgiftBinding(@Qualifier("giftSendzegoQueue") Queue queue, @Qualifier("giftExchange") DirectExchange exchange) {
        return BindingBuilder.bind(queue).to(exchange).with(GIFT_SENDZEGO_QUEUE_ROUTING_KEY);
    }

    @Bean("giftGiveQueue")
    public Queue giftGiveQueue() {
        return new Queue(GIFT_GIVE_QUEUE, true);
    }

    @Bean("giftGiveBinding")
    public Binding giftGiveBinding(@Qualifier("giftGiveQueue") Queue queue, @Qualifier("giftExchange") DirectExchange exchange) {
        return BindingBuilder.bind(queue).to(exchange).with(GIFT_GIVE_GIFT_QUEUE_ROUTING_KEY);
    }

    @Bean("giftRecordQueue")
    public Queue giftRecordQueue() {
        return new Queue(GIFT_RECORD_QUEUE, true);
    }

    @Bean("giftBinding")
    public Binding giftBinding(@Qualifier("giftRecordQueue") Queue queue, @Qualifier("giftExchange") DirectExchange exchange) {
        return BindingBuilder.bind(queue).to(exchange).with(GIFT_RECORD_QUEUE_ROUTING_KEY);
    }





    @Bean
    public RabbitListenerContainerFactory<?> rabbitGiftListenerContainerFactory(ConnectionFactory connectionFactory){
        SimpleRabbitListenerContainerFactory factory = new SimpleRabbitListenerContainerFactory();
        factory.setConnectionFactory(connectionFactory);
        factory.setMessageConverter(new Jackson2JsonMessageConverter());
        return factory;
    }





}
