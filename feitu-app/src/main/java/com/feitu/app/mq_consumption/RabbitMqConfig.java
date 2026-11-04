package com.feitu.app.mq_consumption;

import com.feitu.common.rabbitmq.RabbitTemplateConfig;
import org.springframework.amqp.core.*;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * \* @author: Predator
 * \* Date: 2023/11/17 18:12
 * \* Description:
 * \
 */
@Configuration
public class RabbitMqConfig {

    //个人信息
    public static final String INFORMATION_EXCHANGE = "informationa_exchange";
    public static final String INFORMATION_DETECTION_QUEUE = "informationa_detection_queue";

    public static final String INFORMATION_ROUTING_KEY = "informationa.information.#";

    //实名认证
    public static final String  REAL_AUTH_EXCHANGE= "real_auth_exchange";
    public static final String REAL_AUTH_QUEUE = "real_auth_queue";
    public static final String REAL_AUTH_ROUTING_KEY = "real_auth.#";

    //后台工会注册
    public static final String BROADCAST_GUILD_EXCHANGE = "broadcast_guild_exchange";
    public static final String BROADCAST_GUILD_QUEUE = "broadcast_guild_exchange";
    public static final String BROADCAST_GUILD_ROUTING_KEY = "broadcast_guild.#";

    /*************************个人信息*************************************/
    @Bean(INFORMATION_EXCHANGE)
    public TopicExchange INFORMATION_EXCHANGE(){
        //durable(true) 持久化，mq重启之后交换机还在
        return ExchangeBuilder.topicExchange(INFORMATION_EXCHANGE).durable(true).build();
    }

    //个人信息检测队列
    @Bean(INFORMATION_DETECTION_QUEUE)
    public Queue getInformationQueue(){
        return QueueBuilder
                .durable(INFORMATION_DETECTION_QUEUE)
                //死信交换机声明
                .withArgument("x-dead-letter-exchange", RabbitTemplateConfig.DEAD_LETTER_EXCHANGE)
                //死信消息的路由key
                .withArgument("x-dead-letter-routing-key", "deadletter.queuea.a.information")
                .build();
    }



    /*************************实名认证*************************************/
    @Bean(REAL_AUTH_EXCHANGE)
    public TopicExchange REAL_AUTH_EXCHANGE(){
        //durable(true) 持久化，mq重启之后交换机还在
        return ExchangeBuilder.topicExchange(REAL_AUTH_EXCHANGE).durable(true).build();
    }

    @Bean(REAL_AUTH_QUEUE)
    public Queue getRealAuthQueue(){
        return new Queue(REAL_AUTH_QUEUE);
    }

    @Bean
    public Binding getRealAuthBinding(@Qualifier(REAL_AUTH_QUEUE)Queue realAuthQueue,
                                         @Qualifier(REAL_AUTH_EXCHANGE)TopicExchange exchange){
        return BindingBuilder.bind(realAuthQueue).to(exchange).with(REAL_AUTH_ROUTING_KEY);
    }
}
