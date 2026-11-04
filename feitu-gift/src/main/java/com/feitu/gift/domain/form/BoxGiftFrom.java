package com.feitu.gift.domain.form;

import lombok.Data;

import java.math.BigDecimal;
import java.util.List;

@Data
public class BoxGiftFrom {

    private Long roomId; // 房间id

    private List<Long> anchorIds; // 主播id

    private Long giftId; //礼物id

    private List<Long> giftIds;

    private Long debutLogId; // 开播id

    private Long payMethod; // 支付方式 0 酷币 1 胡萝卜

    private Long userId;

    private Long roomType; //厅播还是个播

    private Long state; // 麦上还是麦下

    private String pic;

    private BigDecimal giftPrice; //礼物价值

    private String name;

    private String giftSvg;

    private BigDecimal boxPrice; // 宝箱价值

    private Long giftKindId; // 礼物类型id

    private String boxName; // 宝箱名字
}
