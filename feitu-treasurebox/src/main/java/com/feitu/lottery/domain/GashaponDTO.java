package com.feitu.lottery.domain;

import com.feitu.treasurebox.domain.Gashapon;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.util.List;

/**
 * 扭蛋机前端传来参数
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
public class GashaponDTO implements Serializable {

    // 参与用户id
    private Long userId;

    // 扭蛋机
    private List<Gashapon> gashapon;

//    // 玩家支付金额
//    private BigDecimal payment;
//
//    // 实际用于计算奖金的金额
//    private BigDecimal newPay;

    // 房间id
//    private Long roomId;


}
