package com.feitu.app.aop;

import cn.hutool.core.text.CharSequenceUtil;
import cn.hutool.core.util.ObjectUtil;
import com.feitu.app.domain.dto.SysUserInformationDto;
import com.feitu.board.utils.RankingUtil;
import com.feitu.common.exception.base.BaseException;
import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Pointcut;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

/**
 * \* @author: Predator
 * \* Date: 2024/1/22 12:01
 * \* Description:
 * \ 更新排行榜
 */
@Aspect
@Component
@Slf4j
public class RankingSection {

    @Autowired
    private RankingUtil rankingUtil;

    @Pointcut("execution(public *  com.feitu.app.app.service.AppPersonalInformationService" +
            ".updatePersonalInformation(com.feitu.app.domain.dto.SysUserInformationDto))")
    public void updateOrUpdateUserWealth() {}


    /**
     * @param joinPoint description
     * @return java.lang.Object
     * @Date 2024/1/22 13:25
     * @Author Predator
     * @Description 环绕修改个人信息更新排行榜
     **/
    @Around("updateOrUpdateUserWealth()")
    public Object rankingAround(ProceedingJoinPoint joinPoint) {
        Object[] args = joinPoint.getArgs();
        SysUserInformationDto sysUserInformationDto = null;
        if (args[0] instanceof SysUserInformationDto) {  //appTokenService类参数拦截
            sysUserInformationDto = (SysUserInformationDto) args[0];
        }

        Object proceed = null;
        try {
            proceed = joinPoint.proceed(); //运行

            //再运行后 更新排行榜
            if (ObjectUtil.isNotEmpty(sysUserInformationDto) && (
                    CharSequenceUtil.isNotEmpty(sysUserInformationDto.getNickName()) ||
                            CharSequenceUtil.isNotEmpty(sysUserInformationDto.getAvatar()) ||
                            ObjectUtil.isNotEmpty(sysUserInformationDto.getSex())) &&
                    proceed instanceof Long) {
                System.out.println("运行updateOrUpdateUserWealth的id：" + proceed );
                //刷新
                rankingUtil.updateOrUpdateUserWealth((Long) proceed);
            }

        } catch (Throwable e) {
            //插入更新失败原因
            log.info("修改个人的信息，更新排行榜：" + e.getMessage());
            throw new BaseException(e.getMessage());
        }

        return proceed;
    }

}
