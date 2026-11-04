package com.feitu.app.domain;

import com.baomidou.mybatisplus.annotation.*;
import com.feitu.common.annotation.Excel;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;

/**
 * 用户等级对象 feitu_user_grade
 * 
 * @author feitu
 * @date 2023-10-28
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
@TableName("feitu_user_grade")
public class FeituUserGrade implements Serializable
{
    private static final long serialVersionUID = 1L;

    /** id */
    @Excel(name = "id")
    @TableId(value = "id",type = IdType.AUTO)
    private Long id;

    /** 等级类型 */
    @Excel(name = "等级类型")
    @TableField("type")
    private Integer type;

    /** 等级名称 */
    @Excel(name = "等级名称")
    @TableField("name")
    private String name;

    /** 等级数 */
    @Excel(name = "等级数")
    @TableField("num")
    private Long num;

    /** 开始经验 */
    @Excel(name = "开始经验")
    @TableField("start_experience_value")
    private Long startExperienceValue;

    /** 结束经验 */
    @Excel(name = "结束经验")
    @TableField("end_experience_value")
    private Long endExperienceValue;

    /** 等级图标 */
    @Excel(name = "等级图标")
    @TableField("images")
    private String images;

    /** 特权内容 */
    @Excel(name = "特权内容")
    @TableField("content")
    private String content;

    /** 特权的描述 */
    @Excel(name = "特权的描述")
    @TableField("description")
    private String description;

    /** 逻辑删除 */
    @TableField("del_flag")
    @TableLogic(value = "0", delval = "1")
    private String delFlag;



}
