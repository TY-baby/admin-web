package com.feitu.individuation.domain;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.Map;

import com.baomidou.mybatisplus.annotation.*;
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

import javax.validation.constraints.NotNull;

/**
 * vip管理对象 individuation_vip
 *
 * @author feitu
 * @date 2024-01-09
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
public class IndividuationVip
{
    @TableId(type = IdType.AUTO)
    private Long vipId;

    /** 有效期 */
    @Excel(name = "有效期")
    private Integer vipSustain;

    /** vip类型（暂留字段） */
    @Excel(name = "vip类型", readConverterExp = "暂=留字段")
    @NotNull(message="vip类型不能为空")
    private String vipType;

    /** vip价格 */
    @Excel(name = "vip价格")
    private BigDecimal vipPrice;

    /** 逻辑删除（0：正常 1：删除） */
    @TableLogic
    private String delFlag;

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

    /** 请求参数 */
    @TableField(exist  = false)
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private Map<String, Object> params;

}
