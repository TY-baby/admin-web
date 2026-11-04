package com.feitu.common.exception;

import com.baomidou.mybatisplus.core.toolkit.CollectionUtils;
import com.baomidou.mybatisplus.core.toolkit.ObjectUtils;
import com.feitu.common.exception.base.BaseException;
import org.apache.commons.collections4.MapUtils;

import java.util.Collection;
import java.util.Map;

public class RestAssert {

    public static void fail(String message) {
        throw new BaseException(message);
    }

    public static void fail(boolean condition, String message) {
        if (condition) {
            fail(message);
        }
    }

    public static void isEmpty(Object[] o, String message) {
        if (ObjectUtils.isNotEmpty(o)) {
            fail(message);
        }
    }

    public static void isEmpty(Collection<?> collection, String message) {
        if (CollectionUtils.isNotEmpty(collection)) {
            fail(message);
        }
    }

    public static void isEmpty(Map<?, ?> map, String message) {
        if (MapUtils.isNotEmpty(map)) {
            fail(message);
        }

    }

    public static void notEmpty(Object[] o, String message) {
        if (ObjectUtils.isEmpty(o)) {
            fail(message);
        }
    }

    public static void notEmpty(Collection<?> collection, String message) {
        if (CollectionUtils.isEmpty(collection)) {
            fail(message);
        }
    }

    public static void notEmpty(Map<?, ?> map, String message) {
        if (MapUtils.isEmpty(map)) {
            fail(message);
        }

    }

    public static void isNull(Object o, String message) {
        if (ObjectUtils.isNotNull(o)) {
            fail(message);
        }
    }

    public static void nonNull(Object o, String message) {
        if (ObjectUtils.isNull(o)) {
            fail(message);
        }
    }


}
