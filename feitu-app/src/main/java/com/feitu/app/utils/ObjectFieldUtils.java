package com.feitu.app.utils;

import org.springframework.util.ObjectUtils;

import java.lang.reflect.Field;

/**
 * \* @author: Predator
 * \* Date: 2023/11/11 14:29
 * \* Description:
 * \ 判断对象属性不为null
 */
public class ObjectFieldUtils {

    /***
     *	\* @param c class
     *	\* @param o 判断对象
     *	\* @return boolean
     *  \* @Date 2023/11/11 14:36
     *  \* @Author Predator
     *  \* @Description
     *  \*  判断对象属性是否有一个不为null  true证明有属性不为null
     **/
    public static boolean ObjectField(Class c, Object o) {
        //获取属性对象
        Field[] declaredFields = c.getDeclaredFields();
        for (Field field : declaredFields) {
            //设置访问私有属性
            field.setAccessible(true);
            try {
                if (!ObjectUtils.isEmpty(field.get(o))) {
                    return true;
                }
            } catch (IllegalAccessException e) {
                throw new RuntimeException(e);
            }
        }
        return false;
    }
}
