package com.feitu.common.Aspect;

import com.feitu.common.utils.SecurityUtils;
import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Pointcut;
import org.aspectj.lang.reflect.MethodSignature;
import org.springframework.stereotype.Component;

import java.lang.reflect.Field;
import java.lang.reflect.Method;

import static com.feitu.common.constant.Constants.SUPER_GUILD;
import static com.feitu.common.constant.RedisKeyConstant.SERIAL_REQUEST;

@Slf4j
@Aspect
@Component
public class RedisKeyAspect {
    @Pointcut("@annotation(com.feitu.common.annotation.RedisKeyAnnotation)")
    public void controllerMethods() {
        // 切点定义，这里不需要实现任何逻辑
    }

    //向请求参数添加公会id
    @Around("controllerMethods()")
    public Object logControllerMethods(ProceedingJoinPoint joinPoint) throws Throwable {
//        String label=SERIAL_REQUEST.toString();
        Object result = joinPoint.proceed();
//        SERIAL_REQUEST.delete(label.length(),SERIAL_REQUEST.length());
        return result;
    }

}
