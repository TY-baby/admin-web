package com.feitu.operate.domain;

import com.feitu.common.annotation.Excel;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class RoomDailyData {
    //主键自增id
    private Long id;
    @Excel(name = "房间id")

    //房间id
    private Long roomId;
    @Excel(name = "公户id")

    //房间所属公会id
    private Long guildId;
    @Excel(name = "房间该日总时长")

    //房间该日总时长
    private Integer totalSeconds;
    @Excel(name = "房间该日总流水")

    //房间该日总流水
    private BigDecimal totalRevenue;
    @Excel(name = "房间该日有效流水")

    //房间该日有效流水
    private BigDecimal validRevenue;
    @Excel(name = "房间该日无效流水")

    //房间该日无效流水
    private BigDecimal invalidRevenue;
    @Excel(name = "统计日")

    //统计日yyyy-MM-dd
    private String date;

    //每日直播间累计人数统计
    @Excel(name = "直播间累计人数")
    private Long numberPeople;
}
