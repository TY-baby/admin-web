package com.feitu.system.domain.vo;

import com.feitu.common.core.domain.entity.SysUserInformation;
import lombok.Data;

import java.io.Serializable;

/**
 * \* @author: Predator
 * \* Date: 2023/11/18 11:01
 * \* Description:
 * \ 个人信息修改审核实体类
 */
@Data
public class InformationMQ implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 用户id
     */
    private Long id;
    /**
     * 昵称
     */
    private String nickName;
    /**
     * 头像地址
     */
    private String avatar;
    /**
     * 个人介绍
     */
    private String signature;
    /**
     * 新相册数组数组
     */
    private String[] albums;

    /**
     * 旧相册地址
     */
    private String album;

    /**
     * 刷新token
     */
    private String token;

    public InformationMQ() {
    }

    public InformationMQ(SysUserInformation sysUserInformation, String[] albums,String token){
        this.id = sysUserInformation.getId();
        this.nickName = sysUserInformation.getNickName();
        this.signature = sysUserInformation.getSignature();
        this.avatar = sysUserInformation.getAvatar();
        this.albums = albums;
        this.token = token;
    }
}
