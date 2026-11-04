package com.feitu.money.domain;

import java.math.BigDecimal;
import java.util.Date;
import com.baomidou.mybatisplus.annotation.TableName;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.feitu.common.annotation.Excel;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.validation.constraints.NotNull;

/**
 * 主播收益对象 money_anchor_bean
 *
 * @author feitu
 * @date 2023-12-01
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
@TableName("money_anchor_bean")
public class MoneyAnchorBean
{
    private static final long serialVersionUID = 1L;

    /** id */
    private Long id;

    /** 主播id */
    @Excel(name = "主播id")
    private Long anchorId;

    /** 主播昵称 */
    @Excel(name = "主播昵称")
    private String nickName;

    /** 主播收益（胡萝卜） */
    @Excel(name = "主播收益", readConverterExp = "胡=萝卜")
    @NotNull(message="主播收益不能为空")
    private BigDecimal anchorBean;

    /** 主播收益（不可自提） */
    @Excel(name = "主播收益", readConverterExp = "不=可自提")
    @NotNull(message="主播收益不能为空")
    private BigDecimal anchorBeanLock;

    /** 累计胡萝卜 */
    @Excel(name = "累计胡萝卜")
    private BigDecimal cumulativeBeanNum;

    /** 累计金额 */
    private BigDecimal cumulativeMoney;

    /** 创建时间 */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @Excel(name = "创建时间", width = 30, dateFormat = "yyyy-MM-dd HH:mm:ss")
    private Date addTime;

    /** 状态 */
    @Excel(name = "状态")
    private Integer status;

    /** 本日提现统计 */
    private BigDecimal dayAccumulate;

    /** 累计提现统计 */
    private BigDecimal accumulate;

    /** 累计提现实际到账统计 */
    private BigDecimal reality;

    private BigDecimal rabbitCoinGift; //兔币礼物
    private BigDecimal rabbitCoinBox; // 兔币宝箱
    private BigDecimal kuCoinGift; // 酷币礼物
    private BigDecimal kuCoinBox; // 酷币宝箱
    private BigDecimal knapsack; // 背包
    @JsonFormat(pattern = "yyyy-MM-dd")
    private Date createDate1;
    @JsonFormat(pattern = "yyyy-MM-dd")
    private Date createDate2;

}
