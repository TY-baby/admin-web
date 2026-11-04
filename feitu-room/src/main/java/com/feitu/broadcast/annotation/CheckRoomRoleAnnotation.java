package com.feitu.broadcast.annotation;

import java.lang.annotation.*;

/**
 * @author lj
 * 验证用户是否在当前房间有权限
 */
@Target(ElementType.METHOD)
@Retention(RetentionPolicy.RUNTIME)
@Documented
public  @interface  CheckRoomRoleAnnotation {
    String value() default "0";
}
