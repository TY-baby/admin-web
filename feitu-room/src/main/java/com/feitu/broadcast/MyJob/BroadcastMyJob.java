package com.feitu.broadcast.MyJob;


import com.feitu.broadcast.config.JobConfig;
import com.feitu.broadcast.service.IBroadcastGuildService;
import org.quartz.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.Map;

@Component
public class BroadcastMyJob implements Job {
    @Autowired
    private IBroadcastGuildService broadcastGuildService;
    @Override
    public void execute(JobExecutionContext jobExecutionContext) throws JobExecutionException {
        System.out.println("触发定时任务");
        broadcastGuildService.guildJob();
        String jobName = jobExecutionContext.getJobDetail().getKey().getName();
        String groupName = jobExecutionContext.getJobDetail().getKey().getGroup();
        Map<String, Scheduler> jobMap = JobConfig.JobMap;
        Scheduler scheduler = jobMap.get(jobName);
        // 停止触发器
        TriggerKey triggerKey = TriggerKey.triggerKey(jobName, groupName);
        try {
            if (scheduler.getTrigger(triggerKey) != null) {
                scheduler.pauseTrigger(triggerKey); // 停止触发器，也可以调用unscheduleJob(triggerKey)直接移除触发器
            }
            // 删除任务
            JobKey jobKey = JobKey.jobKey(jobName, groupName);
            if (scheduler.getJobDetail(jobKey) != null) {
                scheduler.deleteJob(jobKey);
            }
            jobMap.remove(jobName);
        } catch (SchedulerException e) {
            throw new RuntimeException(e);
        }


    }
}

