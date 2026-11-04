package com.feitu.common.utils;

import com.alibaba.fastjson2.JSONObject;

import javax.servlet.http.HttpServletResponse;
import java.io.PrintWriter;

/**
 * @Description 拦截器不通过时直接返回JSON
 * @Author Mr.Li
 * @Date 2021/1/29 0029 15:23
 */
public class ReturnJsonUtil {

    public static void returnJson(HttpServletResponse response,int code, String message) {
        response.setCharacterEncoding("UTF-8");
        response.setContentType("application/json; charset=utf-8");

        JSONObject jsonObject = new JSONObject();
        jsonObject.put("code", code);
        jsonObject.put("message", message);
        jsonObject.put("data", null);

        PrintWriter printWriter = null;
        try {
            printWriter = response.getWriter();
            printWriter.write(jsonObject.toJSONString());
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            if (printWriter != null) printWriter.close();
        }
    }

}
