package com.feitu.money.domain;

import java.math.BigDecimal;
import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.feitu.common.annotation.Excel;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.validation.constraints.NotNull;

/**
 * 主播收益记录对象 money_anchor_bean_record
 *
 * @author feitu
 * @date 2024-01-31
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
public class BeanRecord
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

    /** 收礼主播公会id */
    @Excel(name = "收礼主播公会id")
    private Long familyId;

    /** 直播间id */
    @Excel(name = "直播间id")
    private Long liveRoomId;

    /** 收益 */
    @Excel(name = "收益")
    private BigDecimal amount;

    /** 订单时间 */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @Excel(name = "订单时间", width = 30, dateFormat = "yyyy-MM-dd HH:mm:ss")
    private Date time;

    /** 外部业务订单号 */
    @Excel(name = "外部业务订单号")
    private Long orderId;

    /** 类型 0送礼 1提现 2奖励 3厅主抽成 4公会长抽成 */
    @Excel(name = "类型 0送礼 1提现 2奖励 3厅主抽成 4公会长抽成")
    private Long type;

    /** 添加时间 */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @Excel(name = "添加时间", width = 30, dateFormat = "yyyy-MM-dd HH:mm:ss")
    private Date addTime;

    /** 提现类型：0自提1结算 */
    @Excel(name = "提现类型：0自提1结算")
    private Integer mode;



}
