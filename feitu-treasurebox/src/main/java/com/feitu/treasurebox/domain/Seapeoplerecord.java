package com.feitu.treasurebox.domain;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.feitu.common.annotation.Excel;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;

/**
 * 人鱼游戏抽奖记录对象 feitu_seapeoplerecord
 *
 * @author feitu
 * @date 2023-11-15
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Seapeoplerecord implements Serializable
{

    /** 主键id */
    private Long id;

    /** 登陆人id */
    @Excel(name = "登陆人id")
    private Long userId;

    /** 主播id */
    @Excel(name = "主播id")
    private Long anchorId;

    /** 房间id */
    @Excel(name = "房间id")
    private Long liveRoomId;

    /** 花费金额 */
    @Excel(name = "花费金额")
    private BigDecimal consumption;

    /** 玩家选择的位置 */
    @Excel(name = "玩家选择的位置")
    private String positionSelected;

    /** 该轮游戏中奖位置 */
    @Excel(name = "该轮游戏中奖位置")
    private Long location;

    /** 初始倍数 */
    @Excel(name = "初始倍数")
    private Long fixedMultiple;

    /** 抽奖时间 */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @Excel(name = "抽奖时间", width = 30, dateFormat = "yyyy-MM-dd HH:mm:ss")
    private Date writeMoment;

    /** 奖励金额 */
    @Excel(name = "奖励金额")
    private BigDecimal prizeCurrency;

    /** 此轮游戏是否中奖，0：没中奖，1：中奖 */
    @Excel(name = "此轮游戏是否中奖，0：没中奖，1：中奖")
    private Integer winner;

}
