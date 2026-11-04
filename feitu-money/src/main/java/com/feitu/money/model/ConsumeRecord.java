package com.feitu.money.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
@Data
@NoArgsConstructor
@AllArgsConstructor
public class ConsumeRecord {
    private BigDecimal consumeDiamond;
    private String name;
    private String orderId;
    private String time;
    private String anchor;
}
