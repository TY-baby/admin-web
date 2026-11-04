package com.feitu.noble.domain;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.feitu.common.annotation.Excel;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.util.Date;

/**
 * 拥有的贵族对象 noble_my_purchase
 *
 * @author feitu
 * @date 2023-12-14
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
public class NobleMyPurchase implements Serializable
{
    private static final long serialVersionUID = 1L;

    /** id */
    private Long id;

    /** 用户 */
    @Excel(name = "用户")
    private Long nobleUserId;

    /** 贵族 */
    @Excel(name = "贵族")
    private Long nobleId;

    /** 购买时间 */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @Excel(name = "购买时间", width = 30, dateFormat = "yyyy-MM-dd HH:mm:ss")
    private Date buyingTime;

    /** 过期时间 */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @Excel(name = "过期时间", width = 30, dateFormat = "yyyy-MM-dd HH:mm:ss")
    private Date expirationTime;

    /** 使用的状态(未过期(0=使用，1=停用)) */
    @Excel(name = "使用的状态(未过期(0=使用，1=停用))")
    private Integer useStatus;

    /** 删除(0=使用，1=停用) */
    @Excel(name = "删除(0=使用，1=停用)")
    private Integer isDelete;



}
