package com.feitu.common.rabbitmq;

import org.springframework.amqp.core.*;
import org.springframework.amqp.rabbit.config.SimpleRabbitListenerContainerFactory;
import org.springframework.amqp.rabbit.connection.ConnectionFactory;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.amqp.rabbit.listener.RabbitListenerContainerFactory;
import org.springframework.amqp.support.converter.Jackson2JsonMessageConverter;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;


/**
 *	\* @param null description
 *  \* @Date 2023/11/19 17:19
 *  \* @Author Predator
 *  \* @Description
 *  \*  配置RabbitTemplate消息确认机制
 **/
@Configuration
public class  RabbitTemplateConfig{
    //死信交换机
    public static final String DEAD_LETTER_EXCHANGE = "deadletter.exchange";
    //死信队列
    public static final String DEAD_LETTER_QUEUEA_NAME = "deadletter.queuea";
    //死信路由key
    public static final String DEAD_LETTER_QUEUEA_ROUTING_KEY = "deadletter.queuea.a.#";

    // 声明死信Exchange
    @Bean("deadLetterExchange")
    public TopicExchange deadLetterExchange(){
        return ExchangeBuilder
                .topicExchange(DEAD_LETTER_EXCHANGE)
                .durable(true)
                .build();
    }

    // 声明死信队列A
    @Bean("deadLetterQueueA")
    public Queue deadLetterQueueA(){
        return new Queue(DEAD_LETTER_QUEUEA_NAME);
    }

    // 声明死信队列A绑定关系
    @Bean
    public Binding deadLetterBindingA(@Qualifier("deadLetterQueueA") Queue queue,
                                      @Qualifier("deadLetterExchange") TopicExchange exchange){
        return BindingBuilder.bind(queue).to(exchange).with(DEAD_LETTER_QUEUEA_ROUTING_KEY);
    }

    @Bean
    public RabbitTemplate createRabbitTemplate(ConnectionFactory connectionFactory){
        RabbitTemplate rabbitTemplate = new RabbitTemplate();
        rabbitTemplate.setConnectionFactory(connectionFactory);
        //序列化参数对象
        rabbitTemplate.setMessageConverter(new Jackson2JsonMessageConverter());
        //设置开启Mandatory,才能触发回调函数,无论消息推送结果怎么样都强制调用回调函数
        rabbitTemplate.setMandatory(true);

        //消息确认
        rabbitTemplate.setConfirmCallback((correlationData, ack, cause) -> {
            System.out.println("ConfirmCallback:     "+"相关数据："+correlationData);
            System.out.println("ConfirmCallback:     "+"确认情况："+ack);
            System.out.println("ConfirmCallback:     "+"原因："+cause);
        });

        //消息消费
        rabbitTemplate.setReturnsCallback(returned -> {
            System.out.println("ReturnCallback:     "+"消息："+returned.getMessage());
            System.out.println("ReturnCallback:     "+"回应码："+returned.getReplyCode());
            System.out.println("ReturnCallback:     "+"回应信息："+returned.getReplyText());
            System.out.println("ReturnCallback:     "+"交换机："+returned.getExchange());
            System.out.println("ReturnCallback:     "+"路由键："+returned.getRoutingKey());
        });

        return rabbitTemplate;
    }
    @Bean
    public RabbitListenerContainerFactory<?> rabbitListenerContainerFactory(ConnectionFactory connectionFactory){
        SimpleRabbitListenerContainerFactory factory = new SimpleRabbitListenerContainerFactory();
        factory.setConnectionFactory(connectionFactory);
        factory.setMessageConverter(new Jackson2JsonMessageConverter());
        return factory;
    }

}
