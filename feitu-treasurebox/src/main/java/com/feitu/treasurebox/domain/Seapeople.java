package com.feitu.treasurebox.domain;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.feitu.common.annotation.Excel;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.util.Date;

/**
 * 人鱼玩法对象 feitu_seapeople
 *
 * @author feitu
 * @date 2023-11-15
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Seapeople
{
    private static final long serialVersionUID = 1L;

    /** 主键id */
    private Long id;

    /** 种类 */
    @Excel(name = "种类")
    private String kind;

    /** 图片 */
    @Excel(name = "图片")
    private String pic;

    /** 概率 */
    @Excel(name = "概率")
    private BigDecimal probability;

    /** 初始倍数 */
    @Excel(name = "初始倍数")
    private Long fixedMultiple;

    /** 时间 */
    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "时间", width = 30, dateFormat = "yyyy-MM-dd")
    private Date insertTime;


}
