package com.feitu.lottery.domain;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.validation.constraints.NotNull;
import javax.validation.constraints.Size;
import java.io.Serializable;
import java.util.List;

/**
 * 宝箱玩法前端传来参数
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
public class TresureboxDTO implements Serializable {

    // 用户id
    @NotNull(message = "用户未登录")
    private Long userId;
    private String userName;

    // 宝箱id
    @NotNull(message = "请选择宝箱")
    private Long id;

    // 房间id
    private Long roomId; // service进行判断

    // 主播id
//    @NotNull(message = "主播id不能为空")
    @Size(min = 1,message = "请选择主播")
    private List<Anchors> anchors;
    private List<Long> anchorIds;

    // 开播id
    @NotNull(message = "开播id不能为空")
    private Long debutLogId;

    // 房间类型
    @NotNull(message = "房间类型不能为空")
    private Long roomType;

    // 送礼方式
    @NotNull(message = "送礼方式不正确")
    private Long state;

    // 支付方式
    @NotNull(message = "支付方式不能为空")
    private Long payMethod; // 支付方式 0 酷币 1 胡萝卜

    // 宝箱个数
    @NotNull(message = "宝箱个数不能为空")
    private Long boxNum;

}

