package com.feitu.board.tasks;


import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.feitu.board.config.*;
import com.feitu.board.service.RankingService;
import com.feitu.board.utils.RankingUtil;
import com.feitu.common.utils.AntiDupeUtil;
import lombok.extern.slf4j.Slf4j;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.List;

@Component
@Slf4j
public class RankingScheduler {

    @Autowired
    private RabbitTemplate rabbitTemplate;
    @Autowired
    private RankingUtil rankingUtil;
    @Autowired
    private RedisTemplate redisTemplate;
    @Autowired
    private RankingService rankingService;

    @Autowired
    private AntiDupeUtil antiDupeUtil;

    @Scheduled(cron = "30 0 0 * * ?")
    public void clearDailyRankings() {
        if (antiDupeUtil.antiDupe("clearDailyRankings", "1", 300)) {
            LocalDate currentDate = LocalDate.now();
            String oldDailyWealthRankingKey = rankingUtil.getDailyWealthRankingKey(currentDate.minusDays(1));
            String oldDailyCharmRankingKey = rankingUtil.getDailyCharmRankingKey(currentDate.minusDays(1));

            List<Object> userList=rankingUtil.getTop10(oldDailyWealthRankingKey,currentDate.minusDays(1));
            ObjectMapper objectMapper = new ObjectMapper();
            String json=null;
            try {
                json = objectMapper.writeValueAsString(userList);
            } catch (JsonProcessingException e) {
                e.printStackTrace();
            }

            LocalDate previousDay = currentDate.minusDays(1);
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
            String formattedPreviousDay = previousDay.format(formatter);
            rankingService.daily(formattedPreviousDay,json,0L);  //持久化到mysql
            List<Object> anchorList=rankingUtil.getTop10(oldDailyCharmRankingKey,currentDate.minusDays(1));
            ObjectMapper objectMapper2 = new ObjectMapper();
            try {
                json = objectMapper2.writeValueAsString(anchorList);
            } catch (JsonProcessingException e) {
                e.printStackTrace();
            }
            rankingService.daily(formattedPreviousDay,json,1L);  //持久化到mysql
            redisTemplate.delete(oldDailyWealthRankingKey + ":" +currentDate.minusDays(2));
            redisTemplate.delete(oldDailyCharmRankingKey + ":" +currentDate.minusDays(2));
        }
    }

    //每周一点清空周榜
    @Scheduled(cron = "30 1 0 ? * MON")
    public void clearWeeklyRankings() {
        if (antiDupeUtil.antiDupe("clearWeeklyRankings", "", 300)) {
            LocalDate currentWeekStart = LocalDate.now().with(DayOfWeek.MONDAY);
            String oldWeeklyWealthRankingKey = rankingUtil.getWeeklyWealthRankingKey(currentWeekStart.minusWeeks(1));
            String oldWeeklyCharmRankingKey = rankingUtil.getWeeklyCharmRankingKey(currentWeekStart.minusWeeks(1));

            LocalDate currentDate = LocalDate.now();
            LocalDate previousMonday = currentDate.minusWeeks(1).with(DayOfWeek.MONDAY);
            LocalDate previousSunday = currentDate.minusWeeks(1).with(DayOfWeek.SUNDAY);
            List<Object> userList=rankingUtil.getTop10(oldWeeklyWealthRankingKey,currentDate.minusWeeks(1).with(DayOfWeek.SUNDAY));
            ObjectMapper objectMapper = new ObjectMapper();
            String json=null;
            try {
                json = objectMapper.writeValueAsString(userList);
            } catch (JsonProcessingException e) {
                e.printStackTrace();
            }
            rankingService.weekly(previousMonday.toString(),previousSunday.toString(),json,0L);  //持久化到mysql
            List<Object> anchorList=rankingUtil.getTop10(oldWeeklyCharmRankingKey,currentDate.minusWeeks(1).with(DayOfWeek.SUNDAY));
            ObjectMapper objectMapper2 = new ObjectMapper();
            try {
                json = objectMapper2.writeValueAsString(anchorList);
            } catch (JsonProcessingException e) {
                e.printStackTrace();
            }
            rankingService.weekly(previousMonday.toString(),previousSunday.toString(),json,1L); //持久化到mysql

            redisTemplate.delete(oldWeeklyWealthRankingKey + ":" +currentDate.minusWeeks(1).with(DayOfWeek.SUNDAY));
            redisTemplate.delete(oldWeeklyCharmRankingKey + ":" +currentDate.minusWeeks(1).with(DayOfWeek.SUNDAY));
        }
    }

    //每日统计房间
    @Scheduled(cron = "0 10 0 * * ?")
    public void createDailyRoomData() {
        log.info("统计每日房间数据");
        if (antiDupeUtil.antiDupe("createDailyRoomData", "", 300)) {
            rabbitTemplate.convertAndSend(DailyRoomDataConfig.EXCHANGE_NAME, DailyRoomDataConfig.ROUTING_KEY, "CreateDailyRoomData");

        }

    }
    //每周统计房间 十二点半
    @Scheduled(cron = "0 35 0 * * MON")
    public void createWeeklyRoomRewards(){
        log.info("统计每周返点与奖励");
        if (antiDupeUtil.antiDupe("createWeeklyRoomRewards", "", 300)) {
            rabbitTemplate.convertAndSend(WeeklyRoomRewardsConfig.EXCHANGE_NAME, WeeklyRoomRewardsConfig.ROUTING_KEY, "CreateWeeklyRoomRewards");

        }
    }
    ///每分钟统计房间记录
    @Scheduled(cron = "0 * * * * *")
    public void createTemporarilyRoomDate() {
        log.info("房间临时数据统计");
        if (antiDupeUtil.antiDupe("createTemporarilyRoomDate", "", 10)) {
            rabbitTemplate.convertAndSend(RoomTemporarilyConfig.EXCHANGE_NAME, RoomTemporarilyConfig.ROUTING_KEY, "createTemporarilyRoomDate");
        }
    }
}
