package com.feitu.app.domain.dto;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.feitu.common.annotation.Excel;
import lombok.Data;

/**
 * 用户协议对象 feitu_user_agreement
 *
 * @author feitu
 * @date 2023-10-20
 */
@Data
@JsonInclude() //序列化后为 无有效值的属性 也参与序列化
public class FeituUserAgreementDto {

    /** 协议类型 */
    private String agreementType;

    /**
     * 协议名字
     */
    @Excel(name = "协议名字")
    private String name;

    /**
     * 协议内容
     */
    private String content;

}
