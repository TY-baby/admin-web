package com.feitu.framework.web.service;

import com.feitu.common.constant.CacheConstants;
import com.feitu.common.constant.Constants;
import com.feitu.common.core.domain.entity.SysUserApp;
import com.feitu.common.core.redis.RedisCache;
import com.feitu.common.exception.user.UserPasswordNotMatchException;
import com.feitu.common.exception.user.UserPasswordRetryLimitExceedException;
import com.feitu.common.utils.MessageUtils;
import com.feitu.common.utils.SecurityUtils;
import com.feitu.framework.manager.AsyncManager;
import com.feitu.framework.manager.factory.AsyncFactory;
import com.feitu.framework.security.context.AuthenticationContextHolder;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Service;

import java.util.concurrent.TimeUnit;

/**
 * \* @author: Predator
 * \* Date: 2023/11/9 11:01
 * \* Description:
 * \ App端密码验证
 */
@Service
public class AppSysPasswordService {

    @Autowired
    private RedisCache redisCache;

    @Value(value = "${user.password.maxRetryCount}")
    private int maxRetryCount;

    @Value(value = "${user.password.lockTime}")
    private int lockTime;

    /**
     * 登录账户密码错误次数缓存键名
     *
     * @param username 用户名
     * @return 缓存键key
     */
    private String getCacheKey(String username)
    {
        return CacheConstants.PWD_ERR_CNT_KEY + username;
    }

    public void validate(SysUserApp sysUserApp)
    {
        //获取登录时插入的   认证对象
        Authentication appUsernamePasswordAuthenticationToken = AuthenticationContextHolder.getContext();
        String username = appUsernamePasswordAuthenticationToken.getName();
        String password = appUsernamePasswordAuthenticationToken.getCredentials().toString();

        //记录密码错误次数
        Integer retryCount = redisCache.getCacheObject(getCacheKey(username));

        if (retryCount == null)
        {
            retryCount = 0;
        }

        //密码错误达上线，限制登录
        if (retryCount >= Integer.valueOf(maxRetryCount).intValue())
        {
            AsyncManager.me().execute(AsyncFactory.recordLogininfor(username, Constants.LOGIN_FAIL,
                    MessageUtils.message("user.password.retry.limit.exceed", maxRetryCount, lockTime)));
            throw new UserPasswordRetryLimitExceedException(maxRetryCount, lockTime);
        }

        //密码匹配
        if (!matches(sysUserApp, password))
        {
            retryCount = retryCount + 1;
            AsyncManager.me().execute(AsyncFactory.recordLogininfor(username, Constants.LOGIN_FAIL,
                    MessageUtils.message("user.password.retry.limit.count", retryCount)));
            redisCache.setCacheObject(getCacheKey(username), retryCount, lockTime, TimeUnit.MINUTES);
            throw new UserPasswordNotMatchException();
        }
        else
        {
            clearLoginRecordCache(username);
        }
    }

    public boolean matches(SysUserApp sysUserApp, String rawPassword)
    {
        return SecurityUtils.matchesPassword(rawPassword, sysUserApp.getPassword());
    }

    /***
     *	\* @param loginName description
     *  \* @Date 2023/11/27 10:33
     *  \* @Author Predator
     *  \* @Description
     *  \* 登录成功后，清除用户错误密码次数记录
     **/
    public void clearLoginRecordCache(String loginName)
    {
        if (redisCache.hasKey(getCacheKey(loginName)))
        {
            redisCache.deleteObject(getCacheKey(loginName));
        }
    }
}
