package com.feitu.broadcast.utils;

import com.feitu.common.enums.RealAuthStatus;

import java.util.HashMap;
import java.util.Map;

public class ParamUtiles {
    public static Map<String, Object> getParam(String code,Object mag){
        Map<String, Object> map = new HashMap<>();
        map.put("code", code);
        map.put("mag", mag);
        return map;
    }
}
