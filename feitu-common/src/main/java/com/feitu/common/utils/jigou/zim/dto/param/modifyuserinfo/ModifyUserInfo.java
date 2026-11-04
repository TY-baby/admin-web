package com.feitu.common.utils.jigou.zim.dto.param.modifyuserinfo;


import cn.hutool.json.JSONUtil;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.feitu.common.core.domain.entity.SysUserInformation;
import lombok.Data;

import java.io.Serializable;

/**
 * \* @author: Predator
 * \* Date: 2023/12/14 13:41
 * \* Description:
 * \ zim修改个人信息对象
 */
@Data
public class ModifyUserInfo implements Serializable {

    private static final long serialVersionUID = 520L;

    //用户id
    @JsonProperty("UserId")
    private String userId;

    //用户昵称
    @JsonProperty("UserName")
    private String nickName;

    //头像
    @JsonProperty("UserAvatar")
    private String userAvatar;

    //用户额外信息 32 KB
    @JsonProperty("Extra")
    private String extra;

    public ModifyUserInfo() {

    }

    public ModifyUserInfo(String userId, String nickName, String userAvatar) {
        this.userId = userId;
        this.nickName = nickName;
        this.userAvatar = userAvatar;
    }

    public ModifyUserInfo(String nickName, String userAvatar,SysUserInformation sysUserInformation) {
        this.userId = String.valueOf(sysUserInformation.getId());
        this.nickName = nickName;
        this.userAvatar = userAvatar;

        //参数（json对象，boolean） 第二个参数是判断 false表示不跳过空值 true跳过空值
        this.extra = JSONUtil.parseObj(sysUserInformation,false).toString();

        //ps： {"id":null,"nickName":"你好","experience":null,"wealthGrade":null,"charmGrade":null,"charmValue":null,
        // "wealthValue":null,"sex":null,"area":null,"avatar":null,"birthdayTime":null,"signature":null,"care":null,
        // "fans":null,"album":null,"dressUp":null,"hopeTags":null,"personalTags":null,"nobleId":null,"invitationIsPoliteId":null,
        // "realAuthenticationId":null,"realAuthenticationStatus":null,"attire":null}
    }

}
