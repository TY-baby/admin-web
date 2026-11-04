package com.feitu.broadcast.annotation;

import java.lang.annotation.*;

/**
 * @author lj
 * 自动封装公会id参数（0封装成到对象，1封装到第一个参数，2封装到第二个参数以此类推）
 */
@Target(ElementType.METHOD)
@Retention(RetentionPolicy.RUNTIME)
@Documented
public  @interface ChackRoleAnnotation {
    public int value() default 0;
}
