package com.feitu.broadcast.Aspect;

import com.feitu.broadcast.annotation.CheckRoomRoleAnnotation;
import com.feitu.broadcast.domain.BroadcastRoleArrange;
import com.feitu.broadcast.service.IBroadcastRoleArrangeService;
import com.feitu.common.exception.base.BaseException;
import com.feitu.common.utils.SecurityUtils;
import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Pointcut;
import org.aspectj.lang.reflect.MethodSignature;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.List;

import static com.feitu.broadcast.constant.BaseConstans.ROLE_MESS_0;
import static com.feitu.broadcast.constant.BaseConstans.ROLE_MESS_2;
import static com.feitu.common.constant.NumberConstant.ZERO;
import static com.feitu.common.constant.NumberConstant.ZERO_STRING;

@Slf4j
@Aspect
@Component
public class CheckRoomRoleAspect {
    @Autowired
    private IBroadcastRoleArrangeService broadcastRoleArrangeService;

    @Pointcut("@annotation(com.feitu.broadcast.annotation.CheckRoomRoleAnnotation)")
    public void controllerMethods() {

    }

    @Around("controllerMethods()")
    public Object checkRoomRole(ProceedingJoinPoint joinPoint) throws Throwable {
        // 获取当前请求的接口注解
        MethodSignature signature = (MethodSignature) joinPoint.getSignature();
        Method method = signature.getMethod();
        CheckRoomRoleAnnotation myAnnotation = method.getAnnotation(CheckRoomRoleAnnotation.class);
        String value = myAnnotation.value();
        Object[] args = joinPoint.getArgs();
        if (args == null) throw new BaseException(ROLE_MESS_0);
        Long userId = SecurityUtils.getUserId();
        Long roomId = null;
        if (ZERO_STRING.equals(value)) {
            Object val = args[0];
            Field[] fields = val.getClass().getDeclaredFields();
            for (Field field : fields) {
                if (field.getName().equals("roomId")) {
                    field.setAccessible(true); // 设置可访问性
                    try {
                        roomId = (Long) field.get(val); // 获取roomId的值
                        break;
                    } catch (IllegalAccessException e) {
                        throw new BaseException(ROLE_MESS_0);
                    }
                }
            }
        } else roomId = (Long) args[Integer.valueOf(value)];
        if (roomId == null) throw new BaseException(ROLE_MESS_0);
        List<BroadcastRoleArrange> list = broadcastRoleArrangeService.checkUserIdForRoom(new BroadcastRoleArrange(roomId, userId));
        if (list == null && list.size()==ZERO) throw new BaseException(ROLE_MESS_2);
        /** 目标方法执行**/
        Object proceed = joinPoint.proceed(args);
        /** 获取目标方法的返回值**/
        return proceed;

    }


}
