package com.feitu.money.tasks;

import com.feitu.money.mapper.TopUpMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

@Component
public class FindOrderTask {
    @Autowired
    private TopUpMapper topUpMapper;
    @Scheduled(cron = "0 45 * * * *")
    public void findUnderwayTopUp(){

    }
}
