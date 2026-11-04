package com.feitu.hunt.pojo.entity;

import com.baomidou.mybatisplus.annotation.*;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.feitu.common.annotation.Excel;
import com.feitu.common.convert.BaseConvert;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.util.Date;

/**
 * 幸运夺宝父表
 *
 * @TableName feitu_lucky_hunt
 */
@TableName(value = "feitu_lucky_hunt")
@Data
@AllArgsConstructor
@NoArgsConstructor
public class LuckyHunt extends BaseConvert {
    /**
     * 主键id
     */
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    /**
     * 是否删除0否1是
     */
    @TableField(value = "deleted")
    @TableLogic
    private Integer deleted;

    /**
     * 更新时间
     */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @TableField(value = "u_time")
    private Date uTime;

    /**
     * 创建时间
     */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @TableField(value = "c_time")
    private Date cTime;

    /**
     * 活动开始时间
     */
    @JsonFormat(pattern = "yyyy-MM-dd")
    @TableField(value = "start_date")
    @Excel(name = "活动开始时间", width = 30, dateFormat = "yyyy-MM-dd")
    private Date startDate;

    /**
     * 活动名称
     */
    @Excel(name = "活动名称")
    @TableField(value = "name")
    private String name;
    @Excel(name = "活动价格")
    @TableField(value = "price")
    private BigDecimal price;
    @Excel(name = "活动图片")
    @TableField(value = "picture")
    private String picture;

    //    /**
//     * 抽取一次价格
//     */
//    @TableField(value = "price")
//    private BigDecimal price;
    @TableField(exist = false)
    private static final long serialVersionUID = 1L;


}