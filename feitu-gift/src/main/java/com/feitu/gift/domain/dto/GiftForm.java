package com.feitu.gift.domain.dto;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.feitu.common.annotation.Excel;
import lombok.Data;

import java.math.BigDecimal;
import java.util.Date;

@Data
public class GiftForm {
    private Long id;
    private Long anchorId;
    private String anchorNickName;
    private Long familyId;
    private Long roomId;
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @Excel(name = "增加时间", width = 30, dateFormat = "yyyy-MM-dd HH:mm:ss")
    private Date acceptTime;
    private Long userId;
    private Long giftId;
    private String giftName; //礼物名称
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @Excel(name = "增加时间", width = 30, dateFormat = "yyyy-MM-dd HH:mm:ss")
    private Date giveTime;
    private Long giftNum;
    private BigDecimal giftPrice;
    private Long giftKindId;

}
