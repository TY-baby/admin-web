package com.feitu.trends.domain;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.feitu.common.annotation.Excel;
import lombok.Data;

import java.util.Date;

/**
 * 回复类
 */
@Data
public class TrendsReplies {
    private Long replieId; // 回复id
    private String replyText; // 回复内容
    private Long relpyUserId; // 回复人id
    private String relpyNickName; // 回复人昵称
    private String avatar;
    private Long userId; // 评论人id
    private String nickName; // 评论人昵称
    private Long commentId; // 评论id
    private Long atId; //被@人id
    private String atNickName; //被@人昵称
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @Excel(name = "动态创建时间", width = 30, dateFormat = "yyyy-MM-dd HH:mm:ss")
    private Date createdTime; // 创建时间
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @Excel(name = "动态更新时间", width = 30, dateFormat = "yyyy-MM-dd HH:mm:ss")
    private Date updatedTime; // 回复时间
    private Integer status; //状态
    private Integer replyLike; //点赞数
    private Long mediaType;
    private Integer isDelete;
    private Integer currentLikeStatus;

}
