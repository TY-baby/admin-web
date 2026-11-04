package com.feitu.hunt.pojo.vo;

import com.feitu.hunt.pojo.entity.HuntRecord;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;
import java.util.Date;

@Getter
@Setter
public class HuntRecordVO extends HuntRecord {
    private String getTime;
    private String name;
    private String huntName;
    private String huntPicture;
    private String giftPicture;
    private BigDecimal huntPrice;
    private BigDecimal giftPrice;
}
