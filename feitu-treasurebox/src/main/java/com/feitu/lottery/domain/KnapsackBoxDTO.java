package com.feitu.lottery.domain;

import lombok.Data;

import javax.validation.constraints.NotNull;
import javax.validation.constraints.Size;
import java.util.List;

@Data
public class KnapsackBoxDTO {
    private Long userId;

    // 宝箱id
    @NotNull(message = "请选择宝箱")
    private Long id;
    // 支付方式
    @NotNull(message = "支付方式不能为空")
    private Long payMethod;

    // 宝箱个数
    @NotNull(message = "宝箱个数不能为空")
    private Long boxNum;

}
