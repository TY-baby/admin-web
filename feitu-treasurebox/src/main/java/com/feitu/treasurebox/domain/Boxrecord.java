package com.feitu.treasurebox.domain;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.feitu.broadcast.domain.BroadcastRoom;
import com.feitu.common.annotation.Excel;
import com.feitu.common.core.domain.entity.SysUserApp;
import com.feitu.common.core.domain.entity.SysUserInformation;
import com.feitu.gift.domain.GiftGift;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.validation.constraints.NotNull;
import java.math.BigDecimal;
import java.util.Date;

/**
 * 抽奖记录对象 feitu_boxrecord
 *
 * @author feitu
 * @date 2023-11-03
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Boxrecord
{
    private static final long serialVersionUID = 1L;

    /** 主键id */
    private Long id;

    /** 用户id(抽奖人) */
    @Excel(name = "用户id(抽奖人)")
    private Long userId;

    /** 主播id（在哪个主播那里抽得奖） */
    @Excel(name = "主播id", readConverterExp = "在=哪个主播那里抽得奖")
    @NotNull(message="主播id不能为空")
    private Long anchorId;
//    private List<Long> anchorIds;

    /** 直播间id */
    @Excel(name = "直播间id")
    private Long liveRoomId;

    /** 直播间账号 */
    @Excel(name = "直播间账号")
    private String liveRoomAccount;

    /** 宝箱id */
    @Excel(name = "宝箱id")
    private Long treasureboxId;

    /** 宝箱价格(钻石) */
    @Excel(name = "宝箱价格(钻石)")
    private BigDecimal treasureboxPrice;

    /** 宝箱图片 */
    @Excel(name = "宝箱图片")
    private String boxPic;

    /** 宝箱中礼物的id */
    @Excel(name = "宝箱中礼物的id")
    private Long boxgiftId;

    /** 礼物名称 */
    @Excel(name = "礼物名称")
    private String giftName;

    /** 礼物图片 */
    @Excel(name = "礼物图片")
    private String giftPic;

    /** 礼物价格(钻石) */
    @Excel(name = "礼物价格(钻石)")
    private BigDecimal giftPrice;

    /** 抽奖时间 */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @Excel(name = "抽奖时间", width = 30, dateFormat = "yyyy-MM-dd HH:mm:ss")
    private Date drawTime;

    // 用户
    private SysUserApp userApp;
    // 个人信息表
    private SysUserInformation sysUserInformation;
    // 宝箱
    private Treasurebox treasurebox;
    // 礼物
    private GiftGift giftGift;
    // 直播间
    private BroadcastRoom broadcastRoom;

}
