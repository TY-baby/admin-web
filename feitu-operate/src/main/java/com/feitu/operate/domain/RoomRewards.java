package com.feitu.operate.domain;

import com.feitu.common.annotation.Excel;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class RoomRewards {
    //房间id
    @Excel(name = "房间id")

    private Long roomId;
    @Excel(name = "房间所属公会id")

    //房间所属公会id
    private Long guildId;
    @Excel(name = "厅主")

    //厅主
    private Long userId;
    @Excel(name = "统计开始日")

    //统计开始日
    private String startTime;
    @Excel(name = "统计截止日")

    //统计截止日
    private String endTime;
    @Excel(name = "日时长达标奖励数据")

    //日时长达标奖励数据(json格式字符串 key日期 value该日时长奖励)
    private String dailyRewards;
//    @Excel(name = "周期日总有效流水奖励")
    //周期日总有效流水奖励 （弃用）


    @Excel(name = "固定流水奖励（2%）")
    //固定流水奖励（2%）
    private BigDecimal totalDailyRewards;
    @Excel(name = "周期总有效流水")

    //周期总有效流水
    private BigDecimal cycleValidRevenue;
    @Excel(name = "周期返点")

    //周期返点
    private BigDecimal cycleReturnPoint;
//    @Excel(name = "周期达标奖励")
    //周期达标奖励 （弃用）

    @Excel(name = "周期达标奖励（3%）")
    //考核厅活跃、质量奖励
    private BigDecimal cycleRewards;
    @Excel(name = "总计奖励")

    //总计奖励
    private BigDecimal totalRewards;
}
