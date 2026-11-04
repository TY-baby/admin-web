package com.feitu.app.domain;

import com.baomidou.mybatisplus.annotation.*;

import java.io.Serializable;
import java.util.Date;

import lombok.Data;

/**
 * @TableName broadcast_guild_punish_exit
 */
@TableName(value = "broadcast_guild_punish_exit")
@Data
public class BroadcastGuildPunishExit implements Serializable {
    /**
     * id
     */
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    /**
     * 用户id
     */
    @TableField(value = "user_id")
    private Long userId;

    /**
     * 工会id
     */
    @TableField(value = "guild_id")
    private Long guildId;

    /**
     * 退出时间
     */
    @TableField(value = "create_time")
    private Date createTime;

    /**
     * 状态
     */
    @TableField(value = "status")
    private String status;

    /**
     * 逻辑删除 0正常 1删除
     */
    @TableField(value = "del_flag")
    @TableLogic(value = "0", delval = "1")
    private String delFlag;

    @TableField(exist = false)
    private static final long serialVersionUID = 1L;
}