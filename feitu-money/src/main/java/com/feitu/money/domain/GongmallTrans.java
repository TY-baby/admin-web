package com.feitu.money.domain;

import java.math.BigDecimal;
import com.feitu.common.annotation.Excel;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.validation.constraints.NotNull;

/**
 * 工猫提现对象 money_gongmall_trans
 *
 * @author feitu
 * @date 2023-12-28
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
public class GongmallTrans
{
    private static final long serialVersionUID = 1L;

    /** 自增主键 */
    private Long id;

    /** 提现用户 */
    @Excel(name = "提现用户")
    private Long userId;

    /** 提现单号 */
    @Excel(name = "提现单号")
    private String outBizNo;

    /** 提现状态 */
    @Excel(name = "提现状态")
    private String status;

    /** 提现金额 */
    @Excel(name = "提现金额")
    private BigDecimal amount;

    /** 扣除手续费后实际金额 */
    @Excel(name = "扣除手续费后实际金额")
    private BigDecimal transAmount;

    /** 手续费 */
    @Excel(name = "手续费")
    private BigDecimal six;

    /** 收款方的标识类型 */
    @Excel(name = "收款方的标识类型")
    private String name;

    /** 用户手机号 */
    @Excel(name = "用户手机号")
    private String mobile;

    /** 身份证号 */
    @Excel(name = "身份证号")
    private String identity;

    /** 提现账号(可以是银行账号或支付宝账号) */
    @Excel(name = "提现账号(可以是银行账号或支付宝账号)")
    private String bankAccount;

    /** 提现账户类型 银行通道:BANK 支付宝通道:ALIPAY */
    @Excel(name = "提现账户类型 银行通道:BANK 支付宝通道:ALIPAY")
    private String salaryType;

    /** 回调 */
    @Excel(name = "回调")
    private String notify;

    /** 发起时间 */
    @Excel(name = "发起时间")
    private String commitTime;

    /** 结束时间 */
    @Excel(name = "结束时间")
    private String endTime;



}
