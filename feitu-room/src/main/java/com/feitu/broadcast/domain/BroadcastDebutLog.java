package com.feitu.broadcast.domain;

import com.baomidou.mybatisplus.annotation.FieldFill;
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import javax.validation.constraints.NotEmpty;
import javax.validation.constraints.NotNull;
import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 *
 *@author LJ
 *@date 2023/11/1
 */
@Data
public class BroadcastDebutLog {
    private static final long serialVersionUID = 1L;

    @TableId(type = IdType.AUTO)
    @NotNull(message = "请回传开播记录id")
    private Long debutLogId;
    /** 房间Id */
    @ApiModelProperty( "房间Id")
    @NotNull(message = "请回传开房间Id")
    private Long roomId;

    /** 开始时间 */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @ApiModelProperty( "开始时间")
    @TableField(fill = FieldFill.INSERT)
    private LocalDateTime startTime;

    /** 结束时间 */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @ApiModelProperty( "结束时间")
    @TableField(fill = FieldFill.UPDATE)
    private LocalDateTime endTime;

    /** 累计人数 */
    @ApiModelProperty( "累计人数")
    @NotNull(message = "请回传累计人数")
    private int debutActivePop;

    /** 开播状态 0：正在开播 1：已结束 */
    @ApiModelProperty( "开播状态")
    private String debutStatus;

    /** 开播通知0：发送通知 1：不发送 */
    @ApiModelProperty("开播通知")
    private String noticeStatus;

    /** 累计弹幕*/
    @ApiModelProperty("累计弹幕")
    @NotNull(message = "请回传累计弹幕")
    private int debutBarrage;

    /** 累计弹幕*/
    @ApiModelProperty("累计收礼数")
    private BigDecimal debutIncome;
    /** 公会ID*/
    @ApiModelProperty("公会ID")
    private Long guildId;

    /** 房间类型*/
    @ApiModelProperty("房间类型")
    @TableField(exist = false)
    private String roomType;

    @ApiModelProperty("创建人ID")
    private Long createBy;


}
