package com.feitu.broadcast.domain;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.feitu.broadcast.domain.base.Domin;
import com.feitu.common.annotation.Excel;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.validation.constraints.NotNull;

/**
 * 房间黑名单对象 broadcast_blacklist
 *
 * @author LJ
 * @date 2023-12-26
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
public class BroadcastBlacklist extends Domin
{
    @TableId(type = IdType.AUTO)
    private Long blacklistId;

    /** 用户名称 */
    @Excel(name = "用户名称")
    private Long userId;

    /** 房间名称 */
    @Excel(name = "房间名称")
    private Long roomId;

    /** 备注 */
    @Excel(name = "备注")
    private String blacklistNotes;

    /** 用户名称 */
    @TableField(exist = false)
    private String userName;
    /** 用户头像 */
    @TableField(exist = false)
    private String avatar;
    /** 用户性别 */
    @TableField(exist = false)
    private String sex;
    /** 开播id */
    @TableField(exist = false)
    private Long debutLogId;



}
