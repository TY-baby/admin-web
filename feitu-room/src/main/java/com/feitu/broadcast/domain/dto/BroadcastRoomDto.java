package com.feitu.broadcast.domain.dto;

import com.baomidou.mybatisplus.annotation.TableField;
import com.feitu.broadcast.domain.base.Domin;
import com.feitu.common.utils.SecurityUtils;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.validation.constraints.NotEmpty;
import javax.validation.constraints.NotNull;
import java.io.Serializable;

/**
 * 房间（直播间）对象 broadcast_room
 * 
 * @author LJ
 * @date 2023-10-14
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
@ApiModel(value = "房间实体")
public class BroadcastRoomDto extends Domin implements Serializable {
    private static final long serialVersionUID = 1L;

    /**
     * 房间Id
     */
    @ApiModelProperty("房间Id")
    private Long roomId;

    /**
     * 房间标题
     */
    @ApiModelProperty("房间标题")
    @NotEmpty(message = "请输入房间标题")
    private String roomTitle;

    /** 使用人 */
    private Long occupantId;

    /**
     * 房间密码
     */
    private Long roomPassword;

    /**
     * 房间封面
     */
    @ApiModelProperty("房间封面")
    @NotEmpty(message = "请上传房间封面")
    private String roomCover;

    /**
     * 房间背景
     */
    @ApiModelProperty("房间背景")
//    @NotEmpty(message = "请上传房间背景")
    private String roomBackground;

    /**
     * 排序
     */
    private Integer roomSort;
    /**
     * 热门
     */
    private String roomActive;

    /**
     * 公告
     */
    @ApiModelProperty("公告")
    private String roomNotice;

    /**
     * 公会id
     */
    @TableField(exist = false)
    private Long guildId;
    /**
     * 标签id
     */
    @ApiModelProperty("标签id")
    private Long labelId;
    /**
     * 审核状态 0-待审核 1-审核通过 2-审核失败
     */
    private String roomInspect;
    /**
     * 是否禁播：0-正常 1-禁播
     */
    private String roomStatus;
    /**
     * 房间类型：0-个人厅：1-公会厅
     */
    @ApiModelProperty("房间类型")
    @NotNull(message = "请选择选择房间类型")
    private String roomType;
    /**
     * 用户id
     */
    private Long userId;
    /**
     * 用户名称
     */
    private String userName;
    /**
     * 用户性别
     */
    private int sex;
    /**
     * 靓号ID
     */
    private String specialValue;
    /**
     * 标签
     */
    private String labelName;
    /**
     * 是否开播：0-未播 2-开播
     */
    private String roomBrake;
    /**
     * 备注信息
     */
    private String roomNotes;
    /**
     * 公会名称
     */
    private String guildName;
    /**
     * 是否发生通知
     */
    private String  noticeStatus;
    /**
     * 查询条件
     */
    private String  search;
    /**
     * 是否开播
     */
    private String debutStatus;
    public BroadcastRoomDto(String debutStatus,String  search){
        this.debutStatus=debutStatus;
        this.search=search;
    }
    public BroadcastRoomDto(Long roomId,Long  guildId){
        this.roomId=roomId;
        this.guildId=guildId;
    }
}


