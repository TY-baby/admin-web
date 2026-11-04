package com.feitu.trends.domain;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.feitu.common.annotation.Excel;
import lombok.Data;

import java.io.Serializable;
import java.util.Date;
import java.util.List;

@Data
public class TrendsComment implements Serializable {
    private Long commentId; // 评论id
    private Long trendsId;  // 动态id
    private String content; // 评论内容
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @Excel(name = "动态创建时间", width = 30, dateFormat = "yyyy-MM-dd HH:mm:ss")
    private Date createdTime; // 评论创建时间
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @Excel(name = "动态更新时间", width = 30, dateFormat = "yyyy-MM-dd HH:mm:ss")
    private Date updatedTime; // 评论更新时间
    private Long superId; // 上级评论
    private Integer status; //状态
    private Long userId; // 用户id
    private String nickName; // 用户昵称
    private String avatar; // 用户头像
    private Integer count; // 回复总条数
    private Long commentLike;
    private Long mediaType;
    private Integer isDelete;
    private List<TrendsMedia> medias;
    private List<TrendsReplies> replies; //评论子集
    private Integer currentLikeStatus;

}
