package com.feitu.common.annotation;

import java.lang.annotation.*;
/**
 *
 *@author LJ
 *@date 2023/12/5
 */
@Target({ElementType.FIELD, ElementType.ANNOTATION_TYPE})
@Retention(RetentionPolicy.RUNTIME)
@Documented
public @interface MyId {
    String value() default "";
}
