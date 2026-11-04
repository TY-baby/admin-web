package com.feitu.hunt.pojo.vo;

import lombok.Getter;
import lombok.Setter;

import java.io.Serializable;
import java.math.BigDecimal;

@Getter
@Setter
public class HuntMoneyRecordVO implements Serializable {
    private BigDecimal consumption;

    // 玩家奖金
    private BigDecimal prizeCurrency;

    public static HuntMoneyRecordVO nullGenerate() {
        HuntMoneyRecordVO huntMoneyRecordVO = new HuntMoneyRecordVO();
        huntMoneyRecordVO.setConsumption(new BigDecimal("0"));
        huntMoneyRecordVO.setPrizeCurrency(new BigDecimal("0"));
        return huntMoneyRecordVO;
    }
}
