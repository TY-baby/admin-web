package com.feitu.money.domain;

import java.math.BigDecimal;
import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.feitu.common.annotation.Excel;
import com.feitu.common.core.domain.BaseEntity;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.validation.constraints.NotNull;

/**
 * 家族账号金豆对象 money_family_bean
 * 
 * @author feitu
 * @date 2023-10-24
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
public class MoneyFamilyBean extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** id */
    private Long id;

    /** 家族id */
    @Excel(name = "家族id")
    private Long familyId;

    /** 家族金豆数 */
    @Excel(name = "家族金豆数")
    private BigDecimal familyBean;

    /** 抽成比例 */
    @Excel(name = "抽成比例")
    private BigDecimal percentageCut;

    /** 累计金豆数 */
    @Excel(name = "累计金豆数")
    private BigDecimal cumulativeBeanNum;

    /** 累计金额（人民币） */
    @Excel(name = "累计金额", readConverterExp = "人=民币")
    @NotNull(message="累计金额不能为空")
    private BigDecimal cumulativeMoney;

    /** 增加时间 */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @Excel(name = "增加时间", width = 30, dateFormat = "yyyy-MM-dd HH:mm:ss")
    private Date addTime;

    /** 删除时间 */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @Excel(name = "删除时间", width = 30, dateFormat = "yyyy-MM-dd HH:mm:ss")
    private Date deleteTime;

    /** 操作人id */
    @Excel(name = "操作人id")
    private Long operId;

    /** 操作人 */
    @Excel(name = "操作人")
    private String operPerson;



}
