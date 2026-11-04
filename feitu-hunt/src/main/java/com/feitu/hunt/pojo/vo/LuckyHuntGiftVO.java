package com.feitu.hunt.pojo.vo;

import com.feitu.common.annotation.Excel;
import com.feitu.hunt.pojo.dto.LuckyHuntGiftDTO;
import io.swagger.annotations.ApiModelProperty;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.util.Date;

@Getter
@Setter
@Accessors(chain = true)
@Component
public class LuckyHuntGiftVO extends LuckyHuntGiftDTO {
    @ApiModelProperty(value = "礼物价格(钻石)")
    @Excel(name = "礼物价格(钻石)")
    private BigDecimal giftDiamond;
    @ApiModelProperty(value = "小图")
    @Excel(name = "小图")
    private String giftLittlePicture;
    @ApiModelProperty(value = "添加时间")
    @Excel(name = "添加时间", width = 30, dateFormat = "yyyy-MM-dd")
    private Date addTime;

    @ApiModelProperty(value = "礼物个数")
    private Integer count;

}
