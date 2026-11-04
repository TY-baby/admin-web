package com.feitu.common.domain;

import com.feitu.common.core.domain.entity.SysUserInformation;
import lombok.Data;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.List;

@Data
public class MessageDTO implements Serializable {
    private GiftDTO giftDTO;
    private Long anchorId;
    private Long snowFlakeId; // 雪花算法 orderid
    private String giftName;
    private Long giftId;
    private Long userId; // 用户id
    private SysUserInformation user;
    private BigDecimal giftDiamond;// 礼物总价值
    private BigDecimal anchorObtain;
    private BigDecimal giftMultiply; // 用户消费的
    private Long payMethod; // 1->兔币 0->酷币
    private BigDecimal giftUserPrice;
    private List<GiftGiftForm> giftGiftForms;
}
