package com.feitu.money.domain;

import java.math.BigDecimal;
import com.baomidou.mybatisplus.annotation.TableLogic;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.feitu.common.annotation.Excel;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.validation.constraints.NotNull;

/**
 * moneyTrans对象 money_trans
 *
 * @author feitu
 * @date 2024-01-31
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
public class MoneyTrans
{
    private static final long serialVersionUID = 1L;

    /** $column.columnComment */
    private Long id;

    /** 用户名 */
    @Excel(name = "用户id")
    private Long userId;
    @TableLogic
    @Excel(name = "用户名")
    private Long nickname;
    /** 提现单号 */
    @Excel(name = "提现单号")
    private String outBizNo;

    /** 提现金额 */
    @Excel(name = "提现金额")
    private BigDecimal amount;

    /** 应到金额 */
    @Excel(name = "应到金额")
    private BigDecimal transAmount;

    /** 手续费 */
    @Excel(name = "手续费")
    private BigDecimal six;

    /** 姓名 */
    @Excel(name = "姓名")
    private String name;

    /** 联系电话 */
    @Excel(name = "联系电话")
    private String mobile;

    /** 身份证号 */
    @Excel(name = "身份证号")
    private String identity;

    /** 提现账户 */
    @Excel(name = "提现账户")
    private String account;

    /** 提现类型 */
    @Excel(name = "提现类型")
    private String type;

    /** 发起时间 */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @Excel(name = "发起时间", width = 30, dateFormat = "yyyy-MM-dd HH:mm:ss")
    private String commitTime;

    /** 操作时间 */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @Excel(name = "操作时间", width = 30, dateFormat = "yyyy-MM-dd HH:mm:ss")
    private String editTime;

    /** 状态 */
    @Excel(name = "状态")
    private String status;

    /** 原因 */
    @Excel(name = "原因")
    private String reason;

    /** 备注 */
    @Excel(name = "备注")
    private String description;

    /** 操作人id */
    @Excel(name = "操作人id")
    private Long operId;

    /** 操作人 */
    @Excel(name = "操作人")
    private String operName;



}
