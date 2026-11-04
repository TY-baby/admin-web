package com.feitu.app.domain.dto;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.feitu.common.domain.GiftGiftForm;
import com.feitu.gift.domain.GiftGift;
import lombok.Data;

import java.io.Serializable;
import java.util.Date;
import java.util.List;
import java.util.Map;

/**
 * 用户个人信息表
 * @author feitu
 */
@Data
@JsonInclude() //序列化后为 无有效值的属性 也参与序列化
public class SysUserInformationDto implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 用户id
     */
    private Long id;

    /**
     * 用户昵称
     */
    private String nickName;

    /**
     * 经验值
     */
    private Long experience;

    /**
     * 财富等级
     */
    private Integer wealthGrade;

    /**
     * 明星等级
     */
    private Integer charmGrade;

    /**
     * 魅力值
     */
    private Long charmValue;

    /**
     * 财富值
     */
    private Long wealthValue;

    /**
     * 用户性别（0男 1女）
     */
    private Integer sex;

    /**
     * 用户地址
     */
    private String area;

    /**
     * 头像地址
     */
    private String avatar;

    /**
     * 生日
     */
    @JsonFormat(pattern = "yyyy-MM-dd")
    private Date birthdayTime;

    /**
     * 临时年龄
     */
    private Integer age;

    /**
     * 个人介绍
     */
    private String signature;

    /**
     * 关注数量
     */
    private Integer care;

    /**
     * 粉丝数量
     */
    private Integer fans;

    /**
     * 相册数组
     */
    private String[] albums;

    /**
     * 个人装扮json字符串
     */
    private String  dressUp;

    /**
     * 希望认识标签(6个以“,”分割)
     */
    private String hopeTags;

    /**
     * 动态数量
     */
    private Integer trendsNumber;

    /**
     * 个人标签id字符串(6个以","分割)
     */
    private String personalTags;

    /**
     * 礼物集合
     */
    private List<GiftGift> giftGiftForms;

    /**
     * 礼物数量
     */
    private Map<String,Integer> giftNumber;

    /**
     * 贵族id
     */
    private String nobleId;

    /**
     * 贵族信息
     */
    private Object nodeInfo;

    /**
     * 邀请二维码id
     */
    private String invitationIsPoliteId;

    /**
     * 实名认证: 1-认证，0-没认证
     */
    private Integer realAuthenticationStatus;

    /**
     * 查询其他人信息是否是自己的好友
     */
    private Integer friendStatus;

    /**
     * 所有装饰
     */
    private String attire;

    /**
     * @Date 2024/3/6 11:46
     * @Author Predator
     * @Description 主播判断 0用户 1主播
     **/
    private Integer memberStatus;
}
