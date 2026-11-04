package com.feitu.operate.domain;

import java.math.BigDecimal;
import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.feitu.common.annotation.Excel;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * broadcast_room_rewards对象 broadcast_room_rewards
 *
 * @author feitu
 * @date 2023-12-14
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
public class BroadcastRoomRewards
{
    private static final long serialVersionUID = 1L;

    /** 序号 */
    @Excel(name = "序号")
    private Long id;

    /** 房间id */
    @Excel(name = "房间id")
    private Long roomId;

    /** 房间所属公会id */
    @Excel(name = "房间所属公会id")
    private Long guildId;

    /** 厅主id */
    @Excel(name = "厅主id")
    private Long userId;

    /** 统计开始日 */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @Excel(name = "统计开始日", width = 30, dateFormat = "yyyy-MM-dd HH:mm:ss")
    private Date startTime;

    /** 统计截止日 */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @Excel(name = "统计截止日", width = 30, dateFormat = "yyyy-MM-dd HH:mm:ss")
    private Date endTime;

    /** 日时长达标奖励数据 */
    @Excel(name = "日时长达标奖励数据")
    private String dailyRewards;

    /** 周期日总签约流水奖励 */
    @Excel(name = "周期日总签约流水奖励")
    private BigDecimal totalDailyRewards;

    /** 周期总签约流水 */
    @Excel(name = "周期总签约流水")
    private BigDecimal cycleValidRevenue;

    /** 周期返点 */
    @Excel(name = "周期返点")
    private BigDecimal cycleReturnPoint;

    /** 周期达标奖励 */
    @Excel(name = "周期达标奖励")
    private BigDecimal cycleRewards;

    /** 总计奖励 */
    @Excel(name = "总计奖励")
    private BigDecimal totalRewards;



}
