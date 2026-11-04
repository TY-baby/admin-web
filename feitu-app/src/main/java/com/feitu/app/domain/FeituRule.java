package com.feitu.app.domain;

import com.baomidou.mybatisplus.annotation.*;
import com.feitu.common.annotation.Excel;
import lombok.Data;

import java.io.Serializable;
import java.util.Date;

/**
 * 活动规则管理对象 feitu_rule
 *
 * @author feitu
 * @date 2023-10-20
 */
@TableName("feitu_rule")
@Data
public class FeituRule implements Serializable {
    private static final long serialVersionUID = 1L;

    /**
     * id
     */
    @Excel(name = "id")
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    /**
     * 规则名字
     */
    @Excel(name = "规则名字")
    @TableField("name")
    private String name;

    /**
     * 规则内容
     */
    @TableField("content")
    private String content;

    @TableField("create_time")
    private Date createTime;

    /**
     * 状态
     */
    @Excel(name = "状态")
    @TableField("status")
    private String status;

    /**
     * 逻辑删除 0正常 1删除
     */
    @TableField("del_flag")
    @TableLogic(value = "0", delval = "1")
    private String delFlag;

}
