package com.feitu.broadcast.domain;

import com.baomidou.mybatisplus.annotation.FieldFill;
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import com.fasterxml.jackson.datatype.jsr310.deser.LocalDateTimeDeserializer;
import com.fasterxml.jackson.datatype.jsr310.ser.LocalDateTimeSerializer;
import com.feitu.common.annotation.Excel;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.validation.constraints.NotEmpty;
import javax.validation.constraints.NotNull;
import java.time.LocalDateTime;

/**
 * 禁言记录对象 broadcast_muted
 *
 * @author LJ
 * @date 2023-12-26
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
@ApiModel(value="禁言记录")
public class BroadcastMuted
{
    private static final long serialVersionUID = 1L;

    @TableId(type= IdType.AUTO)
    private Long mutedId;

    /** 用户名称 */
    @Excel(name = "用户名称")
    @ApiModelProperty("用户id")
    @NotNull(message = "请回传用户id")
    private Long userId;
    /** 用户名称 */
    @TableField(exist = false)
    private String userName;
    /** 用户性别 */
    @TableField(exist = false)
    private String sex;
    /** 用户头像 */
    @TableField(exist = false)
    private String avatar;
    /** 房间名称 */
    @Excel(name = "房间名称")
    @NotNull(message = "请回传房间id")
    @ApiModelProperty("房间id")
    private Long roomId;

    /** 开播id */
    @ApiModelProperty("开播id")
    @NotNull(message = "请回传开播id")
    private Long debutLogId;

    /** 禁言时长（分钟）暂未用 */
    @Excel(name = "禁言时长", readConverterExp = "分钟")
    private String duration;

    /** 禁言状态（0：禁言 1：取消） */
    @Excel(name = "禁言状态", readConverterExp = "0：禁言,1：取消")
    @ApiModelProperty("禁言状态（0：禁言 1：取消）")
    @NotEmpty(message = "请回传禁言状态（0：禁言 1：取消）")
    private String mutedStatus;
    /** 创建时间 */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @JsonSerialize(using = LocalDateTimeSerializer.class)
    @JsonDeserialize(using = LocalDateTimeDeserializer.class)
    @TableField(fill = FieldFill.INSERT)
    private LocalDateTime createTime;

    /** 创建人 */
    private Long createBy;

    /**修改时间*/
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @JsonSerialize(using = LocalDateTimeSerializer.class)
    @JsonDeserialize(using = LocalDateTimeDeserializer.class)
    @TableField(fill = FieldFill.UPDATE)
    private LocalDateTime updateTime;

    /** 修改人 */
    private Long updateBy;


}
