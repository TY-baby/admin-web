package com.feitu.broadcast.job;

import com.feitu.broadcast.service.IBroadcastGuildService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

@Component
public class BroadcastJob {
    @Autowired
    private IBroadcastGuildService broadcastGuildService;
    //每天凌晨1点检查一次
//    @Scheduled(fixedRate = 3600000)
    public void receive() {
        broadcastGuildService.guildJob();
    }
}