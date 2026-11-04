package com.feitu.law.domain;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import com.fasterxml.jackson.datatype.jsr310.deser.LocalDateTimeDeserializer;
import com.fasterxml.jackson.datatype.jsr310.ser.LocalDateTimeSerializer;
import com.feitu.common.annotation.Excel;
import com.feitu.law.domain.base.LawDomin;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiModelProperty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.validation.constraints.NotNull;

/**
 * 靓号管理对象 broadcast_special
 *
 * @author LJ
 * @date 2023-12-04
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
@TableName("broadcast_special")
@Api(tags = "靓号管理对象")
public class LawSpecial extends LawDomin
{
    private static final long serialVersionUID = 1L;

    /**
     * $column.columnComment
     */
    @TableId(type = IdType.AUTO)
    private Long specialId;

    /**
     * 靓号ID
     */
    @Excel(name = "靓号ID")
    @NotNull(message = "靓号ID不能为空")
    @ApiModelProperty("靓号ID")
    private Long specialValue;

    /**
     * 个人靓号价格
     */
    @Excel(name = "靓号价格")
    @NotNull(message = "靓号价格不能为空")
    @ApiModelProperty("靓号价格")
    private BigDecimal specialPrice;

    /**
     * 个人靓号有效期
     */
    @Excel(name = "靓号有效期")
    @NotNull(message = "靓号有效期不能为空")
    @ApiModelProperty("靓号有效期")
    private int specialSustain;
    /**
     * 靓号类型 （0：个厅-1：大厅）
     */
    @Excel(name = "靓号类型")
    @ApiModelProperty("靓号类型")
    private String specialType;
    /**
     * 备注 （0：个厅-1：大厅）
     */
    @Excel(name = "备注")
    @TableField(exist = false)
    @ApiModelProperty("备注")
    private String specialNotes;
    /**
     * 靓号房间中间表ID
     */
    @TableField(exist = false)
    @ApiModelProperty("靓号房间中间表ID")
    private String specialRoomId;
    /**
     *获取类型（1：平台赠送-0：个人购买）
     */
    @TableField(exist = false)
    @ApiModelProperty("获取类型")
    private String obtainType;
    /**
     *购买时间
     */
    @TableField(exist = false)
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @JsonSerialize(using = LocalDateTimeSerializer.class)
    @JsonDeserialize(using = LocalDateTimeDeserializer.class)
    private LocalDateTime buyTime;
    /**
     *失效时间
     */
    @TableField(exist = false)
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @JsonSerialize(using = LocalDateTimeSerializer.class)
    @JsonDeserialize(using = LocalDateTimeDeserializer.class)
    private LocalDateTime expireTime;
    /**
     *房间标题
     */
    @TableField(exist = false)
    @ApiModelProperty("房间标题")
    private String roomTitle;
    /**
     *房间id
     */
    @TableField(exist = false)
    @ApiModelProperty("房间id")
    private Long roomId;
    /**
     *用户id
     */
    @TableField(exist = false)
    @ApiModelProperty("用户id")
    private Long userId;
    /**
     *用户名
     */
    @TableField(exist = false)
    @ApiModelProperty("用户名")
    private String userName;
    /**
     *赠送操作人
     */
    @TableField(exist = false)
    private Long giveBy;
    @TableField(exist = false)
    private Integer isDelete;

    /** 使用状态（0：未使用-1：使用） */
    @Excel(name = "使用状态")
    @ApiModelProperty("使用状态")
    @TableField(exist = false)
    private String useStatus;
    /** 使用状态（0：未过期-1：已过期） */
    @Excel(name = "过期状态")
    @TableField(exist = false)
    private String expireStatus;



}
