package com.feitu.treasurebox.domain;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.feitu.broadcast.domain.BroadcastRoom;
import com.feitu.common.annotation.Excel;
import com.feitu.common.core.domain.entity.SysUserInformation;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;

/**
 * 魔法学院玩法抽奖记录对象 feitu_magicrecord
 *
 * @author feitu
 * @date 2023-11-07
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Magicrecord implements Serializable
{

    /** 主键id */
    private Long id;

    /** 用户id(参与人) */
    @Excel(name = "用户id(参与人)")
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

    /** 当前中奖位置 */
    @Excel(name = "当前中奖位置")
    private Long nowPlace;

    /** 此次游戏选择的数量 */
    @Excel(name = "此次游戏选择的数量")
    private Long chooseNum;

    /** 此次游戏累计概率 */
    @Excel(name = "此次游戏累计概率")
    private Long probabilityNum;

    /** 收益倍数 */
    @Excel(name = "收益倍数")
    private Long earningsNum;

    /** 抽奖时间 */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @Excel(name = "抽奖时间", width = 30, dateFormat = "yyyy-MM-dd HH:mm:ss")
    private Date writeMoment;

    /** 酷币(奖励) */
    @Excel(name = "酷币(奖励)")
    private BigDecimal prizeCurrency;

    /** 气泡(奖励) */
    @Excel(name = "气泡(奖励)")
    private String bubble;

    /** 奖品类型，0：酷币，1：气泡 */
    @Excel(name = "奖品类型，0：酷币，1：气泡")
    private Integer type;

    /** 是否中奖，0：没中奖，1：中奖 */
    @Excel(name = "是否中奖，0：没中奖，1：中奖")
    private Integer winner;

    private Plcaedetalis plcaedetalis;

    private SysUserInformation sysUserInformation;

    private BroadcastRoom broadcastRoom;

}
