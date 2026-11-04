package com.feitu.treasurebox.domain;

import com.feitu.common.annotation.Excel;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

/**
 * 扭蛋机保底对象 feitu_gashaponguarantee
 *
 * @author feitu
 * @date 2024-01-16
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Gashaponguarantee
{
    private static final long serialVersionUID = 1L;

    /** 主键id */
    private Long id;

    /** 用户id */
    @Excel(name = "用户id")
    private Long userId;

    /** 保底次数 */
    @Excel(name = "保底次数")
    private Long minimumGuarantee;

    /** 保底金额 */
    @Excel(name = "保底金额")
    private BigDecimal moneyGuarantee;

}
