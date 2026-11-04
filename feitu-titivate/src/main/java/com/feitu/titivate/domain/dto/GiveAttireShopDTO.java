package com.feitu.titivate.domain.dto;


import com.feitu.titivate.domain.AttireShop;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 * 赠送礼物dto
 */
@Data
public class GiveAttireShopDTO{
    @ApiModelProperty("接收人id")
    private Long userId;//接收者的id
    private AttireShop attireShop;
}
