package com.feitu.gift.domain;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.feitu.common.annotation.Excel;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.util.Date;

/**
 * 订单日志对象 gift_order_log
 *
 * @author feitu
 * @date 2023-11-11
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
public class GiftOrderLog
{
    private static final long serialVersionUID = 1L;

    /** id */
    private Long id;
    @Excel(name = "主播ID")
    private Long anchorId;
    @Excel(name = "主播昵称")
    private String anchorNickName;
    @Excel(name = "公会ID")
    private Long familyId;
    @Excel(name = "房间ID")
    private Long roomId;
    @Excel(name = "送礼时间")
    @JsonFormat(pattern = "yyyy-MM-dd")
    private Date acceptTime;
    @Excel(name = "用户ID")
    private Long userId;
    @Excel(name = "用户昵称")
    private String userNickName;
    @Excel(name = "礼物ID")
    private Long giftId;
    @Excel(name = "礼物数量")
    private Integer giftNum;
    @Excel(name = "礼物价值")
    private BigDecimal giftPrice;
    @Excel(name = "开播ID")
    private Long debutLogId;
    private Integer giftReceiveType;
    private Integer giftMicrophoneType;
    @Excel(name = "订单ID")
    private Long orderId;
    private Long giftKindId;
    @JsonFormat(pattern = "yyyy-MM-dd")
    private Date createDate1;
    @JsonFormat(pattern = "yyyy-MM-dd")
    private Date createDate2;



}
