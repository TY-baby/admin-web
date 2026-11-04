package com.feitu.app.mq_consumption.handler;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.feitu.app.app.domain.dto.FeituRealAuthImgDto;
import com.feitu.app.domain.FeituInformationArtificialExamine;
import com.feitu.app.service.IFeituInformationArtificialExamineService;
import com.feitu.common.rabbitmq.RabbitTemplateConfig;
import com.feitu.system.domain.vo.InformationMQ;
import com.rabbitmq.client.Channel;
import org.springframework.amqp.core.ExchangeTypes;
import org.springframework.amqp.core.Message;
import org.springframework.amqp.rabbit.annotation.Exchange;
import org.springframework.amqp.rabbit.annotation.Queue;
import org.springframework.amqp.rabbit.annotation.QueueBinding;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.messaging.handler.annotation.Payload;
import org.springframework.stereotype.Component;
import org.springframework.util.ObjectUtils;

import java.io.IOException;

/**
 * \* @author: Predator
 * \* Date: 2023/11/25 10:48
 * \* Description:
 * \ 死信队列消费者
 */
@Component
public class DeadLetterMessageReceiver {

    @Autowired
    private IFeituInformationArtificialExamineService iFeituInformationArtificialExamineService;


    /***
     *	\* @param informationMQ 消息体
     *	\* @param message 消息
     *	\* @param channel 通道
     *  \* @Date 2023/11/25 15:25
     *  \* @Author Predator
     *  \* @Description
     *  \*  死信队列消费者
     **/
    @RabbitListener(bindings = @QueueBinding(
            value = @Queue(name = RabbitTemplateConfig.DEAD_LETTER_QUEUEA_NAME, durable = "true"),
            exchange = @Exchange(name = RabbitTemplateConfig.DEAD_LETTER_EXCHANGE, type = ExchangeTypes.TOPIC,
                    ignoreDeclarationExceptions = "true"),
            key = {"deadletter.queuea.a.information"}))
    public void deadCheckInformation(@Payload InformationMQ informationMQ, //@Payload 获得消息中的body
                                     Message message, Channel channel) throws IOException {
        //判断是否存在有效人工审核的信息
        FeituInformationArtificialExamine informationArtificialExamine = iFeituInformationArtificialExamineService.getOne(
                new QueryWrapper<FeituInformationArtificialExamine>()
                .eq("user_id", informationMQ.getId())
                .eq("status", "0").eq("del_flag", "0"));

        boolean result;

        //组合审核失败消息
        FeituInformationArtificialExamine feituInformationArtificialExamine =
                new FeituInformationArtificialExamine(informationMQ);

        //进行保存修改信息
        if (ObjectUtils.isEmpty(informationArtificialExamine)) {
            result = iFeituInformationArtificialExamineService.insertFeituInformationArtificialExamine(feituInformationArtificialExamine) > 0;
        } else {
            feituInformationArtificialExamine.setId(informationArtificialExamine.getId());
            result = iFeituInformationArtificialExamineService.updateFeituInformationArtificialExamine(feituInformationArtificialExamine) > 0;
        }

        //返回mq消费成功信息
        if (result) {
            channel.basicAck(message.getMessageProperties().getDeliveryTag(), false);
        }
    }

    /***
     *	\* @param feituRealAuthImgDto 对象
     *	\* @param message description
     *	\* @param channel description
     *  \* @Date 2023/11/25 18:59
     *  \* @Author Predator
     *  \* @Description
     *  \*  身份证审核失败死信队列
     **/
    @RabbitListener(bindings = @QueueBinding(
            value = @Queue(name = RabbitTemplateConfig.DEAD_LETTER_QUEUEA_NAME, durable = "true"),
            exchange = @Exchange(name = RabbitTemplateConfig.DEAD_LETTER_EXCHANGE, type = ExchangeTypes.TOPIC,
                    ignoreDeclarationExceptions = "true"),
            key = {"deadletter.queuea.a.realAuth"}))
    public void deadImgRealAuth(@Payload FeituRealAuthImgDto feituRealAuthImgDto, //@Payload 获得消息中的body
                                Message message, Channel channel) throws IOException {

        //返回mq消费成功信息
        channel.basicAck(message.getMessageProperties().getDeliveryTag(), false);
    }

}
