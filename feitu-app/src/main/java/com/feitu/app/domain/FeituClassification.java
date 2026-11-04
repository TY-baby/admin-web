package com.feitu.app.domain;

import com.baomidou.mybatisplus.annotation.*;
import com.feitu.common.core.domain.BaseEntity;
import lombok.Data;

import java.util.Date;

/**
 * 主页分类对象 feitu_classification
 * 
 * @author feitu
 * @date 2023-10-16
 */
@TableName( value = "feitu_classification")
@Data
public class FeituClassification extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** id号 */
    @TableId(value = "id",type = IdType.AUTO)
    private Long id;

    /** 轮播图 */
    @TableField("url")
    private String url;

    /** 分类名字 */
    @TableField("name")
    private String name;

    /** 删除时间 */
    @TableField("delete_time")
    private Date deleteTime;

    /** 停用状态：0正常，1删除 */
    @TableField("status")
    private char status;

    /** 逻辑删除 0正常，1删除*/
    @TableLogic(value = "0",delval = "1")
    @TableField("del_flag")
    private Integer delFlag;
}
