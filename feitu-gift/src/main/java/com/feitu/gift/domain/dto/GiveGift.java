package com.feitu.gift.domain.dto;

import lombok.Data;

import javax.validation.constraints.Min;
import javax.validation.constraints.NotNull;

@Data
public class GiveGift {
    @NotNull(message = "请选择收礼人")
    private Long acceptUserId;
    @NotNull(message = "礼物id不能为空")
    private Long giftId; //礼物id
    @NotNull(message = "礼物类型id不能为空")
    private Long giftKindId; // 礼物类型id
    @NotNull(message = "礼物数量不能为空")
    @Min(value = 1,message = "礼物数量必须大于1")
    private Long number; // 礼物数量
    @NotNull(message = "支付方式不能为空")
    private Long payMethod; // 支付方式 0 酷币 1 胡萝卜

    private Long userId;
}
