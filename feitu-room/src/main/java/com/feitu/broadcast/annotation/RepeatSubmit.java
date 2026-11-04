package com.feitu.broadcast.annotation;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
/**
 *防止重复提交
 *@author LJ
 *@date 2023/11/24
 */
@Target({ElementType.ANNOTATION_TYPE, ElementType.FIELD, ElementType.METHOD, ElementType.PARAMETER, ElementType.TYPE})
@Retention(RetentionPolicy.RUNTIME)
public  @interface RepeatSubmit {
        /**
         * 默认的间隔时间(ms)，小于此时间视为重复提交
         */
        int timeout() default 2000;
}
