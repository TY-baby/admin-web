package com.feitu.gift.domain.form;

import lombok.Data;

import java.math.BigDecimal;

@Data
public class TreasureBoxLevel {
    private Long id;
    private String giftName;
    private BigDecimal giftDiamond;
    private String giftGrayPicture;// 灰图片
    private String giftLittlePicture; // 小图片
    private String giftPicture; // svga
}
