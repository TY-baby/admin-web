package com.feitu.lottery.domain;

import com.feitu.treasurebox.domain.Seapeoplerecord;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.math.BigDecimal;

/**
 * 扭蛋机rabbitmq消息对象
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
public class SeaPeopleDTO implements Serializable {

    // 用户id
    private Long userid;

    // 奖金或者花费金额
    private BigDecimal amount;

    // 酷币类型
    private Long type;

    // 持久化记录id
    private Long orderId;

    // 当前时间
    private String time;

    // 扭蛋机玩法抽奖记录实体类
    private Seapeoplerecord seapeoplerecord;

}
