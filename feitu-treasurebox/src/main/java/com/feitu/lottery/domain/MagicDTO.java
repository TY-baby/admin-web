package com.feitu.lottery.domain;

import com.feitu.treasurebox.domain.Magicrecord;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.math.BigDecimal;

/**
 * 塔罗牌构建消息对象dto
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
public class MagicDTO implements Serializable {

    // 用户id
    private Long userid;

    // 奖金或者金额
    private BigDecimal amount;

    // 酷币类型（酷币接口用）
    private Long type;

    // 持久化记录id
    private Long orderId;

    // 当前时间
    private String time;

    // 塔罗牌抽奖记录实体类
    private Magicrecord magicrecord;

}
