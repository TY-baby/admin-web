package com.feitu.lottery.domain;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

/**
 * 扭蛋机返回前端
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
public class SeapeopleReturnVO {

    // 返回图片
    private String pic;

    // 返回奖金
    private BigDecimal prizeCurrency;

    // 返回状态
    private Integer code;

    // 返回中奖位置
    private Long winPlace;

}
