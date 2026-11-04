package com.feitu.treasurebox.domain;

import lombok.Data;

import java.math.BigDecimal;
@Data
public class TreasureboxResultVO {

    // 玩家支付总酷币
    private BigDecimal consumption;

    // 玩家奖金
    private BigDecimal prizeCurrency;

}
