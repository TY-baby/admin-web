package com.feitu.common.rabbitmq;


import org.springframework.amqp.core.*;
import org.springframework.amqp.rabbit.config.SimpleRabbitListenerContainerFactory;
import org.springframework.amqp.rabbit.connection.ConnectionFactory;
import org.springframework.amqp.rabbit.listener.RabbitListenerContainerFactory;
import org.springframework.amqp.support.converter.Jackson2JsonMessageConverter;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * 延迟消息的配置类
 */
@Configuration
public class TitivateRoomRabbitMQConfiguration {

    //延迟交换机
    public static final String DELAY_ATTIRE_EXCHANGE = "delay_attire_exchange"; //装饰
    public static final String DELAY_SPECIAL_EXCHANGE = "delay_special_exchange"; // 靓号
    public static final String DELAY_VIP_EXCHANGE = "delay_vip_exchange"; // VIP
    public static final String DELAY_NOBLE_EXCHANGE = "delay_noble_exchange"; // 贵族
    public static final String DELAY_CARD_EXCHANGE = "delay_card_exchange"; //热门
    //装饰延迟队列
    public static final String DELAY_QUEUE = "delay_queue";
    // 靓号延迟队列
    public static final String DELAY_SPECIAL_QUEUE = "delay_special_queue";
    //VIP
    public static final String DELAY_VIP_QUEUE = "delay_vip_queue";

    // 贵族延迟队列
    public static final String DELAY_NOBLE_QUEUE = "delay_noble_queue";
    public static final String REMIND_SENDER = "remind_sender";
    //热门延迟队列
    public static final String DELAY_CARD_QUEUE = "delay_card_queue";
    //延迟路由键
    public static final String DELAY_QUEUE_ROUTING_KEY = "delay_queue_routing_key";
    public static final String DELAY_SPECIAL_QUEUE_ROUTING_KEY = "delay_special_queue_routing_key";
    public static final String DELAY_VIP_QUEUE_ROUTING_KEY = "delay_vip_queue_routing_key";
    public static final String DELAY_CARD_QUEUE_ROUTING_KEY = "delay_card_queue_routing_key";
    public static final String DELAY_NOBLE_QUEUE_ROUTING_KEY = "delay_noble_queue_routing_key";

    //延迟交换机
    @Bean("delayAttireExchange")
    public DirectExchange delayAttireExchange(){
        return ExchangeBuilder
                .directExchange(DELAY_ATTIRE_EXCHANGE)
            	//delayed标记当前交换机是一个具备延迟效果的交换机，类型默认是direct直接模式
                .delayed()
                .durable(true)
                .build();
    }

    @Bean("delaySpecialExchange")
    public DirectExchange delaySpecialExchange(){
        return ExchangeBuilder
                .directExchange(DELAY_SPECIAL_EXCHANGE)
                //delayed标记当前交换机是一个具备延迟效果的交换机，类型默认是direct直接模式
                .delayed()
                .durable(true)
                .build();
    }
    @Bean("delayVipExchange")
    public DirectExchange delayVipExchange(){
        return ExchangeBuilder
                .directExchange(DELAY_VIP_EXCHANGE)
                //delayed标记当前交换机是一个具备延迟效果的交换机，类型默认是direct直接模式
                .delayed()
                .durable(true)
                .build();
    }

    @Bean("delayNobleExchange")
    public DirectExchange delayNobleExchange(){
        return ExchangeBuilder
                .directExchange(DELAY_NOBLE_EXCHANGE)
                //delayed标记当前交换机是一个具备延迟效果的交换机，类型默认是direct直接模式
                .delayed()
                .durable(true)
                .build();
    }

    @Bean("delayCardExchange")
    public DirectExchange delayCardExchange(){
        return ExchangeBuilder
                .directExchange(DELAY_CARD_EXCHANGE)
                //delayed标记当前交换机是一个具备延迟效果的交换机，类型默认是direct直接模式
                .delayed()
                .durable(true)
                .build();
    }


    //装饰延迟队列
    @Bean("delayQueue")
    public Queue delayQueue(){
        return new Queue(DELAY_QUEUE, true, false, false);
    }

    //靓号延迟队列
    @Bean("delaySpecialQueue")
    public Queue delaySpecialQueue(){
        return new Queue(DELAY_SPECIAL_QUEUE, true, false, false);
    }
    //vip延迟队列
    @Bean("delayVipQueue")
    public Queue delayVipQueue(){
        return new Queue(DELAY_VIP_QUEUE, true, false, false);
    }

    //热门延迟队列
    @Bean("delayCardQueue")
    public Queue delayCardQueue(){
        return new Queue(DELAY_CARD_QUEUE, true, false, false);
    }

    // 贵族延迟队列
    @Bean("delayNobleQueue")
    public Queue delayNobleQueue(){
        return new Queue(DELAY_NOBLE_QUEUE, true, false, false);
    }


    //延迟队列和延迟交换机进行绑定---装饰
    @Bean("delayBinding")
    public Binding delayBinding(@Qualifier("delayQueue")Queue queue,
                                @Qualifier("delayAttireExchange")DirectExchange exchange){
        return BindingBuilder.bind(queue).to(exchange).with(DELAY_QUEUE_ROUTING_KEY);
    }

    //延迟队列和延迟交换机进行绑定---靓号
    @Bean("delaySpecialBinding")
    public Binding delaySpecialBinding(@Qualifier("delaySpecialQueue")Queue queue,
                                       @Qualifier("delaySpecialExchange")DirectExchange exchange){
        return BindingBuilder.bind(queue).to(exchange).with(DELAY_SPECIAL_QUEUE_ROUTING_KEY);
    }

    //延迟队列和延迟交换机进行绑定---热门
    @Bean("delayCardBinding")
    public Binding delayCardBinding(@Qualifier("delayCardQueue")Queue queue,
                                       @Qualifier("delayCardExchange")DirectExchange exchange){
        return BindingBuilder.bind(queue).to(exchange).with(DELAY_CARD_QUEUE_ROUTING_KEY);
    }
    //延迟队列和延迟交换机进行绑定---VIP
    @Bean("delayVipBinding")
    public Binding delayVipBinding(@Qualifier("delayVipQueue")Queue queue,
                                       @Qualifier("delayVipExchange")DirectExchange exchange){
        return BindingBuilder.bind(queue).to(exchange).with(DELAY_VIP_QUEUE_ROUTING_KEY);
    }

    @Bean("delayNobleBinding")
    public Binding delayNobleBinding(@Qualifier("delayNobleQueue")Queue queue,
                                    @Qualifier("delayNobleExchange")DirectExchange exchange){
        return BindingBuilder.bind(queue).to(exchange).with(DELAY_NOBLE_QUEUE_ROUTING_KEY);
    }

    @Bean
    public RabbitListenerContainerFactory<?> rabbitTitivateRoomListenerContainerFactory(ConnectionFactory connectionFactory){
        SimpleRabbitListenerContainerFactory factory = new SimpleRabbitListenerContainerFactory();
        factory.setConnectionFactory(connectionFactory);
        factory.setMessageConverter(new Jackson2JsonMessageConverter());
        return factory;
    }



}
