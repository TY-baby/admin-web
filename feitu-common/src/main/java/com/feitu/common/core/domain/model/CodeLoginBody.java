package com.feitu.common.core.domain.model;

import lombok.Data;

import java.io.Serializable;

/**
 * \* @author: Predator
 * \* Date: 2023/12/5 13:12
 * \* Description:
 * \ 后台验证码登录实体类
 */
@Data
public class CodeLoginBody implements Serializable {

    private static final long serialVersionUID = 1L;
    /**
     * 用户名
     */
    private String username;

    /**
     * 用户密码
     */
    private String code;

    /**
     * 验证码
     */
    private String imgCode;

    /**
     * 唯一标识
     */
    private String uuid;

}
