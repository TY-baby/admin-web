package com.feitu.app.domain.dto;

import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.Data;

/**
 * \* @author: Predator
 * \* Date: 2023/12/18 11:41
 * \* Description:
 * \ 修改手机号   收参
 */
@Data
@JsonInclude()
public class ModifyMobilePhoneDto {
    /**
     * 手机号
     */
    private String phoneNumber;
    /**
     * 验证码
     */
    private String code;
    /**
     * 校验码
     */
    private String uuid;
}
