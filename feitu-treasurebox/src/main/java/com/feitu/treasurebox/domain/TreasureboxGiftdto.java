package com.feitu.treasurebox.domain;

import com.feitu.gift.domain.GiftGift;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.math.BigDecimal;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class TreasureboxGiftdto implements Serializable {

    // TODO 宝箱礼物添加字段不匹配
    private Long id;

    private Long treasureboxId;

    private Long giftId;

    private BigDecimal probability;

    private Long proportion;

    private BigDecimal giftDiamond;

    private Treasurebox treasurebox;

    private GiftGift giftGift;

    private String giftName;

}
