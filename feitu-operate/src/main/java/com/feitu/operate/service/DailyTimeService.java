package com.feitu.operate.service;

import com.feitu.operate.domain.RoomDailyData;
import org.apache.ibatis.annotations.Param;

import java.util.List;

public interface DailyTimeService {
    int createDailyRoomData();
    int createWeeklyRoomRewards();
    List<RoomDailyData> findRoomDataInApp(@Param("guildId")Long guildId, @Param("startTime")String startTime, @Param("endTime")String endTime);
    List<RoomDailyData> findToday(@Param("guildId")Long guildId, @Param("startTime")String startTime, @Param("endTime")String endTime);


    List<RoomDailyData> findRoomDataInAppByUser(@Param("guildId")Long userId, @Param("startTime")String startTime, @Param("endTime")String endTime);
    List<RoomDailyData> findTodayByUser(@Param("guildId")Long userId, @Param("startTime")String startTime, @Param("endTime")String endTime);

    int temporarily();

    /**
     * @param guildId 工会数据
     * @return java.util.List<com.feitu.operate.domain.RoomDailyData>
     * @Date 2024/2/29 14:40
     * @Author Predator
     * @Description 根据工会id查询工会厅数据
     **/
    List<RoomDailyData> findRoomDataInAppByGuildId(Long guildId);
}
