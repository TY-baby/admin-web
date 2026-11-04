package com.feitu.app.domain.dto;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.feitu.common.annotation.Excel;
import lombok.Data;

/**
 * 主页轮播图对象 feitu_rotation_chart
 *
 * @author feitu
 * @date 2023-10-18
 */
@Data
@JsonInclude() //序列化后为 无有效值的属性 也参与序列化
public class FeituRotationChartDto {
    /**
     * 图片访问地址
     */
    @Excel(name = "图片访问地址")
    private String url;

    /**
     * 图片地址
     */
    @Excel(name = "图片地址")
    private String imgurl;
}
