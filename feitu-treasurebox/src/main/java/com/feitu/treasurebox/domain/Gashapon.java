package com.feitu.treasurebox.domain;

import com.feitu.common.annotation.Excel;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.math.BigDecimal;

/**
 * 扭蛋机实体类对象 feitu_gashapon
 *
 * @author feitu
 * @date 2023-11-22
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Gashapon implements Serializable {

    /**
     * 主键id
     */
    private Long id;

    /**
     * 扭蛋机名
     */
    @Excel(name = "扭蛋机名")
    private String gashaponName;

    /**
     * 扭蛋机颜色
     */
    @Excel(name = "扭蛋机颜色")
    private String color;

    /**
     * 扭蛋机图片
     */
    @Excel(name = "扭蛋机图片")
    private String pic;

    /**
     * 自定义倍数
     */
    @Excel(name = "单个球的价格")
    private BigDecimal userDefined;

    /**
     * 初始倍数
     */
    @Excel(name = "初始倍数")
    private Long originalDefined;

    /**
     * 概率
     */
    @Excel(name = "概率")
    private BigDecimal probability;

    private BigDecimal maxBigDecimal;

}
