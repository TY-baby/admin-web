package com.feitu.app.aop;

import cn.hutool.core.util.ObjectUtil;
import com.feitu.common.core.domain.entity.SysUserInformation;
import com.feitu.common.core.domain.model.LoginUser;
import com.feitu.common.utils.jigou.zim.ZimWebClientUtils;
import com.feitu.common.utils.jigou.zim.dto.param.modifyuserinfo.ModifyUserInfo;
import com.feitu.system.service.SysUserInformationService;
import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Pointcut;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

/**
 * \* @author: Predator
 * \* Date: 2024/1/19 13:29
 * \* Description:
 * \ 修改换个人信息
 */
@Aspect
@Component
@Slf4j
public class InformationZimModifySection {

    @Autowired
    private SysUserInformationService sysUserInformationService;

    //appTokenService 刷新
    @Pointcut("execution(* com.feitu.framework.web.service.AppTokenService.refreshToken(" +
            "com.feitu.common.core.domain.model.LoginUser))")
    public void appTokenServiceRefreshToken() {
    }

    /**
     * @param joinPoint 切点对象
     * @return java.lang.Object
     * @Date 2024/1/19 13:36
     * @Author Predator
     * @Description 环绕向zim修改信息
     **/
//    @Around("appTokenServiceRefreshToken()")
    public Object modifyAroundInfo(ProceedingJoinPoint joinPoint) {
        Object[] args = joinPoint.getArgs();
        Long userId = null;

        if (args[0] instanceof LoginUser) {  //appTokenService类参数拦截
            LoginUser loginUser = (LoginUser) args[0];
            userId = loginUser.getUserId();
        }

        Object proceed = null;
        try {
            proceed = joinPoint.proceed(); //运行
        } catch (Throwable e) {
            //插入更新失败原因
            log.info("aop刷新zim修改失败：" + e.getMessage());
        } finally {
            log.info("退出modifyAroundInfo");
            SysUserInformation sysUserInformation = null;
            if (ObjectUtil.isNotEmpty(userId) &&
                    ObjectUtil.isNotEmpty(sysUserInformation = sysUserInformationService.getById(userId))) {

                    ZimWebClientUtils.modifyInfoOne(new ModifyUserInfo(sysUserInformation.getNickName()
                            , sysUserInformation.getAvatar(), sysUserInformation));
            } else {
                log.info("userId对象 " + userId + " / " + sysUserInformation + " 为空 zim信息 修改操作失败");
            }

        }
        return proceed;

    }

}
