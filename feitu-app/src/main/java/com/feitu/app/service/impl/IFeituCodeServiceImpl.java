package com.feitu.app.service.impl;

import com.feitu.app.constant.CodeCacheConstants;
import com.feitu.app.service.IFeituCodeService;
import com.feitu.app.utils.PreCheckUtils;
import com.feitu.app.utils.ali.ALSendCodeUtils;
import com.feitu.broadcast.service.IBroadcastMemberService;
import com.feitu.common.constant.Constants;
import com.feitu.common.core.redis.RedisCache;
import com.feitu.common.exception.base.BaseException;
import com.feitu.common.utils.MessageUtils;
import com.feitu.common.utils.SecurityUtils;
import com.feitu.framework.manager.AsyncManager;
import com.feitu.framework.manager.factory.AsyncFactory;
import com.feitu.system.service.FeituSysUserAppService;
import com.feitu.system.service.ISysUserService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.util.ObjectUtils;
import org.springframework.util.StringUtils;

import java.util.concurrent.ThreadLocalRandom;
import java.util.concurrent.TimeUnit;

/**
 * \* @author: Predator
 * \* Date: 2023/11/10 18:30
 * \* Description:
 * \
 */
@Service
@Slf4j
public class IFeituCodeServiceImpl implements IFeituCodeService {

    @Autowired
    private RedisCache redisCache;

    @Autowired
    private FeituSysUserAppService feituSysUserAppService;

    @Autowired
    private ISysUserService iSysUserService;

    @Autowired
    private IBroadcastMemberService iBroadcastMemberService;

    @Value("${code.flag}")
    private boolean flag;


    /***
     *	\* @param username 手机号
     *	\* @return com.feitu.common.core.domain.AjaxResult
     *  \* @Date 2023/10/13 12:54
     *  \* @Author Predator
     *  \* @Description
     *  \*  验证码登录，获取验证码
     **/
    @Override
    public boolean codeLoginCode(String username, String loginCodeKey) {
        //号码校验
        matchNumber(username);
        //发送验证码
        return verificationCode(username, loginCodeKey);
    }

    /***
     *	\* @param username 手机号
     *	\* @param constant 判断验证码功能标签
     *	\* @return boolean
     *  \* @Date 2023/11/19 11:41
     *  \* @Author Predator
     *  \* @Description
     *  \*  app端 修改密码 发送短信
     **/
    @Override
    public boolean appModifyVerificationCode(String username, String constant) {
        //号码校验
        matchNumber(username);

        //判断账号是否存在
        if (ObjectUtils.isEmpty(feituSysUserAppService.selectUserIdByUserName(username))) {
            throw new BaseException(MessageUtils.message("app.user.not"));
        } else {
            return verificationCode(username, constant);
        }

    }

    /***
     *	\* @param username 手机号
     *	\* @param constant 判断验证码功能标签
     *	\* @return boolean
     *  \* @Date 2023/11/19 11:41
     *  \* @Author Predator
     *  \* @Description
     *  \*  app端  注册  发送短信
     **/
    @Override
    public boolean appRegisterVerificationCode(String username, String constant) {
        //号码校验
        matchNumber(username);

        //判断账号是否存在
        if (ObjectUtils.isEmpty(feituSysUserAppService.selectUserIdByUserName(username))) {
            return verificationCode(username, constant);
        } else {
            throw new BaseException(MessageUtils.message("app.register.error"));
        }

    }

    /***
     *	\* @param username 手机号
     *	\* @param constant 判断验证码功能标签
     *	\* @return boolean
     *  \* @Date 2023/11/19 11:41
     *  \* @Author Predator
     *  \* @Description
     *  \*  后台发送短信判断账号是否已注册
     **/
    @Override
    public boolean backVerificationCode(String username, String constant) {
        //号码校验
        matchNumber(username);

        if (!ObjectUtils.isEmpty(iBroadcastMemberService.checkByUserId(
                feituSysUserAppService.selectUserIdByUserName(username)))) {
            throw new BaseException(MessageUtils.message("broad.register.error"));
        }

        //判断账号是否注册
        if (ObjectUtils.isEmpty(iSysUserService.selectUserIdByUserName(username))) {
            return verificationCode(username, constant);
        } else {
            throw new BaseException(MessageUtils.message("app.register.error"));
        }

    }

    /***
     *	\* @param username 手机号
     *	\* @param type 作用码
     *	\* @return com.feitu.common.core.domain.AjaxResult
     *  \* @Date 2023/11/22 17:29
     *  \* @Author Predator
     *  \* @Description
     *  \* 获取验证码
     **/
    @Override
    public boolean getCode(String username, Integer type) {
        matchNumberAndType(username, type);
        //redis验证码key组合
        String key = null;

        //分类修改 发送验证码验证
        switch (type) {
            case 1: //验证码登录，获取验证码
                key = CodeCacheConstants.LOGIN_CODE_KEY + username;
                break;

            case 2: //app端 修改密码 发送短信
                if (ObjectUtils.isEmpty(feituSysUserAppService.selectUserIdByUserName(username))) {
                    //判断用户不存在的情况
                    throw new BaseException(MessageUtils.message("app.user.not"));
                }
                key = CodeCacheConstants.APP_MODIFY_PASSWORD_CODE_KEY + username;
                break;

            case 3: // app端  注册  发送短信
                if (!ObjectUtils.isEmpty(feituSysUserAppService.selectUserIdByUserName(username))) {
                    //判断用户已经注册
                    throw new BaseException(MessageUtils.message("app.register.error"));
                }
                key = CodeCacheConstants.APP_REGISTER_CODE_KEY + username;
                break;

            case 4: //app端修改 手机号发送短信
                //验证是否是本机手机号
                if (!ObjectUtils.isEmpty(feituSysUserAppService.selectUserIdByUserName(username))) {
                    //判断手机号已绑定
                    throw new BaseException(MessageUtils.message("app.code.update.phoneNumber.error"));
                }
                key = CodeCacheConstants.APP_UPDATE_PHONE_NUMBER + username;
                break;

            case 10: //后台注册 发送短信
                if (!ObjectUtils.isEmpty(iSysUserService.selectUserIdByUserName(username))) {
                    //判断账号是否已注册
                    throw new BaseException(MessageUtils.message("app.register.error"));
                }
                //判断用户是否在公会
                if (!ObjectUtils.isEmpty(iBroadcastMemberService.checkByUserId(
                        feituSysUserAppService.selectUserIdByUserName(username)))) {
                    throw new BaseException(MessageUtils.message("broad.register.error"));
                }
                key = CodeCacheConstants.BACKGROUND_REGISTER_CODE_KEY + username;
                break;

            case 11: //后台登录
                if (ObjectUtils.isEmpty(iSysUserService.selectUserIdByUserName(username))) {
                    throw new BaseException(MessageUtils.message("back.login.error"));
                }
                key = CodeCacheConstants.CAPTCHA_CODE_KEY + username;
                break;
        }

        //判断是否存有效验证码未使用（防止多次点击）
        if (flag && StringUtils.isEmpty((String) redisCache.getCacheObject(key))) {
            //异步随机生成6位验证码
            String code = String.valueOf(ThreadLocalRandom.current().nextInt(100000, 1000000));
            //发送短信
            try {
                ALSendCodeUtils.sendCodeAli(username, code);
                //加入redis
                redisCache.setCacheObject(key, code, 300, TimeUnit.SECONDS);
            } catch (BaseException e) {
                log.info("短信发送失败原因：" + e.getMessage());
                throw new BaseException("验证码发送失败！");
            } catch (Exception e) {
                log.info(e.getMessage());
            }
        }

        if(!flag){
            redisCache.setCacheObject(key, "123456", 60, TimeUnit.SECONDS);
        }

        return true;
    }

    /***
     *	\* @param username 手机号
     *	\* @param constant 判断验证码功能标签
     *	\* @return boolean
     *  \* @Date 2023/11/11 10:11
     *  \* @Author Predator
     *  \* @Description
     *  \*  发送验证码
     **/
    public boolean verificationCode(String username, String constant) {
        String key = constant + username;

        //判断是否存有效验证码未使用（防止多次点击）
        if (flag && StringUtils.isEmpty((String) redisCache.getCacheObject(key))) {
            //异步随机生成6位验证码
            String code = String.valueOf(ThreadLocalRandom.current().nextInt(100000, 1000000));
            //发送短信
            try {
                ALSendCodeUtils.sendCodeAli(username, code);
                //加入redis
                redisCache.setCacheObject(key, code, 300, TimeUnit.SECONDS);
            } catch (BaseException e) {
                log.info("短信发送失败原因：" + e.getMessage());
                throw new BaseException("验证码发送失败！");
            } catch (Exception e) {
                log.info(e.getMessage());
            }
        }

        if(!flag){
            redisCache.setCacheObject(key, "123456", 60, TimeUnit.SECONDS);
        }
        return true;
    }

    /**
     * @return com.feitu.common.core.domain.AjaxResult
     * @Date 2024/1/3 17:31
     * @Author Predator
     * @Description 修改密码获取验证码
     **/
    @Override
    public boolean retrievePassword() {
        verificationCode(SecurityUtils.getUsername(),CodeCacheConstants.APP_MODIFY_PASSWORD_CODE_KEY);
        return true;
    }

    /***
     *	\* @param username 电话号码
     *  \* @Date 2023/11/19 11:43
     *  \* @Author Predator
     *  \* @Description
     *  \*  电话号码匹配规则
     **/
    public void matchNumber(String username) {
        username = username.trim();
        // 用户名电话号码不在指定范围内 错误
        if (PreCheckUtils.MobileNumberVerification(username)) {
            AsyncManager.me().execute(AsyncFactory.recordLogininfor(username,
                    Constants.LOGIN_FAIL, MessageUtils.message("app.phone.match")));
            throw new BaseException(MessageUtils.message("app.phone.match"));
        }
    }

    /***
     *	\* @param username 电话号码
     *  \* @Date 2023/11/19 11:43
     *  \* @Author Predator
     *  \* @Description
     *  \*  电话号码匹配规则
     **/
    public void matchNumberAndType(String username, Integer type) {
        username = username.trim();
        // 用户名电话号码不在指定范围内 错误
        if (PreCheckUtils.MobileNumberVerification(username)) {
            AsyncManager.me().execute(AsyncFactory.recordLogininfor(username, Constants.LOGIN_FAIL, MessageUtils.message("app.phone.match")));
            throw new BaseException(MessageUtils.message("app.phone.match"));
        }
        //判断不能为null类型
        if (ObjectUtils.isEmpty(type)) {
            AsyncManager.me().execute(AsyncFactory.recordLogininfor(type.toString(), Constants.LOGIN_FAIL, MessageUtils.message("app.code.type.match")));
            throw new BaseException(MessageUtils.message("app.error"));
        }
    }

}
