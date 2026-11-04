package com.feitu.hunt.pojo.dto;

import com.feitu.hunt.pojo.entity.LuckyHuntGift;
import io.swagger.annotations.ApiModelProperty;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;

@Getter
@Setter
@Accessors(chain = true)
public class LuckyHuntGiftDTO extends LuckyHuntGift {
    @ApiModelProperty(value = "礼物名称")
    private String giftName;
}
