package com.feitu.law.job;

import com.feitu.law.service.ILawSpecialService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

/**
 * 靓号定时任务
 *
 * @author LJ
 * @date 2023-12-04
 */
@Component
public class LawSpecialJob {
    @Autowired
    private ILawSpecialService iLawSpecialService;
    //每天凌晨1点检查一次
    @Scheduled(cron = "0 0 1 * * ?")
    public void receive() {
        iLawSpecialService.jobSpecial();
    }
}
