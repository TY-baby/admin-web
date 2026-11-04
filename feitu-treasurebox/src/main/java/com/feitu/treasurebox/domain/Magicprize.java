package com.feitu.treasurebox.domain;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.feitu.common.annotation.Excel;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.util.Date;

/**
 * 魔法学院奖品对象 feitu_magicprize
 *
 * @author feitu
 * @date 2023-11-07
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Magicprize
{
    private static final long serialVersionUID = 1L;

    /** 主键id */
    private Long id;

    /** 酷币(奖品) */
    @Excel(name = "酷币(奖品)")
    private BigDecimal prizeCurrency;

    /** 气泡 */
    @Excel(name = "气泡")
    private String bubble;

    /** 图片 */
    @Excel(name = "图片")
    private String pic;

    /** 奖品添加时间 */
    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "奖品添加时间", width = 30, dateFormat = "yyyy-MM-dd")
    private Date insertTime;


}
