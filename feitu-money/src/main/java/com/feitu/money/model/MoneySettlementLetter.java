package com.feitu.money.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class MoneySettlementLetter {

    private long id; // 自增id
    private long familyId; // 家族id
    private String familyName; // 家族名
    private String familyCompany; // 家族公司
    private String periodStartDate; // 结算周期开始日期
    private String periodEndDate; // 结算周期结束日期
    private String totalAmount; // 该公会所有主播该周期累计结算收益(扣除6%)
    private String settlementLetterNotes; // 结算函备注
    private String description; // 说明
    private String partA; // 甲方开票信息
    private String partB; // 乙方确认信息
    private long status; // 结算函状态0进行中1通过2拒绝
    private String operId; // 操作人id
    private String operName; // 操作人
    private String creationDate; // 财务操作时间
    private String notes; // 后台审批备注
    private long isMonth;
}
