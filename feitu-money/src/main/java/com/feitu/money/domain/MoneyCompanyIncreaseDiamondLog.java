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
 * 公司进账(钻石)记录对象 money_company_increase_diamond_log
 * 
 * @author feitu
 * @date 2023-10-24
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
public class MoneyCompanyIncreaseDiamondLog extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** ID */
    private Long id;

    /** 主播id */
    @Excel(name = "主播id")
    private Long anchorId;

    /** 新增钻石数 */
    @Excel(name = "新增钻石数")
    private BigDecimal increaseDiamond;

    /** 新增时间 */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @Excel(name = "新增时间", width = 30, dateFormat = "yyyy-MM-dd HH:mm:ss")
    private Date increaseTime;

    /** 增加时间 */
    private Date addTime;

    /** 删除时间 */
    private Date deleteTime;

    /** 操作人ID */
    @Excel(name = "操作人ID")
    private Long operId;

    /** 操作人 */
    @Excel(name = "操作人")
    private String operPerson;



}
