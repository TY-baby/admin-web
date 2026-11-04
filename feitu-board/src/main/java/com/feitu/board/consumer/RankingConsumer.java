package com.feitu.board.consumer;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.feitu.board.config.RankingDailyMqConfig;
import com.feitu.board.config.RankingWeeklyMqConfig;
import com.feitu.board.service.RankingService;
import com.feitu.board.utils.RankingUtil;
import lombok.extern.slf4j.Slf4j;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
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
public class RankingConsumer {
//    @Autowired
//    private RankingUtil rankingUtil;
//    @Autowired
//    private RedisTemplate redisTemplate;
//    @Autowired
//    private RankingService rankingService;
//
//    @RabbitListener(queues = RankingDailyMqConfig.QUEUE_NAME_DAILY)
//    public void clearDailyRankings(String message) {
//        log.info("Received:"+message);
//        LocalDate currentDate = LocalDate.now();
//        String oldDailyWealthRankingKey = rankingUtil.getDailyWealthRankingKey(currentDate.minusDays(1));
//        String oldDailyCharmRankingKey = rankingUtil.getDailyCharmRankingKey(currentDate.minusDays(1));
//
//        List<Object> userList=rankingUtil.getTop10(oldDailyWealthRankingKey,currentDate.minusDays(1));
//        ObjectMapper objectMapper = new ObjectMapper();
//        String json=null;
//        try {
//            json = objectMapper.writeValueAsString(userList);
//        } catch (JsonProcessingException e) {
//            e.printStackTrace();
//        }
//
//        LocalDate previousDay = currentDate.minusDays(1);
//        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
//        String formattedPreviousDay = previousDay.format(formatter);
//        rankingService.daily(formattedPreviousDay,json,0L);  //持久化到mysql
//        List<Object> anchorList=rankingUtil.getTop10(oldDailyCharmRankingKey,currentDate.minusDays(1));
//        ObjectMapper objectMapper2 = new ObjectMapper();
//        try {
//            json = objectMapper2.writeValueAsString(anchorList);
//        } catch (JsonProcessingException e) {
//            e.printStackTrace();
//        }
//        rankingService.daily(formattedPreviousDay,json,1L);  //持久化到mysql
//
//        redisTemplate.delete(oldDailyWealthRankingKey + ":" +currentDate.minusDays(1));
//        redisTemplate.delete(oldDailyCharmRankingKey + ":" +currentDate.minusDays(1));
//    }
//
//    @RabbitListener(queues = RankingWeeklyMqConfig.QUEUE_NAME_WEEKLY)
//    public void clearWeeklyRankings(String message) {
//        log.info("Received:"+message);
//        LocalDate currentWeekStart = LocalDate.now().with(DayOfWeek.MONDAY);
//        String oldWeeklyWealthRankingKey = rankingUtil.getWeeklyWealthRankingKey(currentWeekStart.minusWeeks(1));
//        String oldWeeklyCharmRankingKey = rankingUtil.getWeeklyCharmRankingKey(currentWeekStart.minusWeeks(1));
//
//        LocalDate currentDate = LocalDate.now();
//        LocalDate previousMonday = currentDate.minusWeeks(1).with(DayOfWeek.MONDAY);
//        LocalDate previousSunday = currentDate.minusWeeks(1).with(DayOfWeek.SUNDAY);
//        List<Object> userList=rankingUtil.getTop10(oldWeeklyWealthRankingKey,currentDate.minusWeeks(1).with(DayOfWeek.SUNDAY));
//        ObjectMapper objectMapper = new ObjectMapper();
//        String json=null;
//        try {
//            json = objectMapper.writeValueAsString(userList);
//        } catch (JsonProcessingException e) {
//            e.printStackTrace();
//        }
//        rankingService.weekly(previousMonday.toString(),previousSunday.toString(),json,0L);  //持久化到mysql
//        List<Object> anchorList=rankingUtil.getTop10(oldWeeklyCharmRankingKey,currentDate.minusWeeks(1).with(DayOfWeek.SUNDAY));
//        ObjectMapper objectMapper2 = new ObjectMapper();
//        try {
//            json = objectMapper2.writeValueAsString(anchorList);
//        } catch (JsonProcessingException e) {
//            e.printStackTrace();
//        }
//        rankingService.weekly(previousMonday.toString(),previousSunday.toString(),json,1L); //持久化到mysql
//
//        redisTemplate.delete(oldWeeklyWealthRankingKey + ":" +currentDate.minusWeeks(1).with(DayOfWeek.SUNDAY));
//        redisTemplate.delete(oldWeeklyCharmRankingKey + ":" +currentDate.minusWeeks(1).with(DayOfWeek.SUNDAY));
//    }
}
