package com.feitu.common.annotation;

import org.apache.poi.sl.usermodel.TextRun;
import org.springframework.core.annotation.AliasFor;

import java.lang.annotation.*;
import java.text.DateFormat;

/**
 *
 *@author LJ
 *@date 2023/11/7
 */
@Target({ElementType.FIELD, ElementType.ANNOTATION_TYPE})
@Retention(RetentionPolicy.RUNTIME)
@Documented
public @interface MyField {

    //数据类型
    String type();
    //是否需要被索引
    boolean index() default true;
    //是否需要分词
    String analyzer() default "";
    //复制当前数据到另一个字段
    String copyTo()default "";
    boolean isId()default false;
}
