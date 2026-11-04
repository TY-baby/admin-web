package com.feitu.trends.domain.dto;

import com.feitu.trends.domain.ImagePath;
import lombok.Data;

import java.io.Serializable;
import java.util.List;

@Data
public class TrendsDTO implements Serializable {
    // 动态文本
    private String content;
    // 动态图片列表
    private List<ImagePath> list;
    private Long trendsId; //动态id
    private Long commentId; // 评论id
    private Long replieId; // 回复id
    private Long userId; //用户id
    private Integer pageSizes;
    private Integer pageNums;
    private Integer finder; // 0 动态列表 1 关注的动态列表
    private List<Long> userIds; // 个人动态 传数组



}
