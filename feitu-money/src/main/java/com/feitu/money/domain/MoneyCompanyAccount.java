package com.feitu.money.domain;

import java.math.BigDecimal;
import com.feitu.common.annotation.Excel;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.validation.constraints.NotNull;

/**
 * 公司账户对象 money_company_account
 * 
 * @author feitu
 * @date 2023-10-24
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
public class MoneyCompanyAccount
{
    private static final long serialVersionUID = 1L;

    /** $column.columnComment */
    private Long id;

    /** 公司账户名 */
    @Excel(name = "公司账户名")
    private String name;

    /** 余额 */
    @Excel(name = "余额")
    private BigDecimal balance;

    /** 类型 1支付宝 2微信 */
    @Excel(name = "类型 1支付宝 2微信")
    private Long type;

    /** 账号 */
    @Excel(name = "账号")
    private String account;

    /** 描述 */
    @Excel(name = "描述")
    private String description;



}
