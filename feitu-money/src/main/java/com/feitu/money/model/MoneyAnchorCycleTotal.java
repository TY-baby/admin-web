package com.feitu.money.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.util.Date;

/**
 * 结算周期内主播收益
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
public class MoneyAnchorCycleTotal {

    private Long anchorId; // 主播id
    private String anchorName; // 主播名
    private Long familyId; // 公会id
    private String familyName; // 公会名
    private String familyCompany; // 公会公司
    private BigDecimal total; // 周期总收益
    private String startTime; // 开始时间
    private String endTime; // 结束时间


}
