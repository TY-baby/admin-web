package com.feitu.treasurebox.domain;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

/**
 * 塔罗牌营收比实体类
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
public class MagicResultVO {

    // 玩家支付总酷币
    private BigDecimal consumption;

    // 玩家奖金
    private BigDecimal prizeCurrency;

}
