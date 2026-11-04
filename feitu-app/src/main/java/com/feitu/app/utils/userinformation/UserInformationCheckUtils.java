package com.feitu.app.utils.userinformation;

import com.feitu.app.constant.CodeCacheConstants;
import com.feitu.app.constant.UserCacheConstants;
import com.feitu.app.domain.dto.ModifyMobilePhoneDto;
import com.feitu.app.utils.CodeValidateCaptchaUtils;
import com.feitu.common.core.redis.RedisCache;
import com.feitu.common.exception.user.UpdatePhoneNumberException;
import com.feitu.common.utils.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

/**
 * \* @author: Predator
 * \* Date: 2023/12/18 11:52
 * \* Description:
 * \ 用户个人信息校验工具类
 */
@Component
public class UserInformationCheckUtils {

    private static RedisCache redisCache;

    @Autowired
    public UserInformationCheckUtils(RedisCache redisCache) {
        UserInformationCheckUtils.redisCache = redisCache;
    }

    /**
     * 校验验证码
     *
     * @param oldUserName          旧手机号
     * @param modifyMobilePhoneDto 新手机号验证码  和uuid
     */
    public static void validateCaptcha(String oldUserName, ModifyMobilePhoneDto modifyMobilePhoneDto) {

        //校验用户uuid
        String key = UserCacheConstants.VERIFY_AND_MODIFY_MOBILE_PHONE + oldUserName;
        //获取uuid
        String uuidCache = redisCache.getCacheObject(key);
        //判断uuid
        if (StringUtils.isEmpty(uuidCache) || !uuidCache.equalsIgnoreCase(modifyMobilePhoneDto.getUuid())) {
            throw new UpdatePhoneNumberException("修改异常！");
        }

        //校验验证码
        CodeValidateCaptchaUtils.validateCaptcha(modifyMobilePhoneDto.getPhoneNumber(),
                modifyMobilePhoneDto.getCode(), CodeCacheConstants.APP_UPDATE_PHONE_NUMBER);
    }

}
