package com.feitu.app.utils.timer;

import com.feitu.system.mapper.SysUserInformationMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import java.text.SimpleDateFormat;
import java.util.Date;

/**
 * \* @author: Predator
 * \* Date: 2023/11/13 10:17
 * \* Description:
 * \ 定时插入  新用户初始化
 */
@Component
public class UserStatisticsTimerWater {

    @Autowired
    private SysUserInformationMapper sysUserInformationMapper;

    /***
     *  \* @Date 2023/11/13 10:55
     *  \* @Author Predator
     *  \* @Description
     *  \* 每月1号操作sys_index表完成 当月统计初始化
     **/
    //[秒] [分] [小时] [日] [月] [周] [年]
    @Scheduled(cron = "0 0 0 1 * ? ")//每月1号的0:0:00执行
    public void insertIncreaseUserStatistics() {
        String string = new SimpleDateFormat("yyyy-MM").format(new Date());
        sysUserInformationMapper.insertIncreaseUserStatistics(string + "member_count",
                string + "注册用户数");
    }
}
