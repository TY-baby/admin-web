package com.feitu.common.exception;


import com.feitu.common.utils.StringUtils;
import com.feitu.common.exception.ResponseCode;

import java.util.Collection;
import java.util.Objects;

/**
 * 断言 抛异常
 * 很多地方做了非空校验或者字符串是否相等校验后，都要去手动抛异常，非常麻烦，所以我们可以抽取断言工具统一做一些校验，然后抛异常。
 */
public class MiaoYuAssert {


    public static void isZero(int i, ResponseCode message){
        if(i ==0){
            throw new BusinessException(message);
        }
    }

    public static void isBoolean(Boolean bool,ResponseCode message){
        if(bool){
            throw new BusinessException(message);
        }
    }

    public static void updateSuccess(int i,ResponseCode message){
        if (i !=1){
            throw new BusinessException(message);
        }
    }
    /**
     *字符串不为空
     * @param str
     * @param message
     */
    public static void isBlank(String str, ResponseCode message){

        if(StringUtils.isNotBlank(str)){
            throw new BusinessException(message);
        }

    }

    /**
     * 字符串为空
     * @param str
     * @param message
     */
    public static void isNotBlank(String str,ResponseCode message){
//        if(str.equals("") || str.length()==0){
//            throw new BusinessException(message);
//        }
        if(StringUtils.isBlank(str)){
            throw new BusinessException(message);
        }

    }

    /**
     * 对象为空
     * @param o
     * @param message
     */
    public static void isNull(Object o,ResponseCode message){
        if(Objects.nonNull(o)){
            throw new BusinessException(message);
        }
    }

    /**
     * 对象不为空
     * @param o
     * @param message
     */
    public static void isNotNull(Object o,ResponseCode message){
        if(Objects.isNull(o)){
            System.out.println(message);
            throw new BusinessException(message);
        }
    }

    /**
     * 集合为空
     * @param collection
     * @param message
     */
    public static void isNull(Collection collection, ResponseCode message){
        if(collection != null && collection.size() > 0){
            throw new BusinessException(message);
        }
    }
    /**
     * 集合不为空
     * @param collection
     * @param message
     */
    public static void isNotNull(Collection collection, ResponseCode message){
        if(collection == null || collection.size() == 0){
            throw new BusinessException(message);
        }
    }

    /**
     * 字符串不相等
     * @param str1
     * @param str2
     * @param message
     */
    public static void isEq(String str1,String str2,ResponseCode message){
        if(!str1.equals(str2)){
            throw new BusinessException(message);
        }
    }

    public static void isEqIgnoreCase(String str1,String str2,ResponseCode code) {
        if(!str1.equalsIgnoreCase(str2)){
            throw new BusinessException(code);
        }
    }

    public static void insufficient(int i, ResponseCode code) {
        if(i<0){
            throw new BusinessException(code);
        }

    }
}
