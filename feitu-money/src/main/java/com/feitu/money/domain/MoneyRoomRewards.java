package com.feitu.money.domain;

import java.math.BigDecimal;
import com.feitu.common.annotation.Excel;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.validation.constraints.NotNull;

/**
 * 房间奖励与返点对象 broadcast_room_rewards
 *
 * @author feitu
 * @date 2023-12-23
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
public class MoneyRoomRewards
{
    private static final long serialVersionUID = 1L;

    /** 记录编号 */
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
    @Excel(name = "统计开始日")
    private String startTime;

    /** 统计截止日 */
    @Excel(name = "统计截止日")
    private String endTime;

    /** 日时长达标奖励数据(json格式字符串 key日期 value该日时长奖励) */
    @Excel(name = "日时长达标奖励数据(json格式字符串 key日期 value该日时长奖励)")
    private String dailyRewards;

    /** 周期日总有效流水奖励 */
    @Excel(name = "周期日总有效流水奖励")
    private BigDecimal totalDailyRewards;

    /** 周期总有效流水 */
    @Excel(name = "周期总有效流水")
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

    /** 统计时间 */
    @Excel(name = "统计时间")
    private String time;

    /** 审批状态 0待审核 1通过 */
    @Excel(name = "审批状态 0待审核 1通过")
    private Integer approvalStatus;

    /** 审批人 */
    @Excel(name = "审批人")
    private String oper;

    /** 审批人id */
    @Excel(name = "审批人id")
    private Long operId;

    /** 审批时间 */
    @Excel(name = "审批时间")
    private String editTime;



}
