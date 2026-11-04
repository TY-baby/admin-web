package com.feitu.titivate.domain;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.feitu.common.annotation.Excel;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;

/**
 * 装扮购买记录对象 attire_purchase
 *
 * @author feitu
 * @date 2023-10-12
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
public class AttirePurchase implements Serializable
{
    private static final long serialVersionUID = 1L;

    /** 购买记录id */
    private Long id;

    /** 用户 */
    @Excel(name = "用户")
    private Long userId;

    private String username;

    /** 装扮 */
    @Excel(name = "装扮")
    private Long shopId;

    private String shopName;

    @Excel(name = "消费钻石数")
    private BigDecimal purchasePrice;

    /** 购买时间 */
    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "购买时间", width = 30, dateFormat = "yyyy-MM-dd")
    private Date purchaseTime;
    /** 状态*/
    private int status;
    /** 接收人id */
    private Long recipientId;

    /** 接收人名称 */
    private String recipient;

    @JsonFormat(pattern = "yyyy-MM-dd")
    private Date createDate1;
    @JsonFormat(pattern = "yyyy-MM-dd")
    private Date createDate2;

    public AttirePurchase(Long userId, Long shopId, BigDecimal purchasePrice,int status,Long recipientId){
        this.userId=userId;
        this.shopId = shopId;
        this.purchasePrice = purchasePrice;
        this.status = status;
        this.recipientId = recipientId;
    }

}
