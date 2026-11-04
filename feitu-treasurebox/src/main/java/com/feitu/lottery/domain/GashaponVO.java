package com.feitu.lottery.domain;

import com.feitu.treasurebox.domain.Gashapon;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.List;

/**
 * 扭蛋机返回前端实体类
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
public class GashaponVO implements Serializable {

    // 用户id
    private Long userId;

    // 奖金
    private BigDecimal bonus;

    // 扭蛋
    private List<Gashapon> gashapons;

    // 中奖扭蛋
    private Long LuckGashapon;

    // 状态码
    private Integer code;

    // 玩家支付金额
    private BigDecimal payment;

    // 房间id
    private Long roomId;

    // 批号
    private String batchNum;

    // 中奖图片
    private String pic;

}
