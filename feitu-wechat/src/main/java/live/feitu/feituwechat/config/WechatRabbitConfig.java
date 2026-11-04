package live.feitu.feituwechat.config;

import org.springframework.amqp.core.Binding;
import org.springframework.amqp.core.BindingBuilder;
import org.springframework.amqp.core.Queue;
import org.springframework.amqp.core.TopicExchange;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class WechatRabbitConfig {

    public static final String EXCHANGE_NAME = "wechatpay_exchange";
    public static final String QUEUE_NAME_1 = "wechatpay_company_balance_update_queue";
    public static final String QUEUE_NAME_2 = "wechatpay_update_top_up_order_queue";
    public static final String QUEUE_NAME_3 = "wechatpay_update_index_queue";

    public static final String ROUTING_KEY = "wechatpay_callback_key";

    @Bean
    public TopicExchange wechatExchange() {
        return new TopicExchange(EXCHANGE_NAME);
    }

    @Bean
    public Queue wechatQueue1() {
        return new Queue(QUEUE_NAME_1, true);
    }

    @Bean
    public Queue wechatQueue2() {
        return new Queue(QUEUE_NAME_2, true);
    }

    @Bean
    public Queue wechatQueue3() {
        return new Queue(QUEUE_NAME_3, true);
    }
    @Bean
    public Binding wechatBinding1(Queue wechatQueue1, TopicExchange wechatExchange) {
        return BindingBuilder.bind(wechatQueue1).to(wechatExchange).with(ROUTING_KEY);
    }

    @Bean
    public Binding wechatBinding2(Queue wechatQueue2, TopicExchange wechatExchange) {
        return BindingBuilder.bind(wechatQueue2).to(wechatExchange).with(ROUTING_KEY);
    }

    @Bean
    public Binding wechatBinding3(Queue wechatQueue3, TopicExchange wechatExchange) {
        return BindingBuilder.bind(wechatQueue3).to(wechatExchange).with(ROUTING_KEY);
    }
}