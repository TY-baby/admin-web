package com.feitu.app.web.domain;



import lombok.Data;

/**
 * \* @author: Predator
 * \* Date: 2023/10/14 13:35
 * \* Description:
 * \ 第三方获取的个人信息
 */
@Data
public class TokenUserInfo {
    //普通用户的标识，对当前开发者账号唯一
    private String openid;
    //昵称
    private String nickname;
    //普通用户性别，1为男性，2为女性
    private Integer sex;
    //普通用户个人资料填写的省份
    private String province;
    //普通用户个人资料填写的城市
    private String city;
    //国家，如中国为CN
    private String country;
    //用户头像,（用户没有头像时该项为空）
    private String headImgUrl;
    //用户特权信息
    private String[] privilege;
    //用户统一标识
    private String unionId;
}
