package com.feitu.individuation.domain;

import java.time.LocalDateTime;
import java.util.Date;
import java.util.Map;

import com.baomidou.mybatisplus.annotation.*;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import com.fasterxml.jackson.datatype.jsr310.deser.LocalDateTimeDeserializer;
import com.fasterxml.jackson.datatype.jsr310.ser.LocalDateTimeSerializer;
import com.feitu.common.annotation.Excel;
import com.feitu.individuation.domain.base.info;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.validation.constraints.NotNull;

/**
 * 青少年监护模式对象 individuation_guardianship
 *
 * @author LJ
 * @date 2024-01-04
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
public class IndividuationGuardianship extends info {


    @TableId(type = IdType.AUTO)
    private Long guardianshipId;

    /**
     * 用户id
     */
    @Excel(name = "用户id")
    @NotNull(message = "请回传用户id")
    private Long userId;

    /**
     * 监护密码
     */
    @NotNull(message = "请回传用户密码")
    private String password;

    /**
     * 登录时间
     */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @Excel(name = "登录时间", width = 30, dateFormat = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime loginTime;

    /**
     * 开启状态（0：关闭，1：开启，2：请输入监护密码）
     */
    @Excel(name = "开启状态", readConverterExp = "0：开启，1：关闭，2：请输入监护密码")
    private String guardianshipStatus;

    /**
     * 创建时间
     */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @JsonSerialize(using = LocalDateTimeSerializer.class)
    @JsonDeserialize(using = LocalDateTimeDeserializer.class)
    @TableField(fill = FieldFill.INSERT)
    private LocalDateTime createTime;

    /**
     * 修改时间
     */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @JsonSerialize(using = LocalDateTimeSerializer.class)
    @JsonDeserialize(using = LocalDateTimeDeserializer.class)
    @TableField(fill = FieldFill.UPDATE)
    private LocalDateTime updateTime;


}
