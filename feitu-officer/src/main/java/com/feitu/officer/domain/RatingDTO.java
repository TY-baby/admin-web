package com.feitu.officer.domain;

import lombok.Data;

import java.math.BigDecimal;

/**
 * \* @author: Predator
 * \* Date: 2024/1/11 19:49
 * \* Description:
 * \
 */
@Data
public class RatingDTO {


    // 客服id
    private Long officerId;

    // 0好评，1中评，2差评
    private Integer isFavorable ;

}
