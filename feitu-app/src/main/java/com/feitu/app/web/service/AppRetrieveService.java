package com.feitu.app.web.service;


import com.feitu.app.constant.CodeCacheConstants;
import com.feitu.app.domain.SysUserInformationLog;
import com.feitu.app.service.SysUserInformationLogService;
import com.feitu.app.utils.PreCheckUtils;
import com.feitu.app.utils.md5.MD5Utils;
import com.feitu.common.core.domain.entity.SysUserApp;
import com.feitu.common.core.domain.model.LoginUser;
import com.feitu.common.core.redis.RedisCache;
import com.feitu.common.exception.base.BaseException;
import com.feitu.common.exception.user.CaptchaException;
import com.feitu.common.utils.MessageUtils;
import com.feitu.common.utils.SecurityUtils;
import com.feitu.common.utils.StringUtils;
import com.feitu.common.utils.ip.IpUtils;
import com.feitu.common.utils.uuid.IdUtils;
import com.feitu.framework.manager.AsyncManager;
import com.feitu.framework.manager.factory.AsyncFactory;
import com.feitu.framework.web.service.AppTokenService;
import com.feitu.system.service.FeituSysUserAppService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.util.ObjectUtils;

import java.util.Date;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.ReentrantLock;

/**
 * \* @author: Predator
 * \* Date: 2023/10/13 11:29
 * \* Description:
 * \ 找回密码
 */
@Service
public class AppRetrieveService {

    @Autowired
    private FeituSysUserAppService feituSysUserAppService;

    @Autowired
    private SysUserInformationLogService sysUserInformationLogService;

    @Autowired
    private BCryptPasswordEncoder bCryptPasswordEncoder;

    @Autowired
    private RedisCache redisCache;

    @Autowired
    private AppTokenService appTokenService;

    private ReentrantLock reentrantLock = new ReentrantLock();

    /***
     *	\* @param username 手机号（用户账号）
     *	\* @param code 验证码
     *	\* @param type 样式 1登录时验证码修改
     *	\* @return java.lang.String
     *  \* @Date 2023/10/13 11:26
     *  \* @Author Predator
     *  \* @Description
     *  \*  修改密码验证码校验
     **/
    public String retrievePassword(String username, String code,String type) {
        // 用户名电话号码格式 错误
        if (PreCheckUtils.MobileNumberVerification(username)) {
            AsyncManager.me().execute(AsyncFactory.recordLogininfor(username, "手机号码格式不对", MessageUtils.message("user.not.exists")));
            throw new BaseException("手机号格式不对");
        }

        //验证手机号
        if("1".equals(type) && !SecurityUtils.getUsername().equals(username)){
           throw new BaseException("与绑定手机号不一致！修改失败!");
        }

        //验证码验证
        //组合redis key
        String key = CodeCacheConstants.APP_MODIFY_PASSWORD_CODE_KEY + username;
        String cacheCode = redisCache.getCacheObject(key);

        if ((!StringUtils.isEmpty(cacheCode)) && cacheCode.equals(code)) {
            Long userId = feituSysUserAppService.selectUserIdByUserName(username);
            if (ObjectUtils.isEmpty(userId)) {
                return null;
            }
            redisCache.deleteObject(key);
            //组合修改密码
            String result = IdUtils.randomUUID();
            redisCache.setCacheObject(result, userId, 30, TimeUnit.MINUTES);
            return result;
        } else {
            AsyncManager.me().execute(AsyncFactory.recordLogininfor(code, "验证码不匹配", MessageUtils.message("user.code.not.match")));
            throw new CaptchaException();
        }
    }

    /***
     *	\* @param result 用户标识
     *	\* @param password 新密码
     *	\* @return com.feitu.common.core.domain.AjaxResult
     *  \* @Date 2023/10/13 13:55
     *  \* @Author Predator
     *  \* @Description
     *  \*  验证码  修改密码
     **/
    public boolean updateCodePassword(String result, String password) {
        Long userid = redisCache.getCacheObject(result);
        //标识过期重新认证
        if (ObjectUtils.isEmpty(userid)) {
            throw new BaseException("修改密码超时，请重新修改！");
        }
        //获取用户数据
        SysUserApp sysUserApp = feituSysUserAppService.selectUserById(userid);
        if (ObjectUtils.isEmpty(sysUserApp)) {
            throw new BaseException("用户不存在！");
        }

        //密码匹配
        if (SecurityUtils.matchesPassword(password, sysUserApp.getPassword())) {
            throw new BaseException("新密码不能与旧密码相同");
        }
        redisCache.deleteObject(result);

        return updatePassword(userid, password);
    }


    /***
     *	\* @param oldPassword 旧密码
     *	\* @param newPassword 新密码
     *	\* @return com.feitu.common.core.domain.AjaxResult
     *  \* @Date 2023/10/13 13:55
     *  \* @Author Predator
     *  \* @Description
     *  \*  有token根据 旧密码修改密码
     **/
    public boolean updateByPassword(String oldPassword, String newPassword) {
        //密码匹配
        LoginUser loginUser = SecurityUtils.getLoginUser();
        String password = loginUser.getPassword();

        //进行密码匹配
        if (!SecurityUtils.matchesPassword(oldPassword, password)) {
            throw new BaseException("修改密码失败，旧密码错误");
        }
        if (SecurityUtils.matchesPassword(newPassword, password)) {
            throw new BaseException("新密码不能与旧密码相同");
        }

        return this.updatePassword(loginUser.getUserId(), newPassword);
    }

    /***
     *	\* @param userid 账号id
     *	\* @param password 新密码
     *	\* @return com.feitu.common.core.domain.AjaxResult
     *  \* @Date 2023/10/13 13:55
     *  \* @Author Predator
     *  \* @Description
     *  \*  根据id修改密码操作方法
     **/
    public boolean updatePassword(Long userid, String password) {
        SysUserApp sysUserApp = new SysUserApp();
        sysUserApp.setUserId(userid);
        sysUserApp.setPassword(bCryptPasswordEncoder.encode(password));
        sysUserApp.setUpdateTime(new Date());
        boolean result = false;
        //日志记录
        SysUserInformationLog sysUserInformationLog = new SysUserInformationLog();
        sysUserInformationLog.setDelFlag("0");
        sysUserInformationLog.setUpdateIp(IpUtils.getIpAddr());
        reentrantLock.lock();
        try {
            //修改密码
            if (feituSysUserAppService.updateUserPassword(sysUserApp) > 0) {
                //删除token重新登录
                appTokenService.delLoginUser(userid);
                result = true;
            }else {
                sysUserInformationLog.setDelFlag("1");
                sysUserInformationLog.setReason("修改失败！");
            }
        }catch (Exception e){
            //插入更新失败原因
            sysUserInformationLog.setDelFlag("1");
            sysUserInformationLog.setReason(e.getMessage());
        }finally {
            reentrantLock.unlock();
        }
        //日志记录
        sysUserInformationLog.setUserId(userid);
        sysUserInformationLog.setPassword(MD5Utils.encryption(password));
        sysUserInformationLogService.saveLog(sysUserInformationLog);

        return result;
    }

}
