package com.feitu.lottery.domain;

import com.feitu.gift.domain.GiftGift;
import lombok.Data;

@Data
public class PercentageVO {

    // 百分比
    private String percentage;

    // 礼物名字
    private String giftName;

    private GiftGift gift;

}
