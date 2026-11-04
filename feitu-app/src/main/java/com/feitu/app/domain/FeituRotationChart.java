package com.feitu.app.domain;

import com.baomidou.mybatisplus.annotation.*;
import com.feitu.common.annotation.Excel;
import com.feitu.common.core.domain.BaseEntity;
import lombok.Data;

/**
 * 主页轮播图对象 feitu_rotation_chart
 *
 * @author feitu
 * @date 2023-10-18
 */
@TableName("feitu_rotation_chart")
@Data
public class FeituRotationChart extends BaseEntity {

    @TableField(exist = false)
    private static final long serialVersionUID = 1L;

    /**
     * id
     */
    @Excel(name = "id")
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    /**
     * 图片访问地址
     */
    @Excel(name = "图片访问地址")
    @TableField("url")
    private String url;

    /**
     * 图片地址
     */
    @Excel(name = "图片地址")
    @TableField("imgurl")
    private String imgurl;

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
