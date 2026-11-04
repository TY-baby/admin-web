package com.feitu.lottery.domain;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.feitu.common.annotation.Excel;
import lombok.Data;

import java.math.BigDecimal;
import java.util.Date;

@Data
public class GashaopnRecordDTO {

    /** 主键id */
    private Long id;

    /** 批次 */
    @Excel(name = "批次")
    private String batchNum;

    /** 用户id */
    @Excel(name = "用户id")
    private Long userId;

    /** 直播间id */
    @Excel(name = "直播间id")
    private Long roomId;

    /** 玩家选择的扭蛋 */
    @Excel(name = "玩家选择的扭蛋")
    private String gashapons;

    /** 中奖位置，未中奖为null */
    @Excel(name = "中奖位置")
    private Long luckGashapon;

    private String luckGashaponColor;

    /** 自定义倍数 */
    @Excel(name = "自定义倍数")
    private BigDecimal userDefined;

    /** 抽奖时间 */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @Excel(name = "抽奖时间", width = 30, dateFormat = "yyyy-MM-dd HH:mm:ss")
    private Date writeMoment;

    /** 花费金额 */
    @Excel(name = "花费金额")
    private BigDecimal payMoney;

    /** 奖励金额(如果没中奖则奖金为空) */
    @Excel(name = "奖励金额(如果没中奖则奖金为空)")
    private BigDecimal prizeCurrency;

    /** 此轮游戏是否中奖，0：没中奖，1：中奖 */
    @Excel(name = "此轮游戏是否中奖，0：没中奖，1：中奖")
    private Integer winner;

}
