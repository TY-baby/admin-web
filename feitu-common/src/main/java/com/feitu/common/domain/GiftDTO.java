package com.feitu.common.domain;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.validation.GroupSequence;
import javax.validation.constraints.Min;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Size;
import java.io.Serializable;
import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class GiftDTO implements Serializable {
    private Long familyId;
    @NotNull(message = "请选择房间")
    private Long roomId; // 房间id
    @Size(min = 1,message = "请选择主播",groups = {FirstGroup.class})
    private List<Long> anchorIds; // 主播id
    @NotNull(message = "请选择礼物",groups = {SecondGroup.class})
    private Long giftId; //礼物id
    private String giftName; //礼物id
    @NotNull(message = "礼物类型id不能为空")
    private Long giftKindId; // 礼物类型id
    @NotNull(message = "开播id不能为空")
    private Long debutLogId; // 开播id
    @NotNull(message = "礼物数量不能为空",groups = {ThirdGroup.class})
    @Min(value = 1,message = "礼物数量必须大于1")
    private Long number; // 礼物数量
    @NotNull(message = "支付方式不能为空")
    private Long payMethod; // 支付方式 0 酷币 1 胡萝卜
    private Long userId;
    @NotNull(message = "房间类型不能为空")
    private Long roomType; //厅播还是个播 0 个播 1 厅播
    @NotNull(message = "送礼方式不正确")
    private Long state; // 麦上还是麦下 0 麦下 1 麦上

    interface FirstGroup{}
    interface SecondGroup{}
    interface ThirdGroup{}
    @GroupSequence({FirstGroup.class,SecondGroup.class})
    public interface MyValidationGroupSequence {}

}


