package com.feitu.app.domain.dto;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.feitu.common.annotation.Excel;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 用户等级对象 feitu_user_grade
 *
 * @author feitu
 * @date 2023-10-28
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
@JsonInclude() //序列化后为 无有效值的属性 也参与序列化
public class FeituUserGradeDto {

    /**
     * id
     */
    @Excel(name = "id")
    private Long id;

    /**
     * 等级类型
     */
    @Excel(name = "等级类型")
    private String type;

    /**
     * 等级名称
     */
    @Excel(name = "等级名称")
    private String name;

    /**
     * 等级数
     */
    @Excel(name = "等级数")
    private Long num;

    /**
     * 开始经验
     */
    @Excel(name = "开始经验")
    private Long startExperienceValue;

    /**
     * 结束经验
     */
    @Excel(name = "结束经验")
    private Long endExperienceValue;

    /**
     * 等级图标
     */
    @Excel(name = "等级图标")
    private String images;

    /**
     * 特权内容
     */
    @Excel(name = "特权内容")
    private String content;

    /**
     * 特权的描述
     */
    @Excel(name = "特权的描述")
    private String description;
}
