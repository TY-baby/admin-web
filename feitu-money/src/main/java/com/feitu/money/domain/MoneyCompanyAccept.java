package com.feitu.money.domain;

import java.math.BigDecimal;
import com.feitu.common.annotation.Excel;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.validation.constraints.NotNull;

/**
 * accept对象 money_company_accept
 *
 * @author admin
 * @date 2023-12-17
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
public class MoneyCompanyAccept
{
    private static final long serialVersionUID = 1L;

    /** id */
    private Long id;

    /** 名称 */
    @Excel(name = "名称")
    private String name;

    /** 余额 */
    @Excel(name = "余额")
    private BigDecimal amount;



}
