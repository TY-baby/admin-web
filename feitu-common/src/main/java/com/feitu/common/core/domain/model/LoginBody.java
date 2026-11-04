package com.feitu.common.core.domain.model;

import java.io.Serializable;

/**
 * 用户登录对象
 *
 * @author feitu
 */
public class LoginBody implements Serializable {
    private static final long serialVersionUID = 1L;
    /**
     * 用户名
     */
    private String username;

    /**
     * 用户密码
     */
    private String password;

    /**
     * 验证码
     */
    private String code;

    /**
     * 唯一标识
     */
    private String uuid;
    /**
     * 记住我
     */
    private Boolean rememberMeNew;


    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getUuid() {
        return uuid;
    }

    public void setUuid(String uuid) {
        this.uuid = uuid;
    }

    public Boolean getRememberMeNew() {
        return rememberMeNew;
    }

    public void setRememberMeNew(Boolean rememberMeNew) {
        this.rememberMeNew = rememberMeNew;
    }
}
