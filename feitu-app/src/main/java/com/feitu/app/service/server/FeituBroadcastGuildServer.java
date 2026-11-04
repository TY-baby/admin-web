package com.feitu.app.service.server;

import cn.hutool.core.text.CharSequenceUtil;
import cn.hutool.core.util.ObjectUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.feitu.app.mq_consumption.RabbitMqConfig;
import com.feitu.broadcast.domain.BroadcastGuild;
import com.feitu.broadcast.service.IBroadcastGuildService;
import com.feitu.common.exception.base.BaseException;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

/**
 * \* @author: Predator
 * \* Date: 2023/11/20 20:08
 * \* Description:
 * \  后台注册使用  注册公会
 */
@Service
public class FeituBroadcastGuildServer {

    @Autowired
    private IBroadcastGuildService broadcastGuildService;

    @Autowired
    private RabbitTemplate rabbitTemplate;


    /***
     *	\* @param broadcastGuild 信息
     *	\* @return java.lang.String
     *  \* @Date 2023/11/20 20:10
     *  \* @Author Predator
     *  \* @Description  注册公会
     *  \*
     **/
    public Long insertBroadcastGuild(BroadcastGuild broadcastGuild) {
        return broadcastGuildService.insertBroadcastGuild(broadcastGuild);
    }

    /***
     *	\* @return java.lang.String
     *  \* @Date 2023/11/20 20:10
     *  \* @Author Predator
     *  \* @Description 获取公会
     *  \*
     **/
    public BroadcastGuild getRegisterInfo() {
       return broadcastGuildService.getRegisterInfo();
    }

    /***
     *	\* @param broadcastGuild 修改信息
     *	\* @return int
     *  \* @Date 2023/11/20 20:10
     *  \* @Author Predator
     *  \* @Description  注册时分批次修改
     *  \*
     **/
    public int updateBroadcastGuild(BroadcastGuild broadcastGuild) {
        //判断是否进入审核步骤
        if("0".equals(broadcastGuild.getGuildType())){
            //处理时间序列化
            broadcastGuild.setCreateTime(null);
            broadcastGuild.setUpdateTime(null);
            //发送消息异步审核信息
            rabbitTemplate.convertAndSend(RabbitMqConfig.BROADCAST_GUILD_EXCHANGE,
                    "broadcast_guild.a",broadcastGuild);
        }

        if(CharSequenceUtil.isNotEmpty(broadcastGuild.getLegalName())){

            BroadcastGuild result = broadcastGuildService.getOne(new LambdaQueryWrapper<BroadcastGuild>().
                    eq(BroadcastGuild::getLegalCard,broadcastGuild.getLegalCard()));

            if(ObjectUtil.isNotEmpty(result)){
                throw new BaseException("该法人已存"+result.getGuildName()+"工会！");
            }
        }

        return broadcastGuildService.updateBroadcastGuild(broadcastGuild);
    }
}
