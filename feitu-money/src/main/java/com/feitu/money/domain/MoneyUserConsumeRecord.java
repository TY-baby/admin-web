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
 * 用户消费记录对象 money_user_consume_record
 * 
 * @author feitu
 * @date 2023-10-24
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
public class MoneyUserConsumeRecord extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** $column.columnComment */
    private Long id;

    /** 用户id */
    @Excel(name = "用户id")
    private Long userId;

    /** 昵称 */
    @Excel(name = "昵称")
    private String nickName;

    /** 消费钻石数 */
    @Excel(name = "消费钻石数")
    private BigDecimal consumeDiamond;

    /** 消费类型 */
    @Excel(name = "消费类型")
    private String type;

    /** 订单号 */
    @Excel(name = "订单号")
    private String orderId;

    /** 详情 */
    @Excel(name = "详情")
    private String description;

    /** 时间 */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @Excel(name = "时间", width = 30, dateFormat = "yyyy-MM-dd HH:mm:ss")
    private Date time;

    /** 状态 */
    @Excel(name = "状态")
    private Integer status;

    /** 添加时间 */
    private Date addTime;



}
