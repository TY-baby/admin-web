package com.feitu.common.convert;


import com.alibaba.fastjson2.JSON;
import com.feitu.common.exception.base.BaseException;
import jodd.bean.BeanCopy;

import java.io.Serializable;

public class BaseConvert implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 获取自动转换后的JavaBean对象
     *
     * @param clazz 转换对象类
     * @param <T>   转换对象
     * @return 转换后的对象
     */
    public <T> T convert(Class<T> clazz) {
        try {
            T t = clazz.newInstance();
            BeanCopy.beans(this, t).copy();
            return t;
        } catch (Exception e) {
            throw new BaseException("转换对象失败:" + e.getMessage());
        }
    }

    /**
     * 转为 JSON 字符串
     *
     * @return 转换后的 JSON 格式的数据
     */
    public String toJson() {
        return JSON.toJSONString(this);
    }
}


