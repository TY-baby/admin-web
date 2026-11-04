package com.feitu.broadcast.domain;

import com.baomidou.mybatisplus.annotation.FieldFill;
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.feitu.common.annotation.Excel;
import io.swagger.annotations.ApiModelProperty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotEmpty;
import javax.validation.constraints.NotNull;
import java.time.LocalDateTime;

/**
 * 主持人管理对象 broadcast_role_arrange
 *
 * @author LJ
 * @date 2023-11-14
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
public class BroadcastRoleArrange
{
    private static final long serialVersionUID = 1L;

    /** $column.columnComment */
    @TableId(type= IdType.AUTO)
    private Long arrangeId;

    /** 角色ID */
    @Excel(name = "角色ID")
    private Long roleId;

    /** 用户ID */
    @Excel(name = "用户ID")
    @NotNull(message = "请回填用户ID")
    private Long userId;

    /** 房间ID */
    @Excel(name = "房间ID")
    @NotNull(message = "请回填房间ID")
    private Long roomId;

    /** 操作人ID */
    @Excel(name = "操作人ID")
    @NotNull(message = "请回填操作人ID")
    private Long createBy;

    /** 创建时间 */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @Excel(name = "创建时间")
    @TableField(fill = FieldFill.INSERT)
    private LocalDateTime createTime;
    /**
     * 用户名称
     */
    @ApiModelProperty("用户名称")
    @TableField(exist = false)
    private String userName;
    /**
     * 用户头像
     */
    @TableField(exist = false)
    private String avatar;
    /** 角色标识 */
    @Excel(name = "角色标识")
    @ApiModelProperty("角色标识")
    @NotEmpty(message = "请回填角色标识")
    @TableField(exist = false)
    private String roomRoleKey;

    /**
     * 操作状态（0设置，1取消）
     */
    @TableField(exist = false)
    @NotNull(message = "请回填操作状态（0设置，1取消）")
    private int operateStatus;
    /** 角色名称 */
    @Excel(name = "角色名称")
    @NotBlank(message = "请回填角色名称")
    @TableField(exist = false)
    private String roleName;
    @TableField(exist = false)
    private Long debutLogId;
    public BroadcastRoleArrange(Long roomId,Long userId){
        this.roomId=roomId;
        this.userId=userId;

    }

}
