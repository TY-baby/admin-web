package com.feitu.lottery.domain;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class BoxgiftVO implements Serializable {

    private Long giftId;

    private String pic;

    private BigDecimal giftPrice;

    private String name;

    private String giftSvg;

    private Long debutLogId;

    private Long roomId;

    private Long userId;

    private List<Long> anchorIds;

    private BigDecimal boxPrice;

    private Long roomType;

    private Long state;

    private Long payMethod;
    private String boxName;

}
