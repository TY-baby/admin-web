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
 * 公司账户记录对象 money_company_income_log
 * 
 * @author feitu
 * @date 2023-10-24
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
public class MoneyCompanyIncomeLog extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** id */
    private Long id;

    /** 账户类型 */
    @Excel(name = "账户类型")
    private String accountType;

    /** 来源 */
    @Excel(name = "来源")
    private String resourceKind;

    /** 到账账户 */
    @Excel(name = "到账账户")
    private String account;

    /** 到账金额 */
    @Excel(name = "到账金额")
    private String amount;

    /** 订单号 */
    @Excel(name = "订单号")
    private String tradeNo;

    /** 流水号 */
    @Excel(name = "流水号")
    private String notifyId;

    /** 增加时间 */
    private Date addTime;

    /** 删除时间 */
    private Date deleteTime;

    /** 操作人id */
    @Excel(name = "操作人id")
    private Long operId;

    /** 操作人 */
    @Excel(name = "操作人")
    private String operPerson;

    /** 详细 */
    @Excel(name = "详细")
    private String notify;



}
