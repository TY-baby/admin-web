package com.feitu.titivate.rabbitmq;

import com.feitu.common.constant.BaseConstans;
import com.feitu.common.core.domain.entity.SysUserInformation;
import com.feitu.common.domain.AttireMyattire;
import com.feitu.common.rabbitmq.TitivateRoomRabbitMQConfiguration;
import com.feitu.system.service.SysUserInformationService;
import com.feitu.titivate.mapper.AttireMyattireMapper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.Calendar;
import java.util.Date;
import java.util.Objects;

/**
 * 消息接收者,装扮过期
 *
 * @author pan_junbiao
 **/
@Component
public class TitivateCustomReceiver {
    private static Logger log = LoggerFactory.getLogger(TitivateCustomSender.class);
    @Autowired
    private AttireMyattireMapper attireMyattireMapper;
    @Autowired
    private TitivateCustomSender titivateCustomSender;
    @Autowired
    private SysUserInformationService sysUserInformationService;

    @RabbitListener(queues = TitivateRoomRabbitMQConfiguration.DELAY_QUEUE)
    public void receive(AttireMyattire msg) {
        Date date = new Date();
        // 查询库中日期
        Calendar rightNow = Calendar.getInstance();
        AttireMyattire attireMyattire = attireMyattireMapper.selectAttireMyattireFindById(msg.getUserId(), msg.getShopId());
        if(Objects.nonNull(attireMyattire)) {
            if (attireMyattire.getExpireTime().getTime() - date.getTime() > BaseConstans.THREE_DAY) { // 没过期且大于1分钟 查看时间是否超过30天，超过就按照30重新发送消息
                rightNow.setTime(attireMyattire.getExpireTime());
                if (rightNow.getTimeInMillis() - date.getTime() > BaseConstans.ATTIRE_THIRTY_THREE_DAY) { //大于3天按照3天发送消息 无限续费
                    rightNow.setTime(date);
                    rightNow.add(Calendar.DAY_OF_MONTH, 3);
                    long time1 = rightNow.getTimeInMillis() - date.getTime();
                    titivateCustomSender.sendMsg(attireMyattire, time1);
                } else {
                    // 小于3天，发送一个距离过期前1天的消息
                    rightNow.setTime(attireMyattire.getExpireTime());
//                    rightNow.add(Calendar.MINUTE, -10);
                    Long timeMill = rightNow.getTimeInMillis() - date.getTime();
                    titivateCustomSender.sendMsg(attireMyattire, timeMill);
                }
            } else {
                if (attireMyattire.getExpireTime().getTime() - date.getTime() > BaseConstans.ONE_DAY) { //大于1天，发送短信
                    // 发送短信,
                    log.info("-------------------发送短信 = " + attireMyattire.toString() + ",发送时间：" + date);
                    // 发送延迟消息，等待最后消费
                    rightNow.setTime(attireMyattire.getExpireTime());
                    Long timeMill = rightNow.getTimeInMillis() - date.getTime();
                    titivateCustomSender.sendMsg(attireMyattire, timeMill);
                } else {
                    attireMyattire.setStatus(BaseConstans.BaseAttire.ATTIRE_ATTIRE_IS_DELETE);
                    attireMyattire.setIsDelete(BaseConstans.BaseAttire.ATTIRE_ATTIRE_IS_DELETE);
                    attireMyattireMapper.updateAttireMyattire(attireMyattire);
                    SysUserInformation sysUserInformation = new SysUserInformation();
                    sysUserInformation.setId(msg.getUserId());
                    sysUserInformation.setDressUp("");
                    sysUserInformation.setAttire("");
                    sysUserInformationService.updateDressUp(sysUserInformation);
                }
            }


//        Date date = new Date();
//        if(!date.before(msg.getExpireTime())){
//            msg.setExpireTime(date);
//            msg.setIsDelete(AttireConstants.ATTIRE_STATE_IS_DELETE_LAPSE);
//            attireMyattireMapper.updateAttireMyattireUserId(msg);
//        }
        }
    }
}
