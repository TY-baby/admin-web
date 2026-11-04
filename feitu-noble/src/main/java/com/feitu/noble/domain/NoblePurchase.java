package com.feitu.noble.domain;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.feitu.common.annotation.Excel;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;

/**
 * 贵族消费记录对象 noble_purchase
 *
 * @author feitu
 * @date 2023-11-03
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
public class NoblePurchase implements Serializable
{
    private static final long serialVersionUID = 1L;

    /** 贵族购买id */
    private Long purchaseId;

    /** 用户id */
    @Excel(name = "用户id")
    private Long userId;
    private String userName;

    /** 贵族id */
    @Excel(name = "贵族id")
    private Long nobleId;
    private String nobleName;

    /** 购买时间 */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @Excel(name = "购买时间", width = 30, dateFormat = "yyyy-MM-dd HH:mm:ss")
    private Date purchaseTime;

    /** 购买价格 */
    @Excel(name = "购买价格")
    private BigDecimal purchasePrice;

    public NoblePurchase(Long id,Long userId,Long nobleId,Date purchaseTime,BigDecimal purchasePrice){
        this.purchaseId = id;
        this.userId = userId;
        this.nobleId = nobleId;
        this.purchaseTime = purchaseTime;
        this.purchasePrice = purchasePrice;
    }



}
