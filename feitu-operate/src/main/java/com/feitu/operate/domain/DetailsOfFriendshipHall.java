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
public class DetailsOfFriendshipHall
{
    private static final long serialVersionUID = 1L;

    /** 交友厅类型 */
    @Excel(name = "类型")

    private String labelName;
    @Excel(name = "直播间id")

    /**直播间id*/
    private Long liveRoomId;
    @Excel(name = "厅主")

    /**
     * 厅主id
     */
    private Long userId;
    @Excel(name = "开始时间")

    /**开始时间*/
    private String startTime;
    @Excel(name = "结束时间")

    /**结束时间*/
    private String endTime;
    @Excel(name = "上麦主播id")

    /**上麦主播id*/
    private Long anchorId;
    @Excel(name = "主播类型")

    /**主播类型*/
    private Integer anchorType;
    @Excel(name = "昵称")

    /**昵称*/
    private String nickName;
    @Excel(name = "总流水")

    /**总流水*/
    private BigDecimal total;
    @Excel(name = "公会id")

    /**工会id*/
    private Long familyId;
    @Excel(name = "公会名")

    /**工会名称*/
    private String guildName;
    @Excel(name = "房间名")

    private String roomTitle;
    @Excel(name = "类型")

    private Long labelId;
}
