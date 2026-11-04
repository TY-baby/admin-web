package com.feitu.common.domain;

import com.feitu.common.core.domain.entity.SysUserInformation;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.math.BigDecimal;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class GiftGiftForm implements Serializable {
    private Long id;
    private Long giftId;
    private String giftName;
    private Long giftKindId;
    private Long giftLevel;
    private BigDecimal giftDiamond;
    private String giftGrayPicture;// 灰图片
    private String giftLittlePicture; // 小图片
    private String giftPicture; // svga
    private Long giftNumber; // 礼物数量
    private SysUserInformation anchorUser;
    private Long anchorId;
    private Integer status;
}
