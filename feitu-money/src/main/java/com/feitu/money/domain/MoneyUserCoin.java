package com.feitu.money.domain;

import java.math.BigDecimal;
import com.feitu.common.annotation.Excel;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.validation.constraints.NotNull;

/**
 * 酷币对象 money_user_coin
 *
 * @author admin
 * @date 2023-12-17
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
public class MoneyUserCoin
{
    private static final long serialVersionUID = 1L;

    /** 主键 */
    private Long id;

    /** 用户id */
    @Excel(name = "用户id")
    private Long userId;
    /** 用户昵称 */
    @Excel(name = "昵称")
    private String nickName;
    /** 酷币 */
    @Excel(name = "酷币")
    private BigDecimal starCoin;

    /** 累计获得酷币 */
    @Excel(name = "累计获得酷币")
    private BigDecimal starCoinTotal;

    /** 累计使用酷币 */
    @Excel(name = "累计使用酷币")
    private BigDecimal starCoinConsumeTotal;

    /** 0正常1删除 */
    private Integer status;



}
