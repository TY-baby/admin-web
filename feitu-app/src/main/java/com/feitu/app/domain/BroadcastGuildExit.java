package com.feitu.app.domain;

import com.baomidou.mybatisplus.annotation.*;
import com.feitu.common.annotation.Excel;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Date;


/**
 * 退出工会审核对象 broadcast_guild_exit
 *
 * @author feitu
 * @date 2024-01-20
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
@TableName("broadcast_guild_exit")
public class BroadcastGuildExit {

    private static final long serialVersionUID = 1L;

    /**
     * 编号
     */
    @Excel(name = "编号")
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    /**
     * 工会id
     */
    @Excel(name = "工会id")
    @TableField("guild_id")
    private Long guildId;

    /**
     * 用户id
     */
    @Excel(name = "用户id")
    @TableField("user_id")
    private Long userId;

    /**
     * 创建时间
     */
    @Excel(name = "创建时间")
    @TableField("create_time")
    private Date createTime;

    /**
     * 主播退出工会原因
     */
    @Excel(name = "原因")
    @TableField("user_reason")
    private String userReason;

    /**
     * 主播退出工会原因资料
     */
    @Excel(name = "备注")
    @TableField("remarks")
    private String remarks;

    /**
     * 状态
     */
    @Excel(name = "状态")
    @TableField("status")
    private String status;

    /**
     * 拒绝原因
     */
    @TableField("reason")
    private String reason;

    /**
     * app查询有效状态 0有效 1无效
     **/
    @TableField("app_status")
    private String appStatus;

    /**
     * 逻辑删除
     */
    @TableField("del_flag")
    @TableLogic
    private String delFlag;


}
