package com.feitu.law.domain;

import java.time.LocalDateTime;
import java.util.Date;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableLogic;
import com.baomidou.mybatisplus.annotation.TableName;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import com.fasterxml.jackson.datatype.jsr310.deser.LocalDateTimeDeserializer;
import com.fasterxml.jackson.datatype.jsr310.ser.LocalDateTimeSerializer;
import com.feitu.common.annotation.Excel;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import io.swagger.annotations.ApiOperation;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.validation.constraints.NotEmpty;
import javax.validation.constraints.NotNull;

/**
 * 个人，大厅靓号中间对象 broadcast_room_special
 *
 * @author LJ
 * @date 2023-12-02
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
@ApiModel(value="个人，大厅靓号中间对象")
@TableName("broadcast_room_special")
public class LawRoomSpecial
{
    private static final long serialVersionUID = 1L;

    /** $column.columnComment */
    private Long specialRoomId;

    /** 靓号id */
    @Excel(name = "靓号id")
    @ApiModelProperty(value = "靓号id",required = true)
    @NotNull(message = "请回传靓号id")
    private Long specialId;

    /** 备注 */
    @Excel(name = "备注")
    @ApiModelProperty("备注")
    private String specialNotes;

    /** 类型（1：自行购买，0后台赠送） */
    @Excel(name = "类型")
    @ApiModelProperty("类型")
    private String obtainType;
    /**
     * 靓号类型 （0：个厅-1：大厅）
     */
    @Excel(name = "靓号类型")
    @ApiModelProperty(value = "靓号类型 （0：个厅-1：大厅）",required = true)
    @NotEmpty(message = "请回传靓号类型")
    @TableField(exist = false)
    private String specialType;

    /** 使用状态（0：未使用-1：使用） */
    @Excel(name = "使用状态")
    @ApiModelProperty("使用状态")
    private String useStatus;

    /** 房间id */
    @Excel(name = "房间id")
    @ApiModelProperty("房间id")
    private Long roomId;

    /** 用户id */
    @Excel(name = "用户id")
    @ApiModelProperty("用户id")
    @TableField(exist = false)
    private Long userId;

    /** 购买时间 */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @Excel(name = "购买时间", width = 30, dateFormat = "yyyy-MM-dd HH:mm:ss")
    @ApiModelProperty("购买时间")
    @JsonSerialize(using = LocalDateTimeSerializer.class)
    @JsonDeserialize(using = LocalDateTimeDeserializer.class)
    private LocalDateTime buyTime;

    /** 结束时间 */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @JsonSerialize(using = LocalDateTimeSerializer.class)
    @JsonDeserialize(using = LocalDateTimeDeserializer.class)
    @Excel(name = "结束时间", width = 30, dateFormat = "yyyy-MM-dd HH:mm:ss")
    @ApiModelProperty("结束时间")
    private LocalDateTime expireTime;

    /** 赠送操作人 */
    @Excel(name = "赠送操作人")
    @ApiModelProperty("赠送操作人")
    private Long giveBy;

    /** 逻辑删除 */
    @Excel(name = "逻辑删除")
    @TableLogic
    private Integer isDelete;
    /** 订单id */
    @Excel(name = "订单id")
    @ApiModelProperty("订单id")
    private String orderId;
    /**
     * 靓号有效期
     */
    @ApiModelProperty("靓号有效期")
    @TableField(exist = false)
    private int specialSustain;

}
