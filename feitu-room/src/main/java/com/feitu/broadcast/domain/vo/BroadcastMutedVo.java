package com.feitu.broadcast.domain.vo;

import com.baomidou.mybatisplus.annotation.FieldFill;
import com.baomidou.mybatisplus.annotation.TableField;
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
public class BroadcastMutedVo
{
    /** $column.columnComment */
    private Long mutedId;

    /** 用户id */
    private Long userId;
    /** 用户名称 */
    private String userName;
    /** 用户头像 */
    private String avatar;

    /** 房间名称 */
    private Long roomId;

    /** 开播id */
    private Long debutLogId;

    /** 禁言时长（分钟）暂未用 */
    private String duration;

    /** 禁言状态（0：禁言 1：取消） */
    private String mutedStatus;
    /** 创建时间 */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @JsonSerialize(using = LocalDateTimeSerializer.class)
    @JsonDeserialize(using = LocalDateTimeDeserializer.class)
    private LocalDateTime createTime;

    /** 创建人 */
    private Long createBy;

    /**修改时间*/
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @JsonSerialize(using = LocalDateTimeSerializer.class)
    @JsonDeserialize(using = LocalDateTimeDeserializer.class)
    private LocalDateTime updateTime;

    /** 修改人 */
    private Long updateBy;


}
