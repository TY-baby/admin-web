package com.feitu.operate.domain.room.dto;

import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.Data;

/**
 * \* @author: Predator
 * \* Date: 2023/11/30 15:23
 * \* Description:
 * \ 工会查询 总的数据中心
 */
@Data
@JsonInclude() //序列化后为 无有效值的属性 也参与序列化
public class EffectiveCenterByDateDto {
    /**
     * 时间id
     */
    private String dateId;
    /**
     * 新主播
     */
    private Long newUserNum;
    /**
     * 活跃主播数
     */
    private Long activeUserNum;
    /**
     * 直播场次
     */
    private Long liveStreamingSessions;
    /**
     * 总时间
     */
    private Long totalTime;
    /**
     * 总收听人数
     */
    private Long numberOfPeople;
}
