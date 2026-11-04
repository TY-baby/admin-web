package com.feitu.common.core.domain.model;

import lombok.Data;

import java.io.Serializable;

/**
 * \* @author: Predator
 * \* Date: 2023/10/19 14:44
 * \* Description:
 * \ 第三方登录接受参数
 */
@Data
public class AppThirdLoginBody implements Serializable {

    private static final long serialVersionUID = 1L;
    /**
     * code
     */
    private String opEndId;

    /**
     * token
     */
    private String token;
}
