package com.feitu.gift.domain.dto;

import lombok.Data;

import java.math.BigDecimal;

@Data
public class OverLiveDTO {
    private Long userId;
    private String userName;
    private String userAvatar;
    private BigDecimal tuCoin;
}
