package com.feitu.lottery.domain;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

/**
 * 塔罗牌返回前端
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
public class MgaicVO {

    // 酷币奖金
    private BigDecimal PrizeCurrency;

//    private Long giftId;

    private String giftName; // 礼物名称

    // 图片
    private String pic;

    // 名字
    private String name;

    // 返回状态
    private Integer code;

    // 中奖位置
    private Long winPlace;

}
