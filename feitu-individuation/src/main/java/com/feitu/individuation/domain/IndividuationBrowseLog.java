package com.feitu.individuation.domain;

import com.baomidou.mybatisplus.annotation.*;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import com.fasterxml.jackson.datatype.jsr310.deser.LocalDateTimeDeserializer;
import com.feitu.common.annotation.Excel;
import com.feitu.individuation.config.CustomLocalDateTimeSerializer;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.validation.constraints.NotNull;
import java.time.LocalDateTime;

/**
 * 浏览痕迹记录对象 individuation_browse_log
 *
 * @author feitu
 * @date 2024-01-08
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
public class IndividuationBrowseLog
{
   @TableId(type = IdType.AUTO)
    private Long browseId;

    /** 被浏览人 */
    @Excel(name = "被浏览人")
    @NotNull(message = "请回传被浏览人Id")
    private Long userPassive;

    /** 浏览人 */
    @Excel(name = "浏览人")
    private Long userActive;
    /** 无痕模式状态 */
    @Excel(name = "无痕模式状态")
    @NotNull(message = "请回传无痕模式状态")
    private Long vipOff;

    /** 逻辑删除（0：删除 1：未删除） */
    @TableLogic(value = "0",delval = "1")
    private String delFlag;
    /**
     * 创建时间
     */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @JsonSerialize(using = CustomLocalDateTimeSerializer.class)
    @JsonDeserialize(using = LocalDateTimeDeserializer.class)
    @TableField(fill = FieldFill.INSERT)
    private LocalDateTime createTime;
    /**
     * 浏览人昵称
     */
    @TableField(exist = false)
    private String userActiveName;
    /**
     * 浏览人头像
     */
    @TableField(exist = false)
    private String activeAvatar;

    /**
     * 浏览人性别
     */
    @TableField(exist = false)
    private String activeSex;
    /**
     * 被浏览人昵称
     */
    @TableField(exist = false)
    private String userPassiveName;
    /**
     * 浏览人头像
     */
    @TableField(exist = false)
    private String passiveAvatar;

    /**
     * 浏览人性别
     */
    @TableField(exist = false)
    private String passiveSex;

    /**
     * 用户名
     */
    @TableField(exist = false)
    private String userName;



}
