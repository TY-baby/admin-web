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
 * 转账记录对象 money_transfer_records_alipay
 * 
 * @author feitu
 * @date 2023-10-24
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
public class MoneyTransferRecordsAlipay extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 自增主键 */
    private Long id;

    /** 发起提现用户 */
    @Excel(name = "发起提现用户")
    private Long userId;

    /** 发起提现用户昵称 */
    @Excel(name = "发起提现用户昵称")
    private String nickName;

    /** 外部业务号，通常是订单号 */
    @Excel(name = "外部业务号，通常是订单号")
    private String outBizNo;

    /** 支付宝支付资金流水号 */
    @Excel(name = "支付宝支付资金流水号")
    private String payFundOrderId;

    /** 支付宝转账单据号(无需展示给用户) */
    @Excel(name = "支付宝转账单据号(无需展示给用户)")
    private String orderId;

    /**   */
    @Excel(name = " ")
    private String status;

    /** 转账金额 */
    @Excel(name = "转账金额")
    private String transAmount;

    /** 收款方的标识类型 */
    @Excel(name = "收款方的标识类型")
    private String identityType;

    /** 收款方的支付宝ID */
    @Excel(name = "收款方的支付宝ID")
    private String account;

    /** 收款方姓名 */
    @Excel(name = "收款方姓名")
    private String name;

    /** 转账时间 */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @Excel(name = "转账时间", width = 30, dateFormat = "yyyy-MM-dd HH:mm:ss")
    private Date transDate;

    /** 返回体，以JSON格式存储 */
    @Excel(name = "返回体，以JSON格式存储")
    private String responseBody;

    /** 操作人 */
    @Excel(name = "操作人")
    private String oper;

    /** 操作人id */
    @Excel(name = "操作人id")
    private Long operId;

    /** 操作时间 */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @Excel(name = "操作时间", width = 30, dateFormat = "yyyy-MM-dd HH:mm:ss")
    private Date editTime;

    /** 发起时间 */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @Excel(name = "发起时间", width = 30, dateFormat = "yyyy-MM-dd HH:mm:ss")
    private Date commitTime;

    /** 添加时间db */
    private Date addTime;



}
