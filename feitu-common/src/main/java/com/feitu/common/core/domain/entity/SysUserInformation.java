package com.feitu.common.core.domain.entity;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.io.Serializable;
import java.util.Date;

/**
 * 用户个人信息表
 * @TableName sys_user_information
 */
@TableName(value ="sys_user_information")
@Data
public class SysUserInformation implements Serializable {
    /**
     * id
     */
    @TableId(value = "id")
    private Long id;

    /**
     * 用户昵称
     */
    @TableField(value = "nick_name")
    private String nickName;

    /**
     * 经验值
     */
    @TableField(value = "experience")
    private Long experience;

    /**
     * 财富等级
     */
    @TableField(value = "wealth_grade")
    private Integer wealthGrade;

    /**
     * 明星等级
     */
    @TableField(value = "charm_grade")
    private Integer charmGrade;

    /**
     * 魅力值
     */
    @TableField(value = "charm_value")
    private Long charmValue;

    /**
     * 财富值
     */
    @TableField(value = "wealth_value")
    private Long wealthValue;

    /**
     * 用户性别（0男 1女）
     */
    @TableField(value = "sex")
    private Integer sex;

    /**
     * 用户地址
     */
    @TableField(value = "area")
    private String area;

    /**
     * 头像地址
     */
    @TableField(value = "avatar")
    private String avatar;

    /**
     * 生日
     */
    @TableField(value = "birthday_time")
    private Date birthdayTime;

    /**
     * 个人介绍
     */
    @TableField(value = "signature")
    private String signature;

    /**
     * 关注数量
     */
    @TableField("care")
    private Integer care;

    /**
     * 粉丝数量
     */
    @TableField("fans")
    private Integer fans;

    /**
     * 相册地址
     */
    @TableField(value = "album")
    private String album;

    /**
     * 个人装扮json字符串
     */
    @TableField(value = "dress_up")
    private String  dressUp;

    /**
     * 希望认识标签(6个以“,”分割)
     */
    @TableField(value = "hope_tags")
    private String hopeTags;

    /**
     * 个人标签id字符串(6个以","分割)
     */
    @TableField(value = "personal_tags")
    private String personalTags;

    /**
     * 贵族id
     */
    @TableField(value = "noble_id")
    private String nobleId;

    /**
     * 邀请二维码id
     */
    @TableField(value = "invitation_is_polite_id")
    private Integer invitationIsPoliteId;

    /**
     * 认证信息id
     */
    @TableField(value = "real_authentication_id")
    private Long realAuthenticationId;
    /**
     * 实名认证: 1-认证，0-没认证
     */
    @TableField(value = "real_authentication_status")
    private Integer realAuthenticationStatus;

    /**
     * 装扮(包含 头饰,坐骑,气泡,音浪,等)
     **/
    @TableField(value = "attire")
    private String attire;

    @TableField(exist = false)
    private static final long serialVersionUID = 1L;

}
