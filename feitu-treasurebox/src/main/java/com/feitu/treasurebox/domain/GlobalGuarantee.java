package com.feitu.treasurebox.domain;

import java.math.BigDecimal;
import com.feitu.common.annotation.Excel;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.validation.constraints.NotNull;

/**
 * 扭蛋机全局保底对象 feitu_global_guarantee
 *
 * @author feitu
 * @date 2024-01-23
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
public class GlobalGuarantee
{
    private static final long serialVersionUID = 1L;

    /** 主键id */
    private Long id;

    /** 保底金额 */
    @Excel(name = "保底金额")
    private BigDecimal guaranteeMoney;

    /** 单论支付金额 */
    @Excel(name = "单论支付金额")
    private BigDecimal payMoney;

}
