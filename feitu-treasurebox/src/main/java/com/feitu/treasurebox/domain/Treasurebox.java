package com.feitu.treasurebox.domain;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.feitu.common.annotation.Excel;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;

/**
 * 宝箱对象 feitu_treasurebox
 *
 * @author feitu
 * @date 2023-10-31
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Treasurebox implements Serializable
{

    /** 主键id */
    private Long id;

    /** 宝箱名字 */
    private String boxName;

    /** 宝箱等级：0:低级，1:中级，2:高级 */
    @Excel(name = "宝箱等级：0:低级，1:中级，2:高级")
    private Integer treasureboxLevel;

    /** 宝箱图片 */
    @Excel(name = "宝箱图片")
    private String boxPic;

    /** 宝箱价格(钻石) */
    @Excel(name = "宝箱价格(钻石)")
    private BigDecimal treasureboxPrice;

    /** 添加时间 */
    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "添加时间", width = 30, dateFormat = "yyyy-MM-dd")
    private Date buyTime;

    /** 状态：是否启用：1启用0禁用 */
    @Excel(name = "状态")
    private Integer stateType;

}
