package com.feitu.broadcast.config;

import org.quartz.*;
import org.quartz.impl.StdSchedulerFactory;

import java.util.HashMap;
import java.util.Map;

import static org.quartz.SimpleScheduleBuilder.simpleSchedule;

public class JobConfig {
    public static Map<String,Scheduler> JobMap =new HashMap<>();
    public void openJob(Class cla,String jobName,String triggerName,String groupName) throws SchedulerException {
        // 创建调度器工厂
        SchedulerFactory schedulerFactory = new StdSchedulerFactory();

        // 获取调度器对象
        Scheduler scheduler = schedulerFactory.getScheduler();

        // 定义JobDetail（作业详情）
        JobDetail jobDetail = JobBuilder.newJob(cla).withIdentity(jobName, groupName).build();
            int time =3600;
            time=10;
        // 定义Trigger（触发器）
        Trigger trigger = TriggerBuilder.newTrigger().withIdentity(triggerName, groupName)
                .startNow()
                .withSchedule(simpleSchedule().repeatForever())
                .startNow().withSchedule(simpleSchedule()
                        .withIntervalInSeconds(time))
                .build();
        // 将JobDetail和Trigger注册到调度器中
        scheduler.scheduleJob(jobDetail, trigger);

        // 开始调度器
        scheduler.start();
        JobMap.put(jobName,scheduler);
    }
}
