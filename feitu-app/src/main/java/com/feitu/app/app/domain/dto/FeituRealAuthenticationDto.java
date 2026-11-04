package com.feitu.app.app.domain.dto;

import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * \* @author: Predator
 * \* Date: 2023/11/10 16:51
 * \* Description:
 * \ 实名认证返回参数
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
public class FeituRealAuthenticationDto {
    /**
     * id
     */
    private Long id;

    /**
     * 姓名
     */
    @JsonInclude()
    private String name;

    /**
     * 身份证号码
     */
    @JsonInclude()
    private String IdNo;

    /**
     * 正面
     */
    @JsonInclude()
    private String faceUrl;

    /**
     * 反面
     */
    @JsonInclude()
    private String backUrl;

    /**
     * 状态
     */
    @JsonInclude()
    private String status;
//
//    /**
//     * 逻辑删除
//     */
//    private String delFlag;
}
