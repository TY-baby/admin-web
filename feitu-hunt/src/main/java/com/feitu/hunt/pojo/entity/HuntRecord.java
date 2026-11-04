package com.feitu.hunt.pojo.entity;


import com.baomidou.mybatisplus.annotation.*;
import com.feitu.common.annotation.Excel;
import com.feitu.common.convert.BaseConvert;
import lombok.Data;

import java.math.BigDecimal;
import java.util.Date;

/**
 * 幸运夺宝记录表 夺宝-礼物-用户关联表
 *
 * @TableName feitu_hunt_record
 */
@TableName(value = "feitu_hunt_record")
@Data
public class HuntRecord extends BaseConvert {
    /**
     * 主键id
     */
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    @TableField(value = "order_id")
    private Long orderId;

    /**
     * 是否删除0否1是
     */
    @TableField(value = "deleted")
    @TableLogic
    private Integer deleted;

    /**
     * 创建时间
     */

    @TableField(value = "c_time")
    private Date cTime;

    /**
     * 更新时间
     */
    @TableField(value = "u_time")
    private Date uTime;

    /**
     * 幸运夺宝id
     */
    @Excel(name = "夺宝id")
    @TableField(value = "hunt_id")
    private Long huntId;

    /**
     * 礼物id
     */
    @Excel(name = "夺宝奖品id")
    @TableField(value = "hunt_gift_id")
    private Long huntGiftId;

    /**
     * 用户id
     */
    @Excel(name = "用户id")
    @TableField(value = "user_id")
    private Long userId;

    @Excel(name = "奖品价值")
    @TableField(value = "price")
    private BigDecimal price;
    @Excel(name = "抽奖费用")
    @TableField(value = "pay")
    private BigDecimal pay;
    @Excel(name = "抽奖时间")
    @TableField(exist = false)
    private String payTime;
    @TableField(exist = false)
    private static final long serialVersionUID = 1L;

}