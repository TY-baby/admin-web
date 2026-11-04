package com.feitu.app.domain.dto;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.feitu.common.annotation.Excel;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 等级类型对象 feitu_grade_type
 *
 * @author feitu
 * @date 2023-10-28
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
@JsonInclude() //序列化后为 无有效值的属性 也参与序列化
public class FeituGradeTypeDto {


    /**
     * id
     */
    @Excel(name = "id")
    private Long id;

    /**
     * 名称
     */
    @Excel(name = "名称")
    private String name;

    /**
     * 介绍
     */
    @Excel(name = "介绍")
    private String introduce;


}
