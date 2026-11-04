package com.feitu.app.domain;

import com.baomidou.mybatisplus.annotation.*;
import com.feitu.common.annotation.Excel;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;

/**
 * 等级类型对象 feitu_grade_type
 * 
 * @author feitu
 * @date 2023-10-28
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
@TableName("feitu_grade_type")
public class FeituGradeType implements Serializable {

    private static final long serialVersionUID = 1L;

    /** id */
    @Excel(name = "id")
    @TableId(value = "id",type = IdType.AUTO)
    private Long id;

    /** 名称 */
    @Excel(name = "名称")
    @TableField("name")
    private String name;

    /** 介绍 */
    @Excel(name = "介绍")
    @TableField("introduce")
    private String introduce;

    /** 状态 */
    @Excel(name = "状态")
    @TableField("status")
    private String status;

    /** 逻辑删除 */
    @TableField("del_flag")
    @TableLogic(value = "0",delval = "1")
    private String delFlag;

}
