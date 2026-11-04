package com.feitu.app.domain.dto;

import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.Data;

/**
 * 主页分类对象 feitu_classification
 *
 * @author feitu
 * @date 2023-10-16
 */
@Data
@JsonInclude() //序列化后为 无有效值的属性 也参与序列化
public class FeituClassificationDto {
    /**
     * id号
     */
    private Long id;

    /**
     * 分类名字
     */
    private String name;

}
