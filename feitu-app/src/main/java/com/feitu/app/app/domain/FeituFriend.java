package com.feitu.app.app.domain;

import com.baomidou.mybatisplus.annotation.*;

import java.io.Serializable;

import lombok.Data;

/**
 * 用户关注表
 *
 * @TableName feitu_friend
 */
@TableName(value = "feitu_friend")
@Data
public class FeituFriend implements Serializable {
    /**
     * id
     */
    @TableId(value = "id", type = IdType.AUTO)
    private Integer id;

    /**
     * 用户id
     */
    @TableField(value = "user_id")
    private Long userId;

    /**
     * 关注id
     */
    @TableField(value = "friend_id")
    private Long friendId;

    /**
     * 逻辑删除
     */
    @TableField(value = "del_flag")
    @TableLogic(value = "0", delval = "1")
    private Integer delFlag;

    @TableField(exist = false)
    private static final long serialVersionUID = 1L;

}