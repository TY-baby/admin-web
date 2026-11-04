package com.feitu.operate.mapper;

import com.feitu.operate.domain.AnchorStatistics;
import com.feitu.operate.domain.RoomDailyData;
import com.feitu.operate.domain.RoomRewards;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@Mapper
public interface DailyTimeMapper {
    List<RoomDailyData> findTotalTime(@Param("startTime") String startTime, @Param("endTime") String endTime);

    List<RoomDailyData> findTotalFunds(@Param("startTime") String startTime, @Param("endTime") String endTime);

    int addRoomDailyDataList(List<RoomDailyData> list);

    List<RoomDailyData> findRoomData(@Param("startTime") String startTime, @Param("endTime") String endTime);

    Long findMaster(Long roomId);

    int insertRoomRewardsList(List<RoomRewards> list);

    List<RoomDailyData> findRoomDataInApp(@Param("guildId") Long guildId, @Param("startTime") String startTime, @Param("endTime") String endTime);

    List<RoomDailyData> findTotalTimeByGuildId(@Param("guildId") Long guildId, @Param("startTime") String startTime, @Param("endTime") String endTime);

    List<RoomDailyData> findTotalFundsByGuildId(@Param("guildId") Long guildId, @Param("startTime") String startTime, @Param("endTime") String endTime);

    List<RoomDailyData> findRoomDataInAppByUser(@Param("userId") Long userId, @Param("startTime") String startTime, @Param("endTime") String endTime);

    List<RoomDailyData> findTotalTimeByUser(@Param("userId") Long userId, @Param("startTime") String startTime, @Param("endTime") String endTime);

    List<RoomDailyData> findTotalFundsByUser(@Param("userId") Long userId, @Param("startTime") String startTime, @Param("endTime") String endTime);

    Integer findNum(@Param("roomId") Long roomId, @Param("time") String time);
    List<AnchorStatistics> findUser(@Param("roomId") Long roomId,@Param("startTime") String startTime, @Param("endTime") String endTime );
    Long findRoom(Long userId);

    List<RoomDailyData> findTemporarilyRoomData(@Param("startTime") String startTime, @Param("endTime") String endTime );
    int deleteTemporarily();
    int addTemporarilyRoomDate(@Param("list") List<RoomDailyData> list);

    /**
     * @param guildId 工会数据
     * @return java.util.List<com.feitu.operate.domain.RoomDailyData>
     * @Date 2024/2/29 14:40
     * @Author Predator
     * @Description 根据工会id查询工会厅数据
     **/
    List<RoomDailyData> findRoomDataInAppByGuildId(Long guildId);
}
