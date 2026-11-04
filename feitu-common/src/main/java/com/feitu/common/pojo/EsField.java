package com.feitu.common.pojo;

import com.feitu.common.enums.FieldTypeEnum;
import lombok.Data;

/**
 *查询条件对象
 *@author LJ
 *@date 2023/11/2
 */
@Data
public class EsField {
    //字段对应操作功能
    private FieldTypeEnum fieldTypeEnum;
    //字段名称
    private String field;
    //字段对应的值
    private String value;
    public EsField(){

    }
    public EsField(String field ,String value , FieldTypeEnum fieldTypeEnum){
        this.value = value;
        this.field = field;
        this.fieldTypeEnum  = fieldTypeEnum;
    }

}
