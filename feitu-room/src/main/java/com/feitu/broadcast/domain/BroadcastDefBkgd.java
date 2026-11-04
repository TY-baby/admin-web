package com.feitu.broadcast.domain;

import com.baomidou.mybatisplus.annotation.FieldFill;
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import com.fasterxml.jackson.datatype.jsr310.deser.LocalDateTimeDeserializer;
import com.fasterxml.jackson.datatype.jsr310.ser.LocalDateTimeSerializer;
import com.feitu.common.annotation.Excel;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.validation.constraints.NotEmpty;
import javax.validation.constraints.NotNull;
import java.time.LocalDateTime;
import java.util.Map;

/**
 * 系统默认房间背景图对象 broadcast_def_bkgd
 *
 * @author LJ
 * @date 2023-12-18
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
public class BroadcastDefBkgd
{
    private static final long serialVersionUID = 1L;

    @TableId(type = IdType.AUTO)
    private Long defBkgdId;

    /** 背景图 */
    @Excel(name = "背景图")
    @NotEmpty(message = "请选择图片")
    private String url;
    /** 创建时间 */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @JsonSerialize(using = LocalDateTimeSerializer.class)
    @JsonDeserialize(using = LocalDateTimeDeserializer.class)
    @TableField(fill = FieldFill.INSERT)
    private LocalDateTime createTime;

    /** 创建人 */
    private Long createBy;

    /** 图片标题 */
    @NotEmpty(message = "请输入图片标题")
    private String imgeTitle;

    /** 请求参数 */
    @TableField(exist  = false)
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private Map<String, Object> params;
}
