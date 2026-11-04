package com.feitu.operate.domain;

import java.math.BigDecimal;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.feitu.common.annotation.Excel;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 按厅统计当天直播时长和流水对象 broadcast_duration
 *
 * @author feitu
 * @date 2023-12-14
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
public class BroadcastDuration {
    private static final long serialVersionUID = 1L;

    /**
     * 序号
     */
    @Excel(name = "序号")
    private Long id;
    @Excel(name = "房间名")
    private String roomTitle;
    /**
     * 房间id
     */
    @Excel(name = "房间id")
    private Long roomId;
    @Excel(name = "公会名")
    private String guildName;
    /**
     * 房间所属公会id
     */
    @Excel(name = "房间所属公会id")
    private Long guildId;

    /**
     * 当天直播时长(秒)
     */
    @Excel(name = "当天直播时长(秒)")
    private Integer totalSeconds;

    /**
     * 总流水
     */
    @Excel(name = "总流水")
    private BigDecimal totalRevenue;

    /**
     * 签约流水
     */
    @Excel(name = "签约流水")
    private BigDecimal validRevenue;

    /**
     * 非签约流水
     */
    @Excel(name = "非签约流水")
    private BigDecimal invalidRevenue;

    /** debutActivePop 观看人数 */
    @Excel(name = "观看人数")
    private Long numberPeople;

    /** debutBarrage 弹幕数 */
    @Excel(name = "弹幕数")
    private Long debutBarrage;

    /**
     * 统计日期
     */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @Excel(name = "统计日期 ", width = 30, dateFormat = "yyyy-MM-dd HH:mm:ss")
    private String date;

    private String startTime;
    private String endTime;


}
