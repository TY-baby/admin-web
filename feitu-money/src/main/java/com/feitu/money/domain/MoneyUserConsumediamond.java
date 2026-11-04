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
 * 用户在不同主播那里消费的钻石数，用于计算等级对象 money_user_consumeDiamond
 * 
 * @author feitu
 * @date 2023-10-24
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
public class MoneyUserConsumediamond extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** id */
    private Long id;

    /** 用户id */
    @Excel(name = "用户id")
    private Long userId;

    /** 主播id */
    @Excel(name = "主播id")
    private Long anchorId;

    /** 累计消费钻石数 */
    @Excel(name = "累计消费钻石数")
    private BigDecimal cumulativeConsumption;

    /** 用户在该主播那实际消费金额（人民币 */
    @Excel(name = "用户在该主播那实际消费金额", readConverterExp = "用户在该主播那实际消费金额（人民币")
    @NotNull(message="用户在该主播那实际消费金额不能为空")
    private BigDecimal realMoney;

    /** 增加时间 */
    private Date addTime;

    /** 删除时间 */
    private Date deleteTime;

    /** 操作人id */
    @Excel(name = "操作人id")
    private Long operId;

    /** 操作人 */
    @Excel(name = "操作人")
    private String operPerson;



}
