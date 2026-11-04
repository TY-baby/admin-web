package com.feitu.app.domain.dto;

import com.baomidou.mybatisplus.annotation.TableField;
import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.Data;

/**
 * 用户反馈表
 * @TableName feitu_user_feedback
 */
@Data
@JsonInclude()
public class FeituUserFeedbackDto {

    /**
     * 类型
     */
    private String type;

    /**
     * 反馈的内容
     */
    private String content;

    /**
     * 反馈图片
     */
    private String[] imgs;

    /**
     * 联系方式
     */
    private String contact;


    @TableField(exist = false)
    private static final long serialVersionUID = 1L;

}