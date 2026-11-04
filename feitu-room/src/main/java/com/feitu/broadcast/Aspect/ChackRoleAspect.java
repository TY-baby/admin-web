package com.feitu.broadcast.Aspect;

import com.feitu.broadcast.annotation.ChackRoleAnnotation;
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

@Slf4j
@Aspect
@Component
public class ChackRoleAspect {
    @Pointcut("@annotation(com.feitu.broadcast.annotation.ChackRoleAnnotation)")
    public void controllerMethods() {
        // 切点定义，这里不需要实现任何逻辑
    }

    //向请求参数添加公会id
    @Around("controllerMethods()")
    public Object logControllerMethods(ProceedingJoinPoint joinPoint) throws Throwable {
        /** 获取目标对象名称**/
//        String name = joinPoint.getTarget().getClass().getName();
        /** 获取目标方法的方法名**/
//        String name1 = joinPoint.getSignature().getName();
        // 获取当前请求的接口注解
        MethodSignature signature = (MethodSignature) joinPoint.getSignature();
        Method method = signature.getMethod();
        ChackRoleAnnotation myAnnotation = method.getAnnotation(ChackRoleAnnotation.class);
        int value = myAnnotation.value();
        /** 判断是否拥有公会权限**/
        if (SecurityUtils.hasGuildRole(SUPER_GUILD)) {
            Object[] args = joinPoint.getArgs();
            Object val = args[0];
            Long guildId = SecurityUtils.getLoginUser().getUser().getGuildId();
            if (value == 0) {
                Field[] fields = val.getClass().getDeclaredFields();
                for (Field field : fields) {
                    if (field.getName().equals("guildId") && (guildId != null || guildId.longValue() != 0)) {
                        field.setAccessible(true); // 设置可访问性
                        field.set(val, guildId); // 写入新值
                        break;
                    }
                }
            }
            if (value != 0) {
                args[value]=guildId;
            }
            /** 目标方法执行**/
            Object proceed = joinPoint.proceed(args);
            /** 获取目标方法的返回值**/
            return proceed;
        }
        /** 判断是否拥所有权限**/
        return joinPoint.proceed();
//        if (SecurityUtils.hasRole(SUPER_ADMIN))  return joinPoint.proceed();
//        throw new BaseException(ASPECT_MESS_0);

    }

}
