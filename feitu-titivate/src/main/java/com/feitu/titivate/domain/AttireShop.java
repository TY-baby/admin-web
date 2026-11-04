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
 * 装扮列对象 attire_shop
 *
 * @author feitu
 * @date 2023-10-12
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class AttireShop implements Serializable
{
    private static final long serialVersionUID = 1L;

    /** id */
    private Long id;

    /** 装扮名称 */
    @Excel(name = "装扮名称")
    private String shopName;

    /** 装扮图片 */
    @Excel(name = "装扮图片")
    private String shopImg;

    private String shopImgSvga;

    /** 装扮价格 */
    @Excel(name = "装扮价格")
    private BigDecimal shopPrice;

    /** 装扮有效期 */
    @Excel(name = "装扮有效期")
    private String shopLifespan;

    /** 装扮类型 */
    @Excel(name = "装扮类型")
    private Long categoryId;

    // 装扮类型名
    private String attireType;


    private String categoryUnique;


    /** 状态 */
    @Excel(name = "状态")
    private Integer shopStatus;

    /** 创建时间 */
    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "创建时间", width = 30, dateFormat = "yyyy-MM-dd")
    private Date createdTime;

    /** 更新时间 */
    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "更新时间", width = 30, dateFormat = "yyyy-MM-dd")
    private Date updatedTime;

    /** 上架时间 */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @Excel(name = "创建时间", width = 30, dateFormat = "yyyy-MM-dd")
    private Date onSaleTime;

    /** 下架时间 */
    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "更新时间", width = 30, dateFormat = "yyyy-MM-dd")
    private Date offSaleTime;




}
