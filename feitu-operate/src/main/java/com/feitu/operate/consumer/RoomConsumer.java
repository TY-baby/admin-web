package com.feitu.operate.consumer;


import com.feitu.board.config.DailyRoomDataConfig;
import com.feitu.board.config.RoomTemporarilyConfig;
import com.feitu.board.config.WeeklyRoomRewardsConfig;
import com.feitu.operate.service.DailyTimeService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
@Slf4j
public class RoomConsumer {
    @Autowired
    private DailyTimeService dailyTimeService;
    @RabbitListener(queues = DailyRoomDataConfig.QUEUE_NAME_DAILY)
    public void createDailyRoomData(String message) {
        log.info(message);
        if(dailyTimeService.createDailyRoomData()!=0){
            log.info("每日流水统计完成");
        }else {
            log.error("每日流水统计失败");
        }
    }
    @RabbitListener(queues = WeeklyRoomRewardsConfig.QUEUE_NAME_WEEKLY)
    public void createWeeklyRoomRewards(String message){
        log.info(message);
        if(dailyTimeService.createWeeklyRoomRewards()!=0){
            log.info("每周房间奖励统计完成");
        }else {
            log.error("每周房间奖励统计失败");
        }
    }

    @RabbitListener(queues = RoomTemporarilyConfig.QUEUE_NAME_TEMPORARILY)
    public void createTemporarilyWeeklyRoomRewards(String message){
        log.info(message);
        if(dailyTimeService.temporarily()==1){
            log.info(message+" success");
        }else {
            log.error(message+" failed");
        }
    }
}
