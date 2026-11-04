package com.feitu.app.utils;

import cn.hutool.core.text.CharSequenceUtil;
import com.feitu.common.constant.Constants;
import com.feitu.common.core.domain.entity.SysUserInformation;
import com.feitu.common.core.domain.model.LoginUser;
import com.feitu.common.core.redis.RedisCache;
import com.feitu.framework.web.service.AppTokenService;
import com.feitu.system.service.SysUserInformationService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

/**
 * \* @author: Predator
 * \* Date: 2023/11/28 17:36
 * \* Description:
 * \ 根据id刷新token
 */
@Slf4j
@Component
public class AppRefreshTokenUtils {

    @Autowired
    private SysUserInformationService sysUserInformationService;

    @Autowired
    private RedisCache redisCache;

    @Autowired
    private AppTokenService appTokenService;


    /***
     *	\* @param userId 刷新token的id
     *  \* @Date 2023/11/28 17:30
     *  \* @Author Predator
     *  \* @Description
     *  \*  根据id刷新token
     **/
    public void refreshToken(Long userId) {
        SysUserInformation byId = sysUserInformationService.getById(userId);
        String token = redisCache.getCacheObject(Constants.APP_LOGIN_USERID_KEY + userId);
        //判断是否存在token
        if (CharSequenceUtil.isNotEmpty(token)) {
            LoginUser loginUser = redisCache.getCacheObject(token);
            loginUser.getSysUserApp().setSysUserInformation(byId);
            appTokenService.refreshToken(loginUser);
        } else {
            log.info("用户：" + userId + "-(用户不在线)token不用刷新！");
        }
    }

    /**
     * @param userId 用户id
     * @Date 2024/3/6 10:48
     * @Author Predator
     * @Description 删除redis
     **/
    public void delToken(Long userId) {
        String key = Constants.APP_LOGIN_USERID_KEY + userId;
        String token = redisCache.getCacheObject(key);
        //判断是否存在token
        redisCache.deleteObject(token);
        redisCache.deleteObject(key);
    }
}
