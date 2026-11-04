package com.feitu.board.utils;

import com.feitu.common.core.domain.entity.SysUserInformation;
import com.feitu.common.vo.UserRankingVO;
import com.feitu.system.service.SysUserInformationService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.data.redis.core.ZSetOperations;
import org.springframework.stereotype.Component;

import javax.annotation.PreDestroy;
import java.math.BigDecimal;
import java.time.DayOfWeek;
import java.time.LocalDate;
import java.util.List;
import java.util.Set;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;
import java.util.stream.Collectors;

@Component
@Slf4j
public class RoomRankingUtil {
    public static String getDailyWealthRankingKey(Long roomId, LocalDate date) {
        return "dailyWealthRanking:" + roomId + ":" + date.toString();
    }

    public static String getWeeklyWealthRankingKey(Long roomId, LocalDate weekStartDate) {
        return "weeklyWealthRanking:" + roomId + ":" + weekStartDate.toString();
    }

    public static String getDailyCharmRankingKey(Long roomId, LocalDate date) {
        return "dailyCharmRanking:" + roomId + ":" + date.toString();
    }

    public static String getWeeklyCharmRankingKey(Long roomId, LocalDate weekStartDate) {
        return "weeklyCharmRanking:" + roomId + ":" + weekStartDate.toString();
    }

    @Autowired
    private RedisTemplate redisTemplate;
    @Autowired
    private SysUserInformationService sysUserInformationService;

    private LocalDate getCurrentDate() {
        return LocalDate.now();
    }

    private ExecutorService executorService = Executors.newFixedThreadPool(100);

    private final static String USER_RANK = "UserRank: ";

    /**
     * 用户消费
     *
     * @param userId
     * @param amount
     */
    public void addOrUpdateUserWealth(Long userId, Long roomId, BigDecimal amount) {
        executorService.submit(() -> {
            try {
                SysUserInformation informationAXNByID = sysUserInformationService.getInformationAXNByID(userId);
                String nickname = informationAXNByID.getNickName();
                String avatarUrl = informationAXNByID.getAvatar();
                String sex = informationAXNByID.getSex().toString();
                LocalDate currentDate = getCurrentDate();
                addToRanking(getDailyWealthRankingKey(roomId, currentDate), currentDate, String.valueOf(userId), amount.intValue(), nickname, avatarUrl, sex);
                addToRanking(getWeeklyWealthRankingKey(roomId, currentDate.with(DayOfWeek.MONDAY)), LocalDate.now().with(DayOfWeek.SUNDAY), String.valueOf(userId), amount.intValue(), nickname, avatarUrl, sex);

            } catch (Exception e) {
                log.error("添加用户消费排行榜发生异常：" + e.getMessage());
            }
        });

    }

    /**
     * 主播收礼
     *
     * @param anchorId
     * @param giftAmount
     */
    public void addOrUpdateAnchorCharm(Long anchorId, Long roomId, BigDecimal giftAmount) {
        executorService.submit(() -> {
            try {
                SysUserInformation informationAXNByID = sysUserInformationService.getInformationAXNByID(anchorId);
                String nickname = informationAXNByID.getNickName();
                String avatarUrl = informationAXNByID.getAvatar();
                String sex = informationAXNByID.getSex().toString();
                LocalDate currentDate = getCurrentDate();
                addToRanking(getDailyCharmRankingKey(roomId, currentDate), currentDate, String.valueOf(anchorId), giftAmount.intValue(), nickname, avatarUrl, sex);
                addToRanking(getWeeklyCharmRankingKey(roomId, currentDate.with(DayOfWeek.MONDAY)), LocalDate.now().with(DayOfWeek.SUNDAY), String.valueOf(anchorId), giftAmount.intValue(), nickname, avatarUrl, sex);

            } catch (Exception e) {
                log.error("添加主播收礼排行榜发生异常：" + e.getMessage());
            }
        });

    }

    /**
     * 更新个人信息
     *
     * @param userId
     */
//    public void updateOrUpdateUserWealth(Long userId) {
//        executorService.submit(() -> {
//            try {
//                SysUserInformation informationAXNByID = sysUserInformationService.getInformationAXNByID(userId);
//                String nickname = informationAXNByID.getNickName();
//                String avatarUrl = informationAXNByID.getAvatar();
//                String sex = informationAXNByID.getSex().toString();
//
//                LocalDate currentDate = getCurrentDate();
//                addToRanking(getDailyWealthRankingKey(currentDate), currentDate, String.valueOf(userId), 0, nickname, avatarUrl, sex);
//                addToRanking(getWeeklyWealthRankingKey(currentDate.with(DayOfWeek.MONDAY)), LocalDate.now().with(DayOfWeek.SUNDAY), String.valueOf(userId), 0, nickname, avatarUrl, sex);
//                addToRanking(getDailyCharmRankingKey(currentDate), currentDate, String.valueOf(userId), 0, nickname, avatarUrl, sex);
//                addToRanking(getWeeklyCharmRankingKey(currentDate.with(DayOfWeek.MONDAY)), LocalDate.now().with(DayOfWeek.SUNDAY), String.valueOf(userId), 0, nickname, avatarUrl, sex);
//
//            } catch (Exception e) {
//                log.error("排行榜更新个人信息发生异常：" + e.getMessage());
//            }
//        });
//    }

    /**
     * 添加数据
     *
     * @param rankingKeyPrefix
     * @param date
     * @param id
     * @param amount
     * @param nickname
     * @param avatarUrl
     * @param sex
     */
    private void addToRanking(String rankingKeyPrefix, LocalDate date, String id, Integer amount,
                              String nickname, String avatarUrl, String sex) {
        String rankingKey = rankingKeyPrefix + ":" + date.toString();
        ZSetOperations<String, Object> zSetOperations = redisTemplate.opsForZSet();
        zSetOperations.incrementScore(rankingKey, id, amount);
        redisTemplate.opsForHash().put(USER_RANK + id, "nickname", nickname);
        redisTemplate.opsForHash().put(USER_RANK + id, "avatarUrl", avatarUrl);
        redisTemplate.opsForHash().put(USER_RANK + id, "sex", sex);
//        redisTemplate.expire(USER_RANK + id, 8, TimeUnit.DAYS);
//        redisTemplate.expire(rankingKey, 30, TimeUnit.DAYS);
    }

    /**
     * 获取排行榜的前10名数据
     *
     * @param rankingKey
     * @param date
     * @return
     */
    public List<Object> getTop10(String rankingKey, LocalDate date, Long page, Long size) {
        ZSetOperations<String, Object> zSetOperations = redisTemplate.opsForZSet();
        page = (page - 1) * size;
        size = page + size - 1;
        // page = 1  size = 10 -> page =0 size = 10
        // page = 2  size = 10 -> page = 10 size = 20
        Set<ZSetOperations.TypedTuple<Object>> topUsers = zSetOperations.reverseRangeWithScores(rankingKey + ":" + date.toString(), page, size);
        return topUsers.stream()
                .map(user -> {
                    String userId = (String) user.getValue();
                    Integer score = user.getScore().intValue();
                    String nickname = (String) redisTemplate.opsForHash().get(USER_RANK + userId, "nickname");
                    String avatarUrl = (String) redisTemplate.opsForHash().get(USER_RANK + userId, "avatarUrl");
                    String sex = (String) redisTemplate.opsForHash().get(USER_RANK + userId, "sex");
                    return new UserRankingVO(userId, score, nickname, avatarUrl, sex);
                })
                .filter(userRankingVO -> userRankingVO.getScore() > 0)
                .collect(Collectors.toList());
    }

    @PreDestroy
    public void destroy() {
        executorService.shutdown(); // 关闭线程池
        try {
            if (!executorService.awaitTermination(60, TimeUnit.SECONDS)) {
                executorService.shutdownNow();
            }
        } catch (InterruptedException ex) {
            executorService.shutdownNow();
            Thread.currentThread().interrupt();
        }
    }
}
