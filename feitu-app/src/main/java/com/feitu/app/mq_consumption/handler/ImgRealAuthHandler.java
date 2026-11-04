package com.feitu.app.mq_consumption.handler;

import com.feitu.app.app.domain.FeituRealAuthentication;
import com.feitu.app.app.domain.dto.FeituRealAuthImgDto;
import com.feitu.app.app.service.FeituRealAuthenticationService;
import com.feitu.app.mq_consumption.RabbitMqConfig;
import com.feitu.app.utils.ali.ALImgAuthenticationUtils;
import com.feitu.common.core.domain.entity.SysUserInformation;
import com.feitu.system.service.SysUserInformationService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.amqp.core.ExchangeTypes;
import org.springframework.amqp.rabbit.annotation.Exchange;
import org.springframework.amqp.rabbit.annotation.Queue;
import org.springframework.amqp.rabbit.annotation.QueueBinding;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.ObjectUtils;

/**
 * \* @author: Predator
 * \* Date: 2023/11/18 15:05
 * \* Description:
 * \ 实名认证审核消费者
 */
@Component
@Slf4j
public class ImgRealAuthHandler {

    @Autowired
    private FeituRealAuthenticationService feituRealAuthenticationService;

    @Autowired
    private SysUserInformationService sysUserInformationService;


    @RabbitListener(bindings = @QueueBinding(
            value = @Queue(name = RabbitMqConfig.REAL_AUTH_QUEUE, durable = "true"),
            exchange = @Exchange(name = RabbitMqConfig.REAL_AUTH_EXCHANGE, type = ExchangeTypes.TOPIC,
                    ignoreDeclarationExceptions = "true"),
            key = {RabbitMqConfig.REAL_AUTH_ROUTING_KEY}))
    @Transactional
    public void checkRealAuth(FeituRealAuthImgDto feituRealAuthImgDto) {

        FeituRealAuthentication feituRealAuthentication = null;

        try {
            feituRealAuthentication = ALImgAuthenticationUtils.
                    getAppRecognizeIdCard(feituRealAuthImgDto.getFront(), feituRealAuthImgDto.getBack());
        }catch (Exception e){
            log.info("连接阿里认证失败！错误："+e.getMessage());
        }


        //判断是否已存在数据
        if(!ObjectUtils.isEmpty(feituRealAuthentication)
                && ObjectUtils.isEmpty(feituRealAuthenticationService.selectIdByIdNo(feituRealAuthentication.getIdNo()))){
            //认证成功后保存数据
            if (feituRealAuthenticationService.save(feituRealAuthentication)) {

                //更改用户个人信息的认证标志位
                Long authId = feituRealAuthenticationService.selectIdByIdNo(feituRealAuthentication.getIdNo());

                SysUserInformation sysUserInformation = new SysUserInformation();
                sysUserInformation.setId(feituRealAuthImgDto.getId());
                sysUserInformation.setRealAuthenticationId(authId);
                sysUserInformation.setRealAuthenticationStatus(1);

                if(!sysUserInformationService.updateById(sysUserInformation)){
                    log.info("个人信息实名认证失败！");
                }

            }else {
                log.info("个人信息实名认证失败！");
            }
        }else {
            log.info("认证失败！该用户已经绑定账号！");
        }

    }
}
