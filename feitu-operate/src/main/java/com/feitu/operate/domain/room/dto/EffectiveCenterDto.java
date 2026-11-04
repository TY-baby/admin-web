package com.feitu.operate.domain.room.dto;

import lombok.Data;

/**
 * \* @author: Predator
 * \* Date: 2023/11/30 11:36
 * \* Description:
 * \ 用户直播数据
 */
@Data
public class EffectiveCenterDto {
    /**
     * 用户id
     */
    private Long userId;

    /**
     * 活跃天数 （存在直播斗记录）
     */
    private Long ActiveDays;

    /**
     * 有效天数 （在一天中 直播时间>30分钟）
     */
    private Long EffectiveDays;

    /**
     * 直播场次 （存在开播记录都计算）
     */
    private Long LiveStreamingSessions;

    /**
     * 有效场次 （单场直播总时长  > 30分钟）
     */
    private Long EffectiveLiveStreamingSessions;

    /**
     * 总时长 （直播总时长 单位s）
     */
    private Long TotalDurationOfLiveBroadcast;

    /**
     * 粉丝量
     */
    private Long FanBase;

    /**
     * 总收听人数(累计人数)
     */
    private Long debutActivePop;
}
