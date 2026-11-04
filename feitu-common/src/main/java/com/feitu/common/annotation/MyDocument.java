package com.feitu.common.annotation;



import java.lang.annotation.*;
/**
 *自定义 es Document
 *@author LJ
 *@date 2023/11/25
 */
@Target(ElementType.TYPE)
@Retention(RetentionPolicy.RUNTIME)
@Documented
public @interface MyDocument {
    String indexName();
}
