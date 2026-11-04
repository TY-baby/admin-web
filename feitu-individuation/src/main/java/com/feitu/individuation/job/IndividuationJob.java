package com.feitu.individuation.job;

import com.feitu.individuation.service.IIndividuationUserVipLogService;
import com.feitu.individuation.service.IIndividuationUserVipService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

/**
 * vip定时任务
 *
 * @author LJ
 * @date 2023-12-04
 */
@Component
public class IndividuationJob {
    @Autowired
    private IIndividuationUserVipService individuationUserVipService;
    @Autowired
    private IIndividuationUserVipLogService individuationUserVipLogService;
    //每天凌晨1点检查一次
    @Scheduled(cron = "0 0 1 * * ?")
    public void receive() {
        individuationUserVipService.jobUserVip();
    }
}
