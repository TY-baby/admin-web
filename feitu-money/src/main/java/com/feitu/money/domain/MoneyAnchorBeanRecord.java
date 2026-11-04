package com.feitu.money.domain;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;

import java.math.BigDecimal;
import java.util.Date;

@Data
public class MoneyAnchorBeanRecord {
    private Long liveRoomId;
    private BigDecimal amount;
    @JsonFormat(pattern = "yyyy-MM-dd")
    private Date time;
    private Long orderId;
    private Long type;
    private Integer mode;
}
