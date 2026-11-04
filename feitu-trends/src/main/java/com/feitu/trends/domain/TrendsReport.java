package com.feitu.trends.domain;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.feitu.common.annotation.Excel;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Date;

/**
 * 举报动态对象 trends_report
 *
 * @author feitu
 * @date 2023-11-11
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
public class TrendsReport
{
    private static final long serialVersionUID = 1L;

    /** 举报id */
    private Long reportId;

    /** 举报人 */
    @Excel(name = "举报人")
    private Long userId;
    private String userNickName;

    /** 被举报人 */
    @Excel(name = "被举报人")
    private Long reportedUserId;
    private String reportedUserNickName;

    /** 举报的动态id */
    @Excel(name = "举报的动态id")
    private Long trendsId;
    private String trendsContent;

    /** 举报的评论id */
    @Excel(name = "举报的评论id")
    private Long commentId;
    private String commentContent;

    /** 举报的回复id */
    @Excel(name = "举报的回复id")
    private Long replyId;
    private String replyText;

    /** 举报的图片 */
    @Excel(name = "举报的图片")
    private String reportImg;

    /** 该条内容 */
    @Excel(name = "该条内容")
    private String reportedContext;

    /** 创建时间 */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @Excel(name = "创建时间", width = 30, dateFormat = "yyyy-MM-dd HH:mm:ss")
    private Date createdTime;

    /** 更新时间 */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @Excel(name = "更新时间", width = 30, dateFormat = "yyyy-MM-dd HH:mm:ss")
    private Date updatedTime;

    /** 操作人 */
    @Excel(name = "操作人")
    private String reviewer;

    /** 操作时间 */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @Excel(name = "操作时间", width = 30, dateFormat = "yyyy-MM-dd HH:mm:ss")
    private Date reviewerTime;

    private Integer status; //举报审核状态 0=审核中，1=未违规，2=违规
    private String violationType;



}
