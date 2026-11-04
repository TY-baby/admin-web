package com.feitu.app.aop;

import com.feitu.app.app.domain.dto.FeituRealAuthenticationDto;
import com.feitu.app.domain.SysUserInformationLog;
import com.feitu.app.domain.dto.ModifyMobilePhoneDto;
import com.feitu.app.service.SysUserInformationLogService;
import com.feitu.common.core.domain.entity.SysUserInformation;
import com.feitu.system.domain.vo.InformationMQ;
import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Pointcut;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

/**
 * \* @author: Predator
 * \* Date: 2023/12/25 10:10
 * \* Description:
 * \ aop个人信息日志 程序
 */
@Aspect
@Component
@Slf4j
public class InformationSection {

    @Autowired
    private SysUserInformationLogService sysUserInformationLogService;

    /**
     * @Date 2023/12/25 10:21
     * @Author Predator
     * @Description 修改个人信息切点
     **/
    @Pointcut("execution(* com.feitu.system.service.impl.SysUserInformationServiceImpl.updatePersonalInformation(" +
            "com.feitu.common.core.domain.entity.SysUserInformation))")
    public void updatePersonalInformation() {
    }

    /**
     * @Date 2023/12/25 10:21
     * @Author Predator
     * @Description 修改个人信息切点
     **/
//    @Pointcut("execution(* com.feitu.system.service.impl.SysUserInformationServiceImpl.mqUpdateById(" +
//            "com.feitu.system.domain.vo.InformationMQ))")
//    public void mqUpdateById() {
//    }

    /**
     * @Date 2023/12/25 11:32
     * @Author Predator
     * @Description 修改手机号切点
     **/
    @Pointcut("execution(* com.feitu.app.app.service.impl.AppPersonalInformationServiceImpl.updatePhoneNumber(" +
            "com.feitu.app.domain.dto.ModifyMobilePhoneDto))")
    public void updatePhoneNumber() {
    }

    /**
     * @Date 2023/12/25 18:13
     * @Author Predator
     * @Description 删除图片切点
     **/
    @Pointcut("execution(* com.feitu.app.app.service.impl.AppPersonalInformationServiceImpl.deleteAlbum(java.lang.String))")
    public void deleteAlbum() {
    }

    /**
     * @param joinPoint description
     * @return java.lang.Object
     * @Date 2023/12/25 10:36
     * @Author Predator
     * @Description 修改个人信息切面(mq异步[ || mqUpdateById() ]) 修改手机号 删除相册
     **/
    @Around("updatePersonalInformation() || updatePhoneNumber() || deleteAlbum()")
    public Object doAroundInfo(ProceedingJoinPoint joinPoint) {
        SysUserInformationLog sysUserInformationLog = new SysUserInformationLog();
        Object[] args = joinPoint.getArgs();

        if (args[0] instanceof SysUserInformation) { //判断用户修改信息
            log.info("进入SysUserInformation");
            SysUserInformation sysUserInformation = (SysUserInformation) args[0];
            sysUserInformationLog = new SysUserInformationLog(sysUserInformation);

//        } else if (args[0] instanceof InformationMQ) { //mq修改信息
//            log.info("进入InformationMQ");
//            InformationMQ informationMQ = (InformationMQ) args[0];
//            sysUserInformationLog = new SysUserInformationLog(informationMQ);

        } else if (args[0] instanceof ModifyMobilePhoneDto) { //修改手机号记录
            log.info("进入ModifyMobilePhoneDto");
            ModifyMobilePhoneDto modifyMobilePhoneDto = (ModifyMobilePhoneDto) args[0];
            sysUserInformationLog = new SysUserInformationLog(modifyMobilePhoneDto);

        } else if (args[0] instanceof String) { //修改相册记录
            String album = (String) args[0];
            //删除的图片
            sysUserInformationLog = new SysUserInformationLog(album);
        }

        Object proceed = null;
        try {
            proceed = joinPoint.proceed();
        } catch (Throwable e) {
            //插入更新失败原因
            sysUserInformationLog.setDelFlag("1");
            sysUserInformationLog.setReason(e.getMessage());
        } finally {
            log.info("退出doAroundUpdatePersonalInformation");
            sysUserInformationLogService.saveLog(sysUserInformationLog);
        }
        return proceed;
    }


    /**
     * @Date 2023/12/25 18:22
     * @Author Predator
     * @Description 实名认证切点
     **/
    @Pointcut("execution(* com.feitu.app.app.service.impl.FeituRealAuthenticationServiceImpl.getDescribeFaceVerify(" +
            "java.lang.String))")
    public void getDescribeFaceVerify() {
    }

    /**
     * @param joinPoint description
     * @return java.lang.Object
     * @Date 2023/12/25 10:36
     * @Author Predator
     * @Description 修改个人信息切面(mq异步) 修改手机号 认证修改切面 删除相册
     **/
    @Around("getDescribeFaceVerify()")
    public Object doAroundDescribeFaceVerify(ProceedingJoinPoint joinPoint) {
        SysUserInformationLog sysUserInformationLog = new SysUserInformationLog();
        Object proceed = null;
        try {
            proceed = joinPoint.proceed();

            if (proceed instanceof FeituRealAuthenticationDto) { //实名认证修改记录
                log.info("进入getDescribeFaceVerify");
                FeituRealAuthenticationDto feituRealAuthenticationDto = (FeituRealAuthenticationDto) proceed;
                sysUserInformationLog = new SysUserInformationLog(feituRealAuthenticationDto);
            }

        } catch (Throwable e) {
            //插入更新失败原因
            sysUserInformationLog.setDelFlag("1");
            sysUserInformationLog.setReason(e.getMessage());
        } finally {
            log.info("退出doAroundDescribeFaceVerify");
            sysUserInformationLogService.saveLog(sysUserInformationLog);
        }
        return proceed;
    }
}
