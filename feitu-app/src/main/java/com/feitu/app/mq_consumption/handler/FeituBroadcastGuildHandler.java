package com.feitu.app.mq_consumption.handler;

import com.feitu.app.mq_consumption.RabbitMqConfig;
import com.feitu.app.utils.ali.ALImgAuthenticationUtils;
import com.feitu.broadcast.domain.BroadcastGuild;
import com.feitu.broadcast.service.IBroadcastGuildService;
import com.feitu.common.enums.UserStatus;
import com.feitu.common.exception.base.BaseException;
import lombok.extern.slf4j.Slf4j;
import org.springframework.amqp.core.ExchangeTypes;
import org.springframework.amqp.rabbit.annotation.Exchange;
import org.springframework.amqp.rabbit.annotation.Queue;
import org.springframework.amqp.rabbit.annotation.QueueBinding;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

/**
 * \* @author: Predator
 * \* Date: 2023/11/28 10:48
 * \* Description:
 * \ 工会认证注册 阿里 审核消费者
 */
@Component
@Slf4j
public class FeituBroadcastGuildHandler {

    @Autowired
    private IBroadcastGuildService broadcastGuildService;

    @RabbitListener(bindings = @QueueBinding(
            value = @Queue(name = RabbitMqConfig.BROADCAST_GUILD_QUEUE, durable = "true"),
            exchange = @Exchange(name = RabbitMqConfig.BROADCAST_GUILD_EXCHANGE, type = ExchangeTypes.TOPIC,
                    ignoreDeclarationExceptions = "true"),
            key = {RabbitMqConfig.BROADCAST_GUILD_ROUTING_KEY}))
    public void checkBroadcastGuild(BroadcastGuild broadcastGuild) {
        try {
            //TODO: 后台身份审核信息
            ALImgAuthenticationUtils.GuildReview(broadcastGuild);

            broadcastGuildService.selectGuildUniqueMatching(broadcastGuild);
        } catch (BaseException e) {//处理匹配异常
            //审核失败处理
            log.info("审核失败" + e.getMessage());
            broadcastGuild.setGuildType(UserStatus.LOGOFF.getCode());
            broadcastGuild.setGuildNotes(e.getMessage());
            broadcastGuildService.MqUpdateBroadcastGuild(broadcastGuild);
        } catch (Exception e) { //处理请求异常
            log.info("ai审核失败！");
        }
    }
}
