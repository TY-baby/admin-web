package com.feitu.lottery.domain;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

/**
 * 宝箱抽奖返回前端vo
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
public class LotteryVO {

    // 礼物图片
    private String pic;

    // 礼物价格
    private BigDecimal price;

}
