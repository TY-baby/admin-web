package com.feitu.trends.domain;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.feitu.common.annotation.Excel;
import com.feitu.common.core.domain.entity.SysUserInformation;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.util.Date;
import java.util.List;

/**
 * 动态对象 trends__trends
 *
 * @author feitu
 * @date 2023-10-25
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
public class TrendsTrends implements Serializable,Comparable<TrendsTrends>
{
    private static final long serialVersionUID = 1L;

    /** 动态id */
    private Long trendsId;

    /** 用户id */
    @Excel(name = "用户id")
    private Long userId;

    private String nickName;

    private String avatar;

    private Date birthdayTime;

    private Integer sex;

    /** 动态内容 */
    @Excel(name = "动态内容")
    private String content;

    /** 媒体类型 */
    @Excel(name = "媒体类型")
    private Long mediaType;

    private List<TrendsMedia> medias;

    /** 点赞数 */
    @Excel(name = "点赞数")
    private Long likeCount;

    private Integer currentLikeStatus; // 点赞状态

    /** 评论数 */
    @Excel(name = "评论数")
    private Long commentCount; // 评论数

    /** 动态的状态(0=未发布，1=已发布，2=删除) */
    @Excel(name = "动态的状态(0=未发布，1=已发布，2=删除)")
    private Integer status;

    /** 动态创建时间 */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @Excel(name = "动态创建时间", width = 30, dateFormat = "yyyy-MM-dd HH:mm:ss")
    private Date createdTime;

    /** 动态更新时间 */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @Excel(name = "动态更新时间", width = 30, dateFormat = "yyyy-MM-dd HH:mm:ss")
    private Date updatedTime;
    // 动态浏览量
    private Integer pageviews;
    private List<TrendsComment> trendsCommentList;
    private Integer isDelete; //是否删除
    private Integer careType;


    @Override
    public int compareTo(TrendsTrends o) {
        return this.createdTime.compareTo(o.getCreatedTime());
    }
}
