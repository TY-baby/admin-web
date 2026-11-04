package com.feitu.money.domain;

import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.feitu.common.annotation.Excel;
import com.feitu.common.core.domain.BaseEntity;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.validation.constraints.NotNull;

/**
 * 用户充值记录对象 money_recharge_record
 * 
 * @author feitu
 * @date 2023-10-24
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
public class MoneyRechargeRecord extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** id */
    private Long id;

    /** 用户id */
    @Excel(name = "用户id")
    private Long userId;

    /** 昵称 */
    @Excel(name = "昵称")
    private String nickName;

    /** 订单时间 */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @Excel(name = "订单时间", width = 30, dateFormat = "yyyy-MM-dd HH:mm:ss")
    private Date rechargeTime;

    /** 完成时间 */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @Excel(name = "完成时间", width = 30, dateFormat = "yyyy-MM-dd HH:mm:ss")
    private Date endTime;

    /** 充值金额 */
    @Excel(name = "充值金额")
    private Long topUpAmount;

    /** 充值钻石数量 */
    @Excel(name = "充值钻石数量")
    private Long rechargeDiamond;

    /** 订单号 */
    private String outTradeNo;

    /** 充值平台订单号 */
    @Excel(name = "充值平台订单号")
    private String tradeNo;

    /** 支付宝1 微信2 */
    @Excel(name = "支付宝1 微信2")
    private String type;

    /** 删除标识，0正常，1已删除 */
    private Long delFlag;

    /** 充值状态 0进行中 1成功 2失败 */
    @Excel(name = "充值状态 0进行中 1成功 2失败")
    private Long state;

    /** 回调信息 */
    @Excel(name = "回调信息")
    private String notify;

    /** 增加时间 */
    private Date addTime;

    /** 删除时间 */
    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "删除时间", width = 30, dateFormat = "yyyy-MM-dd")
    private Date deleteTime;

    /** 操作人ID */
    @Excel(name = "操作人ID")
    private Long operId;

    /** 操作人 */
    @Excel(name = "操作人")
    private String operPerson;



}
