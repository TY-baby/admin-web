package com.feitu.trends.domain.dto;

import lombok.Data;

@Data
public class LikeDTO {
    private Long trendsId; //动态id
    private Long commentId; //  评论id
    private Long replyId; // 回复id
    private Integer like; //点赞
    private Long userId; // 用户id
    private Long likeId;
    private Integer status;
}
