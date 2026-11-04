package com.feitu.broadcast.domain;

import com.baomidou.mybatisplus.annotation.FieldFill;
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.feitu.common.annotation.Excel;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.validation.constraints.NotNull;
import java.time.LocalDateTime;
import java.util.Map;

/**
 * 申请麦序
 *
 * @author LJ
 * @date 2023/10/30
 */
@Data
@ApiModel(value = "申请麦序")
@AllArgsConstructor
@NoArgsConstructor
public class BroadcastSerialRequest {

    @TableId(type = IdType.AUTO)
    private Long requestId;

    @ApiModelProperty(value = "房间Id")
    @NotNull(message = "请传入房间Id")
    private Long roomId;

    @ApiModelProperty(value = "申请时间")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @TableField(fill = FieldFill.INSERT)
    private LocalDateTime createTime;

    private LocalDateTime concurTime;

    @ApiModelProperty(value = "用户id")
    private Long userId;

    private Long serialId;
    @TableField(exist = false)
    private String userName;

    @TableField(exist = false)
    private String avatar;

    @TableField(exist = false)
    private String sex;

    @TableField(exist = false)
    private String roomTitle;

    @TableField(exist = false)
    private String nickName;
    /**
     * 组合查询条件
     */
    @TableField(exist = false)
    private String condition;

    @TableField(exist = false)
    private Long guildId;

    @NotNull(message = "请回传开播id")
    private Long debutLogId;

    @TableField(exist = false)
    private LocalDateTime downTime;

    @TableField(exist = false)
    private String serialValue;

    /** 请求参数 */
    @TableField(exist  = false)
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private Map<String, Object> params;

    public BroadcastSerialRequest(Long roomId, Long userId, Long serialId) {
        this.roomId=roomId;
        this.userId=userId;
        this.serialId=serialId;
    }

    public BroadcastSerialRequest(Long roomId, Long userId) {
        this.roomId=roomId;
        this.userId=userId;
    }


}
