package com.feitu.operate.task;

import com.feitu.common.utils.AntiDupeUtil;
import com.feitu.operate.service.DailyTimeService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

@Component
@Slf4j
public class RoomDailyScheduler {

//    @Autowired
//    private AntiDupeUtil antiDupeUtil;
//    @Autowired
//    private DailyTimeService dailyTimeService;
//    @Scheduled(cron = "0 10 3 * * ?")
//    public void createDailyRoomData() {
//        if(antiDupeUtil.antiDupe("createDailyRoomData","",300)){
//            if(dailyTimeService.createDailyRoomData()!=0){
//                log.info("每日流水统计完成");
//            }else {
//                log.error("每日流水统计失败");
//            }
//        }else {
//            log.error("每日流水统计去重异常");
//        }
//    }
//    @Scheduled(cron = "0 45 3 * * MON")
//    public void createWeeklyRoomRewards(){
//        if(antiDupeUtil.antiDupe("createWeeklyRoomRewards","",300)){
//            if(dailyTimeService.createWeeklyRoomRewards()!=0){
//                log.info("每周房间奖励统计完成");
//            }else {
//                log.error("每周房间奖励统计失败");
//            }
//        }else {
//            log.error("每日流水统计去重异常");
//        }
//    }
//    @Scheduled(cron = "0 6 14 * * ?")
//    public void createDailyRoomDataTest() {
//        if(antiDupeUtil.antiDupe("createDailyRoomData","",300)){
//            if(dailyTimeService.createDailyRoomData()!=0){
//                log.info("每日流水统计完成");
//            }else {
//                log.error("每日流水统计失败");
//            }
//        }
//    }
}
