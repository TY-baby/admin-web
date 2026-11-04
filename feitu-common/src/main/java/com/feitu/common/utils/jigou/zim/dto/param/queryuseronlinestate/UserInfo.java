package com.feitu.common.utils.jigou.zim.dto.param.queryuseronlinestate;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.feitu.common.core.domain.entity.SysUserInformation;
import lombok.Data;

import java.io.Serializable;

/**
 * \* @author: Predator
 * \* Date: 2023/12/14 13:41
 * \* Description:
 * \ zim保存实例对象
 */
@Data
public class UserInfo implements Serializable {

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

    public UserInfo() {

    }

    public UserInfo(String userId, String nickName, String userAvatar) {
        this.userId = userId;
        this.nickName = nickName;
        this.userAvatar = userAvatar;
    }

    public UserInfo(SysUserInformation sysUserInformation) {
        this.userId = String.valueOf(sysUserInformation.getId());
        this.nickName = sysUserInformation.getNickName();
        this.userAvatar = sysUserInformation.getAvatar();
    }
}
