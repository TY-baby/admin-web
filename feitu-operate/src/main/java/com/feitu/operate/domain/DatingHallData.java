package com.feitu.operate.domain;

import com.feitu.common.annotation.Excel;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

/**
 * 实时数据对象 operate_operate
 *
 * @author feitu
 * @date 2023-12-05
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
public class DatingHallData
{
    private static final long serialVersionUID = 1L;

    /** id */
    @Excel(name = "房间id")

    private Long roomId;
    @Excel(name = "房间标题")
    private String roomTitle;
    @Excel(name = "类型")

    private String labelName;
    @Excel(name = "开始时间")

    private String startTime;
    @Excel(name = "结束时间")

    private String endTime;
    @Excel(name = "活跃人数")

    private Integer debutActivePop;
    @Excel(name = "时长")

    private Integer debutBarrage;
    @Excel(name = "流水")

    private BigDecimal debutIncome;
    @Excel(name = "公会")

    private String guildName;
    @Excel(name = "主播")

    private Long userId;
    @Excel(name = "昵称")

    private String nickName;
    @Excel(name = "主播类型")

    private Integer anchorType;
    @Excel(name = "类型")

    private Long labelId;
    @Excel(name = "公会id")

    private Long guildId;
}
