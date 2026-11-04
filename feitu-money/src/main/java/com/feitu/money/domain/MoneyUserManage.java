package com.feitu.money.domain;

import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.*;

import java.math.BigDecimal;

/**
 * \* @Author: Predator
 * \* @Date: 2024/2/22 14:49
 * \* @Description:
 * \ 用户账户管理对象
 */
@Data
@AllArgsConstructor
@EqualsAndHashCode
@JsonInclude
public class MoneyUserManage {

    public MoneyUserManage(){

    }
    /**
     * 用户id
     */
    private Long userId;
    /**
     * 昵称
     */
    private String nickName;
    /**
     * 累计充值
     */
    private BigDecimal cumulativeDiamondNum;
    /**
     * 累计消费
     */
    private BigDecimal cumulativeMoney;
    /**
     * 累计
     */
    private String accumulate;
    /**
     * 送礼累计
     */
    @Builder.Default
    private BigDecimal accumulatedGift = BigDecimal.ZERO;
    /**
     * 宝箱累计
     */
    @Builder.Default
    private BigDecimal accumulatedBox= BigDecimal.ZERO;
    /**
     * 其他累计
     */
    @Builder.Default
    private BigDecimal accumulatedOther= BigDecimal.ZERO;

    /**
     * 兑换酷币
     */
    @Builder.Default
    private BigDecimal accumulatedExchange= BigDecimal.ZERO;

    /**
     * 剩余兔币
     */
    private BigDecimal diamondNum;
    /**
     * 活动累计
     */
    private BigDecimal accumulatedActivity;

    /**
     * 活动参与累计
     */
    private BigDecimal starCoinConsumeTotal;
    /**
     * 活动获取累计
     */
    private BigDecimal starCoinTotal;
    /**
     * 剩余酷币
     */
    private BigDecimal starCoin;
}
