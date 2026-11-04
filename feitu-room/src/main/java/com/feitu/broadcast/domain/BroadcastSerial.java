package com.feitu.broadcast.domain;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import javax.validation.constraints.NotEmpty;
import javax.validation.constraints.NotNull;

/**
 *
 *@author LJ
 *@date 2023/10/30
 */
@Data
@ApiModel(value="麦序")
public class BroadcastSerial {
    @TableId(type = IdType.AUTO)
    @NotNull(message = "麦序id不能为空")
    private Long serialId;
    /**
     * 麦序值
     */
    @ApiModelProperty("麦序值")
    private String serialValue;
    /**
     * 房间Id
     */
    @ApiModelProperty("房间Id")
    private Long roomId;
    /**
     * 麦序状态（0：空置，1：申请，2：使用）
     */
    @ApiModelProperty("麦序状态（0：空置，1：锁定，2：使用）")
    @NotEmpty(message = "麦序状态不能为空")
    private String serialStatus;
    /**
     * 用户id
     */
    @ApiModelProperty("用户id")
    private Long userId;
 /**
     * 麦克风状态（0:自己关，1：开，2:管理员关）
     */
    @ApiModelProperty("麦克风状态")
    private String mikeStatus;

    /**
     * 用户性别
     */
    @TableField(exist = false)
    private Integer sex;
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
    /**
     * 魅力值
     */
    @TableField(exist = false)
    private String charmSum;
    /**
     * 开播id
     */
    @TableField(exist = false)
//    @NotNull(message = "开播id不能为空")
    private Long debutLogId;

    @TableField(exist = false)
    private String streamId;
    //头像框
    @TableField(exist = false)
    private String dressUp;

    @TableField(exist = false)
    private String serialUpper;


}
