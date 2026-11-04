package com.feitu.operate.mapper;
import com.feitu.operate.domain.room.EffectiveCenter;
import com.feitu.operate.domain.room.EffectiveDays;
import com.feitu.operate.domain.room.NumCenter;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * \* @author: Predator
 * \* Date: 2023/11/29 14:41
 * \* Description:
 * \
 */
public interface DataCenterMapper {


    List<EffectiveDays> EffectiveDays(@Param("guildId") Long guildId,
                                      @Param("startTime") String startTime,
                                      @Param("endTime") String endTime);


    List<EffectiveCenter> ListEffectiveCenter(@Param("guildId") Long guildId,
                                              @Param("startTime") String startTime,
                                              @Param("endTime") String endTime);

    List<EffectiveCenter> EffectiveCenterByUserId(@Param("guildId") Long guildId,
                                 @Param("startTime") String startTime,
                                 @Param("endTime") String endTime,
                                 @Param("userId") Long userId);

    Long FanBaseByAnchorId(Long userId);

    List<NumCenter> newUserNumByDate(@Param("guildId") Long guildId,
                                     @Param("startTime") String startTime,
                                     @Param("endTime") String endTime);

    List<NumCenter> activeUserNumByDate(@Param("guildId") Long guildId,
                                        @Param("startTime") String startTime,
                                        @Param("endTime") String endTime);

    List<NumCenter> liveStreamingSessionsByDate(@Param("guildId") Long guildId,
                                                @Param("startTime") String startTime,
                                                @Param("endTime") String endTime);
}
