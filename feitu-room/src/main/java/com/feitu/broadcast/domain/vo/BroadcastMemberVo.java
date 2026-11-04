package com.feitu.broadcast.domain.vo;

import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Date;

/**
 * 公会成员 broadcast_member
 *
 * @author LJ
 * @date 2023-10-14
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
@JsonInclude
public class BroadcastMemberVo
{
    /**
     * 用户id
     */
    private Long userId;

    /**
     * 头像
     */
    private String avatar;

    /**
     * 昵称
     */
    private String nickName;

    /**
     * 财富等级
     */
    private Integer wealthGrade;

    /**
     * 魅力等级
     */
    private Integer charmGrade;

    /**
     * 性别
     */
    private Integer sex;

    /**
     * 生日
     */
    private Date birthdayTime;

    /**
     * 管理字段
     */
    private String inviteExclusive;

    /**
     * 管理字段 没有成员 1管理
     */
//    private String contractType;
}
