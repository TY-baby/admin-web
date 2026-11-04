package com.feitu.lottery.domain;

import com.feitu.gift.domain.GiftGift;
import lombok.Data;

import java.math.BigDecimal;

@Data
public class BoxPercentageVO {

    private Long id;

    // 礼物id
    private Long giftId;

    // 礼物名字
    private String giftName;

    // 概率百分比
    private BigDecimal percentage;

    // 礼物
    private GiftGift gift;
}
