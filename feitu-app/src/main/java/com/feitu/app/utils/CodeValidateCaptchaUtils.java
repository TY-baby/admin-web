package com.feitu.app.utils;

import com.feitu.common.core.redis.RedisCache;
import com.feitu.common.exception.user.CaptchaException;
import com.feitu.common.exception.user.CaptchaExpireException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

/**
 * \* @author: Predator
 * \* Date: 2023/11/11 13:18
 * \* Description:
 * \  验证码验证
 */
@Component
public class CodeValidateCaptchaUtils {

    private static RedisCache redisCache;

    @Autowired
    public CodeValidateCaptchaUtils(RedisCache redisCache) {
        CodeValidateCaptchaUtils.redisCache = redisCache;
    }

    /**
     * 校验验证码
     *
     * @param username 用户名
     * @param code     验证码
     */
    public static void validateCaptcha(String username, String code,String constants) {
        String verifyKey = constants + username;
        //redis缓存
        String captcha = redisCache.getCacheObject(verifyKey);
        if (captcha == null) {
            throw new CaptchaExpireException();
        }

        //忽略大小写判断
        if (!code.equalsIgnoreCase(captcha)) {
            throw new CaptchaException();
        }

        redisCache.deleteObject(verifyKey);
    }
}
