package com.feitu.hunt.pojo.entity;


import com.baomidou.mybatisplus.annotation.*;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import com.fasterxml.jackson.databind.ser.std.ToStringSerializer;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.util.Date;

/**
 * 幸运夺宝-用户关联表 记录幸运值
 *
 * @TableName feitu_hunt_user_luck
 */
@TableName(value = "feitu_hunt_user_luck")
@Data
@AllArgsConstructor
@NoArgsConstructor
public class HuntUserLuck implements Serializable {
    /**
     * 主键id
     */
    @TableId(value = "id",type = IdType.AUTO)
    private Long id;

    /**
     * 是否删除0否1是
     */
    @TableField(value = "deleted")
    @TableLogic
    private Integer deleted;

    /**
     * 创建时间
     */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @TableField(value = "c_time")
    private Date cTime;

    /**
     * 更新时间
     */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @TableField(value = "u_time")
    private Date uTime;

    /**
     * 夺宝活动id
     */
    @TableField(value = "hunt_id")
    private Long huntId;

    /**
     * 用户id
     */
    @TableField(value = "user_id")
    private Long userId;

    /**
     * 幸运值
     */
    @TableField(value = "luck")
    private Integer luck;

    @TableField(exist = false)
    private static final long serialVersionUID = 1L;

}