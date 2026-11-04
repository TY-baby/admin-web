package com.feitu.app.domain.dto;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.feitu.common.annotation.Excel;
import lombok.Data;

/**
 * 字典数据对象 sys_dict_data
 *
 * @author feitu
 * @date 2023-10-20
 */
@Data
@JsonInclude() //序列化后为 无有效值的属性 也参与序列化
public class FeituUserAgreementTypeDto
{

    /** 字典编码 */
    @Excel(name = "字典编码")
    private Long dictCode;

    /** 字典排序 */
    private Long dictSort;

    /** 协议类型名 */
    @Excel(name = "协议类型名")
    private String dictLabel;

    /** 存值 */
    private String dictValue;

    /** 字典类型 */
    private String dictType;

    /** 状态 */
    @Excel(name = "状态")
    private String status;
}
