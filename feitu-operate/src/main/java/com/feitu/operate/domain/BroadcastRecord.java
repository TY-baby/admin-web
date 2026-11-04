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
public class BroadcastRecord
{
    private static final long serialVersionUID = 1L;

    /** roomId */
    @Excel(name = "房间id")

    private Long roomId;
    @Excel(name = "标题")

    /** roomTitle */
    private String roomTitle;
    @Excel(name = "开始时间")

    /** startTime */
    private String startTime;
    @Excel(name = "结束时间")

    /** endTime */
    private String endTime;
    @Excel(name = "主播id")

    /** userId 主播id */
    private Long userId;
    @Excel(name = "昵称")

    /** nickName 主播昵称 */
    private String nickName;
    @Excel(name = "类型")

    /** anchorType 主播类型 */
    private String anchorType;
    @Excel(name = "观看人数")

    /** debutActivePop 观看人数 */
    private Integer debutActivePop;
    @Excel(name = "弹幕数")

    /** debutBarrage 弹幕数 */
    private Integer debutBarrage;
    @Excel(name = "累计收礼")

    /** debutIncome 累计收礼 */
    private BigDecimal debutIncome;
    @Excel(name = "公会")

    /** guildName 公会名 */
    private String guildName;
    @Excel(name = "公会id")

    private Long guildId;
}
