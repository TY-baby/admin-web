package com.feitu.app.domain.dto;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.feitu.common.annotation.Excel;
import lombok.Data;

/**
 * 活动规则管理对象 feitu_rule
 *
 * @author feitu
 * @date 2023-10-20
 */
@Data
@JsonInclude() //序列化后为 无有效值的属性 也参与序列化
public class FeituRuleDto {

    /**
     * 规则名字
     */
    @Excel(name = "规则名字")
    private String name;

    /**
     * 规则内容
     */
    @Excel(name = "规则内容")
    private String content;

}
