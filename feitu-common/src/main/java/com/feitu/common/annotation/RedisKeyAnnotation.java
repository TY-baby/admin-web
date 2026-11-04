package com.feitu.common.annotation;

import java.lang.annotation.*;
/**
 *处理redis的键
 *@author LJ
 *@date 2023/11/7
 */

@Target(ElementType.METHOD)
@Retention(RetentionPolicy.RUNTIME)
@Documented
public @interface RedisKeyAnnotation {
}
