package com.feitu.gift.domain;

import com.baomidou.mybatisplus.annotation.TableField;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.feitu.common.annotation.Excel;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.validation.constraints.NotNull;
import java.math.BigDecimal;
import java.util.Date;
import java.util.List;

/**
 * 礼物对象 gift_gift
 *
 * @author feitu
 * @date 2023-11-11
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
public class GiftGift
{
    private static final long serialVersionUID = 1L;

    /** 礼物id */
    private Long id;

    /** 礼物名称 */
    @Excel(name = "礼物名称")
    private String giftName;

    /** 购买该礼物的所需的钻石币 */
    @Excel(name = "购买该礼物的所需的钻石币")
    private BigDecimal giftDiamond;

    /** 礼物等级，稀有度（这个没提及 但是可能会用上 */
    @Excel(name = "礼物等级，稀有度", readConverterExp = "礼物等级，稀有度（这个没提及 但是可能会用上")
    @NotNull(message="礼物等级，稀有度不能为空")
    private Long giftLevel;

    /** 礼物类别 */
    @Excel(name = "礼物类别")
    private Long giftKindId;
    @TableField(exist = false)
    private String giftKindName;

    /** 灰图片 */
    @Excel(name = "灰图片")
    private String giftGrayPicture;

    /** 小图片 */
    @Excel(name = "小图片")
    private String giftLittlePicture;

    /** 礼物图片 */
    @Excel(name = "礼物图片")
    @TableField(exist = false)
    private String giftPicture;
    @Excel(name = "礼物音频")
    @TableField(exist = false)
    private String giftAudio;
    /** 礼物的魅力值 */
    @Excel(name = "礼物的魅力值")
    @TableField(exist = false)
    private Long charmValue;

    /** 礼物经验值 */
    @Excel(name = "礼物经验值")
    @TableField(exist = false)
    private Long experienceValue;

    /** 礼物财富值 */
    @Excel(name = "礼物财富值")
    @TableField(exist = false)
    private Long wealthValue;

    /** 排序 */
    @Excel(name = "排序")
    @TableField(exist = false)
    private Long sort;

    /** 0正常1删除 */
    @TableField(exist = false)
    private Integer delFlag;

    /** 增加时间 */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @Excel(name = "增加时间", width = 30, dateFormat = "yyyy-MM-dd HH:mm:ss")
    @TableField(exist = false)
    private Date addTime;

    /** 删除时间 */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @Excel(name = "删除时间", width = 30, dateFormat = "yyyy-MM-dd HH:mm:ss")
    @TableField(exist = false)
    private Date deleteTime;
    @TableField(exist = false)
    private Date updateTime;

    /** 操作人id */
    @TableField(exist = false)
    @Excel(name = "操作人id")
    private Long operId;

    /** 操作人 */
    @Excel(name = "操作人")
    @TableField(exist = false)
    private String operPerson;
    @TableField(exist = false)
    private Long giftParentId; //父级礼物

    @TableField(exist = false)
    private Integer status;


}
