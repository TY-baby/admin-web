package com.feitu.common.annotation;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
/**
 *
 *@author LJ
 *@date 2023/12/13
 */
@Target(ElementType.METHOD)
@Retention(RetentionPolicy.RUNTIME)
public @interface Param {

    String key();//请求参数key
    int min() default 0;//请求参数最小长度限制
    int max() default 0;//请求参数最大长度限制
    String name() default "";//请求参数名称
    boolean must() default true;//是否必须
    int length() default 0;
    boolean filter() default true;//是否需要xss验证
}
