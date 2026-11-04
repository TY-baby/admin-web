package com.feitu.money.domain;

import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.feitu.common.annotation.Excel;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.validation.constraints.NotNull;

/**
 * 结算函对象 money_settlement_letter
 *
 * @author feitu
 * @date 2023-11-10
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
public class MoneySettlementLetter
{
    private static final long serialVersionUID = 1L;

    /** id */
    @Excel(name = "id")
    private Long id;

    /** 家族id */
    @Excel(name = "家族id")
    private Long familyId;

    /** 家族名 */
    @Excel(name = "家族名")
    private String familyName;

    /** 家族公司 */
    @Excel(name = "家族公司")
    private String familyCompany;

    /** 起始日期 */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @Excel(name = "起始日期", width = 30, dateFormat = "yyyy-MM-dd HH:mm:ss")
    private Date periodStartDate;

    /** 截至日期 */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @Excel(name = "截至日期", width = 30, dateFormat = "yyyy-MM-dd HH:mm:ss")
    private Date periodEndDate;

    /** 累计收益 */
    @Excel(name = "累计收益")
    private String totalAmount;

    /** 结算函 */
    @Excel(name = "结算函")
    private String settlementLetterPath;

    /** 状态 */
    @Excel(name = "状态")
    private Long status;

    /** 操作人id */
    private Long operId;

    /** 操作人 */
    @Excel(name = "操作人")
    private String operName;

    /** 操作时间 */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @Excel(name = "操作时间", width = 30, dateFormat = "yyyy-MM-dd HH:mm:ss")
    private Date creationDate;

    /** 打款状态 */
    @Excel(name = "打款状态")
    private Long notes;

    /** 筛选月 */
    @Excel(name = "筛选月")
    private String date;

}
