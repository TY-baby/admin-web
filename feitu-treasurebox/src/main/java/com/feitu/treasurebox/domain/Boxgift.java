package com.feitu.treasurebox.domain;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.feitu.common.annotation.Excel;
import com.feitu.gift.domain.GiftGift;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;

/**
 * 宝箱礼物对象 feitu_boxgift
 *
 * @author feitu
 * @date 2023-10-31
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Boxgift implements Serializable
{

    /** 主键id */
    private Long id;

    /** 宝箱编号 */
    @Excel(name = "宝箱编号")
    private Long boxId;


    /** 礼物名称 */
    @Excel(name = "礼物名称")
    private String giftName;

    /** 礼物图片 */
    @Excel(name = "礼物图片")
    private String giftPic;

    /** 礼物图片 */
    @Excel(name = "礼物图片")
    private String giftPicture;

    /** 礼物价格(钻石) */
    @Excel(name = "礼物价格(钻石)")
    private BigDecimal giftPrice;

    /** 中将概率 */
    @Excel(name = "中将概率")
    private BigDecimal probability;

    /** 添加时间 */
    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "添加时间", width = 30, dateFormat = "yyyy-MM-dd")
    private Date addTime;

    /** 数量占比 */
    @Excel(name = "数量占比")
    private Long proportion;

    private Integer giftNumber;

    private Long giftLevel;

    // 宝箱实体类
    private Treasurebox treasurebox;

    private TreasureboxGiftdto treasureboxGiftdto;

    private GiftGift giftGift;
}
