package com.feitu.app.domain.dto;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.feitu.common.annotation.Excel;
import lombok.Data;

/**
 * 违规类型对象 feitu_violation_type
 *
 * @author feitu
 * @date 2023-10-21
 */
@Data
@JsonInclude() //序列化后为 无有效值的属性 也参与序列化
public class FeituViolationTypeDto {
    /**
     * id
     */
    @Excel(name = "id")
    private Integer id;

    /**
     * 违规类型名
     */
    @Excel(name = "违规类型名")
    private String violationType;
}
