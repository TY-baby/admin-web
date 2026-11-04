package com.feitu.app.utils;

import com.feitu.common.constant.Constants;
import com.feitu.common.exception.user.UserNotExistsException;
import com.feitu.common.exception.user.UserPasswordNotMatchException;
import com.feitu.common.utils.MessageUtils;
import com.feitu.common.utils.StringUtils;
import com.feitu.framework.manager.AsyncManager;
import com.feitu.framework.manager.factory.AsyncFactory;

import java.util.regex.Pattern;

/**
 * \* @author: Predator
 * \* Date: 2023/11/9 13:40
 * \* Description:
 * \ 用户账号密码校验工具类
 */

public class PreCheckUtils {
    /**
     * 登录前置校验 账号密码不为空、账号为手机号，密码长度
     *
     * @param username 用户名
     * @param password 用户密码
     */
    public static void loginPreCheck(String username, String password) {
        // 用户名或密码为空 错误
        if (StringUtils.isEmpty(username) || StringUtils.isEmpty(password)) {
            AsyncManager.me().execute(AsyncFactory.recordLogininfor(username, Constants.LOGIN_FAIL, MessageUtils.message("not.null")));
            throw new UserNotExistsException();
        }

//        if (password.length() < UserConstants.PASSWORD_MIN_LENGTH
//                || password.length() > UserConstants.PASSWORD_MAX_LENGTH) {
//            AsyncManager.me().execute(AsyncFactory.recordLogininfor(username, Constants.LOGIN_FAIL, MessageUtils.message("user.password.not.match")));
//            throw new UserPasswordNotMatchException();
//        }
        // 手机号校验 错误
//        if (!Pattern.matches("^1[3-9]\\d{9}$", username)) {
//            AsyncManager.me().execute(AsyncFactory.recordLogininfor(username, Constants.LOGIN_FAIL, MessageUtils.message("user.password.not.match")));
//            throw new UserPasswordNotMatchException();
//        }
    }

    /***
     *	\* @param username 手机号
     *	\* @return java.lang.String
     *  \* @Date 2023/10/13 13:23
     *  \* @Author Predator
     *  \* @Description
     *  \* 验证手机号是否 不正确
     **/
    public static boolean MobileNumberVerification(String username) {
//        return !Pattern.matches("^1[3-9]\\d{9}$", username);
        return false;
    }

}

