package com.feitu.broadcast.domain;

import com.baomidou.mybatisplus.annotation.FieldFill;
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.feitu.common.annotation.Excel;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.validation.constraints.NotNull;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.Date;

/**
 * 收藏对象 broadcast_collect
 * 
 * @author LJ
 * @date 2023-10-14
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
public class BroadcastCollect
{
    private static final long serialVersionUID = 1L;

    @TableId(type = IdType.AUTO)
    private Long collectId;

    /** 用户id */
    @Excel(name = "用户id")
    @NotNull(message = "请传入用户id")
    private Long userId;

    /** 房号id */
    @Excel(name = "房号id")
    @NotNull(message = "请传入用户id")
    private Long roomId;

    /** 收藏时间 */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @TableField(fill = FieldFill.INSERT)
    private LocalDateTime createTime;

    /** 收藏状态（0-收藏，1-取消收藏） */
    @Excel(name = "收藏状态")
    private String collectType;

    /** 修改时间 */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
//    @TableField(fill = FieldFill.UPDATE)
    private LocalDateTime updateTime;

    /** 房间标题 */
    @TableField(exist = false)
    private String roomTitle;
    /** 房间房间封面图 */
    @TableField(exist = false)
    private String roomCover;

    /** 开播状态 0-开播 1-未开播 */
    @TableField(exist = false)
    private String debutStatus;

    /** 开播id */
    @TableField(exist = false)
    private String debutLogId;

    /**
     * 累计人数
     */
    @TableField(exist = false)
    private int debutActivePop;

}
