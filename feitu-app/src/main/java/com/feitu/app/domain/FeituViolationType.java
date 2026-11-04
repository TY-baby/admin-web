package com.feitu.app.domain;

import com.baomidou.mybatisplus.annotation.*;
import com.feitu.common.annotation.Excel;
import lombok.Data;

import java.io.Serializable;

/**
 * 违规类型对象 feitu_violation_type
 *
 * @author feitu
 * @date 2023-10-21
 */
@TableName(value ="feitu_violation_type")
@Data
public class FeituViolationType implements Serializable {
    /**
     * id
     */
    @Excel(name = "id")
    @TableId(value = "id", type = IdType.AUTO)
    private Integer id;

    /**
     * 违规类型名
     */
    @Excel(name = "违规类型名")
    @TableField(value = "violation_type")
    private String violationType;

    /**
     * 是否启用-0正常，1删除
     */
    @Excel(name = "是否启用")
    @TableField(value = "status")
    private String status;

    /**
     * 逻辑删除-0正常，1删除
     */
    @TableLogic(value = "0",delval = "1")
    @TableField(value = "del_flag")
    private String delFlag;

    @TableField(exist = false)
    private static final long serialVersionUID = 1L;
}
