package com.feitu.gift.domain;

import java.math.BigDecimal;
import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.feitu.common.annotation.Excel;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.validation.constraints.NotNull;

/**
 * 抽成比例对象 gift_anchor_proportion
 *
 * @author feitu
 * @date 2023-11-28
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
public class GiftAnchorProportion
{
    private static final long serialVersionUID = 1L;

    /** id */
    private Long id;

    /** 抽成类型名 */
    @Excel(name = "抽成类型名")
    private String proportionTypeName;

    /** 创建时间 */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @Excel(name = "创建时间", width = 30, dateFormat = "yyyy-MM-dd HH:mm:ss")
    private Date createdTime;

    /** 更新时间 */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @Excel(name = "更新时间", width = 30, dateFormat = "yyyy-MM-dd HH:mm:ss")
    private Date updatedTime;

    /** 抽成比例 */
    @Excel(name = "抽成比例")
    private BigDecimal proportionPercentage;



}
