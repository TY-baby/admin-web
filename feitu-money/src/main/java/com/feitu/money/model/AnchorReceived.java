package com.feitu.money.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class AnchorReceived {
    private Long anchorId;
    private BigDecimal total;
    private String nickName;
    private Integer dayNum;
    private BigDecimal rewards;
    private BigDecimal amount;
}
