package com.feitu.framework.interceptor;

import cn.hutool.http.HtmlUtil;
import com.feitu.common.annotation.Param;
import com.feitu.common.annotation.ParamCheck;
import com.feitu.common.enums.ResponseCodeEnum;
import com.feitu.common.utils.ReturnJsonUtil;
import org.springframework.stereotype.Repository;
import org.springframework.web.method.HandlerMethod;
import org.springframework.web.servlet.ModelAndView;
import org.springframework.web.servlet.handler.HandlerInterceptorAdapter;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

/**
 *
 *@author LJ
 *@date 2023/12/13
 */
@Repository
public class ParamCheckInterceptor extends HandlerInterceptorAdapter {

    /**
     * @Description 方法执行之前检查参数是否为空
     * @Param: [request, response, handler]
     * @Return: boolean
     */
    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) {

        if (handler instanceof HandlerMethod) {

            HandlerMethod handlerMethod = (HandlerMethod) handler;
            ParamCheck paramCheck = handlerMethod.getMethodAnnotation(ParamCheck.class);

            if (paramCheck != null) {
                for (Param requestParam : paramCheck.value()) {
                    String value = request.getParameter(requestParam.key());
                    boolean isNull = value == null || value.trim().isEmpty() || value.trim().equals("null");

                    if (isNull && requestParam.must()) {
                        ReturnJsonUtil.returnJson(response, ResponseCodeEnum.PARAMTER_NULL.getCode(),
                                requestParam.name() + "不存在或不能为空");
                        return false;
                    }
                    if (!isNull) {
                        if (value.trim().equals("undefined")) {
                            ReturnJsonUtil.returnJson(response, ResponseCodeEnum.PARAMTER_NULL.getCode(),
                                    requestParam.name() + "为undefined！");
                            return false;
                        }
                        //xss校验
                        String realParam = HtmlUtil.filter(value);
                        if (requestParam.filter() && !realParam.equals(value)) {
                            ReturnJsonUtil.returnJson(response, ResponseCodeEnum.ILLEGAL_CHARACTER.getCode(),
                                    ResponseCodeEnum.ILLEGAL_CHARACTER.getName());
                            return false;
                        }

                        if (requestParam.length() != 0 && requestParam.length() != value.length()) {
                            ReturnJsonUtil.returnJson(response, ResponseCodeEnum.PARAMTER_NULL.getCode(),
                                    requestParam.name() + "长度为" + requestParam.length() + "个字符");
                            return false;
                        } else if (requestParam.min() != 0 && requestParam.max() == 0 && value.length() < requestParam.min()) {
                            ReturnJsonUtil.returnJson(response, ResponseCodeEnum.PARAMTER_NULL.getCode(),
                                    requestParam.name() + "最低长度为" + requestParam.min() + "个字符以内");
                            return false;
                        } else if (requestParam.max() != 0 && requestParam.min() == 0 && value.length() > requestParam.max()) {
                            ReturnJsonUtil.returnJson(response, ResponseCodeEnum.PARAMTER_NULL.getCode(),
                                    requestParam.name() + "最大长度为" + requestParam.min() + "个字符以内");
                            return false;
                        } else if (requestParam.min() != 0 && requestParam.max() != 0 &&
                                (value.length() < requestParam.min() || value.length() > requestParam.max())) {
                            ReturnJsonUtil.returnJson(response, ResponseCodeEnum.PARAMTER_NULL.getCode(),
                                    requestParam.name() + "长度为" + requestParam.min() + " ~ "
                                            + requestParam.max() + "个字符以内");
                            return false;
                        }
                    } else {
                        //去除空格
                        if (value != null) request.setAttribute(requestParam.key(), value.trim());
                    }
                }
            }
        }

        return true;
    }

    @Override
    public void postHandle(HttpServletRequest request, HttpServletResponse response, Object handler, ModelAndView modelAndView) throws Exception {

    }

    @Override
    public void afterCompletion(HttpServletRequest request, HttpServletResponse response, Object handler, Exception ex) throws Exception {

    }
}
