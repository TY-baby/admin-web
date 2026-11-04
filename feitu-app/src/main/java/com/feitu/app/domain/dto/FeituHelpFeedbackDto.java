package com.feitu.app.domain.dto;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.Data;

/**
 * \* @author: Predator
 * \* Date: 2023/12/18 14:13
 * \* Description:
 * \ 帮助与反馈返回类
 */
@Data
@JsonInclude()
public class FeituHelpFeedbackDto {
    /**
     * id兼职type
     */
    private Integer idType;

    /**
     * 名称
     */
    private String name;

    /**
     * 内容
     */
    private String content;

    /**
     * 标志位 0 菜单  1 内容
     */
    private String type;
}
