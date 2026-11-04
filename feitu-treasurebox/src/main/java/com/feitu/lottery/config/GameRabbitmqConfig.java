package com.feitu.lottery.config;

import org.springframework.amqp.core.Binding;
import org.springframework.amqp.core.BindingBuilder;
import org.springframework.amqp.core.Queue;
import org.springframework.amqp.core.TopicExchange;
import org.springframework.amqp.rabbit.config.SimpleRabbitListenerContainerFactory;
import org.springframework.amqp.rabbit.connection.ConnectionFactory;
import org.springframework.amqp.support.converter.Jackson2JsonMessageConverter;
import org.springframework.amqp.support.converter.MessageConverter;
import org.springframework.boot.autoconfigure.amqp.SimpleRabbitListenerContainerFactoryConfigurer;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class GameRabbitmqConfig {

    // 直连交换机
    public static final String GAME_EXCHANGE = "game_exchange";

    // 路由键
    public static final String GAME_ROUTING_KEY = "game_routing_key";

    // 宝箱消息队列
    public static final String TREASUREBOX_GAME_QUEUE = "treasurebox_game_queue";
    public static final String TREASUREBOX_GAME_GIFT_QUEUE = "treasurebox_game_gift_queue222";

    // 塔罗牌
    public static final String MAGIC_GAME_QUEUE = "magic_game_queue";

    // 人鱼
    public static final String SEAPEOPLE_GAME_QUEUE = "seapeople_game_queue";

    // 扭蛋机
    public static final String GASHAPON_MACHINE_QUEUE = "gashapon_machine_queue";

    // 线程数
    public static final int MAXIMUM_NUMBER_OF_THREADS = 30;
    public static final int NUMBER_OF_THREADS = 20;

    /**
     * 塔罗牌、扭蛋机用
     * @param configurer
     * @param connectionFactory
     * @return
     */
//    @Bean("customContainerFactory")
//    public SimpleRabbitListenerContainerFactory containerFactory(SimpleRabbitListenerContainerFactoryConfigurer configurer,
//                                                                 ConnectionFactory connectionFactory) {
//        SimpleRabbitListenerContainerFactory factory = new SimpleRabbitListenerContainerFactory();
//        //线程数
//        factory.setConcurrentConsumers(NUMBER_OF_THREADS);
//        //最大线程数
//        factory.setMaxConcurrentConsumers(MAXIMUM_NUMBER_OF_THREADS);
//        configurer.configure(factory, connectionFactory);
//        return factory;
//    }

    /**
     * 宝箱用
     * @param configurer
     * @param connectionFactory
     * @return
     */
    @Bean("boxContainerFactory")
    public SimpleRabbitListenerContainerFactory boxContainerFactory(SimpleRabbitListenerContainerFactoryConfigurer configurer,
                                                                 ConnectionFactory connectionFactory) {
        SimpleRabbitListenerContainerFactory factory = new SimpleRabbitListenerContainerFactory();
        //线程数
        factory.setConcurrentConsumers(NUMBER_OF_THREADS);
        //最大线程数
        factory.setMaxConcurrentConsumers(MAXIMUM_NUMBER_OF_THREADS);
        configurer.configure(factory, connectionFactory);
        return factory;
    }

    // 注册直连交换机
    @Bean
    public TopicExchange gameExchange() {
        return new TopicExchange(GAME_EXCHANGE);
    }

    // 宝箱
    @Bean
    public Queue treasureboxGameQueue() {
        return new Queue(TREASUREBOX_GAME_QUEUE, true);
    }
    @Bean
    public Queue treasureboxGameGiftQueue() {
        return new Queue(TREASUREBOX_GAME_GIFT_QUEUE, true);
    }

    // 塔罗牌
    @Bean
    public Queue magicGameQueue() {
        return new Queue(MAGIC_GAME_QUEUE, true);
    }

    // 人鱼
    @Bean
    public Queue seapeopleGameQueue() {
        return new Queue(SEAPEOPLE_GAME_QUEUE, true);
    }

    // 扭蛋机
    @Bean
    public Queue gashaponGameQueue() {
        return new Queue(GASHAPON_MACHINE_QUEUE, true);
    }

    // 宝箱
    @Bean
    public Binding treasureboxBind(Queue treasureboxGameQueue, TopicExchange gameExchange) {
        return BindingBuilder.bind(treasureboxGameQueue).to(gameExchange).with(GAME_ROUTING_KEY);
    }



    // 塔罗牌
    @Bean
    public Binding magicBind(Queue magicGameQueue, TopicExchange gameExchange) {
        return BindingBuilder.bind(magicGameQueue).to(gameExchange).with(GAME_ROUTING_KEY);
    }

    // 人鱼
    @Bean
    public Binding seapeopleBind(Queue seapeopleGameQueue, TopicExchange gameExchange) {
        return BindingBuilder.bind(seapeopleGameQueue).to(gameExchange).with(GAME_ROUTING_KEY);
    }

    // 扭蛋机
    @Bean
    public Binding gashaponBind(Queue gashaponGameQueue, TopicExchange gameExchange) {
        return BindingBuilder.bind(gashaponGameQueue).to(gameExchange).with(GAME_ROUTING_KEY);
    }

    @Bean
    public MessageConverter messageConverter() {
        return new Jackson2JsonMessageConverter();
    }

}
