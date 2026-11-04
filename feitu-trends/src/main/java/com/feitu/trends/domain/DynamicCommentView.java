package com.feitu.trends.domain;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.feitu.common.annotation.Excel;
import lombok.Data;

import java.util.Date;
@Data
public class DynamicCommentView {
    private Long trendsId; // 动态id
    private String dynamicContent; //动态内容
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @Excel(name = "动态创建时间", width = 30, dateFormat = "yyyy-MM-dd HH:mm:ss")
    private Date dynamicCreatedTime; //动态创建时间
    private Long dynamicUserId; // 动态发布者id
    private String dynamicNickName; // 动态发布者
    private Long commentUserId; // 评论人id
    private String commentNickName; //评论人
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @Excel(name = "动态更新时间", width = 30, dateFormat = "yyyy-MM-dd HH:mm:ss")
    private Date commentCreatedTime; // 评论时间
    private String commentContent; // 评论内容
}
