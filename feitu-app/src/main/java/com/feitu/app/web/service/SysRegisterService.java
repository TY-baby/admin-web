package com.feitu.app.web.service;

import cn.hutool.core.util.ObjectUtil;
import com.feitu.app.constant.CodeCacheConstants;
import com.feitu.app.utils.CodeValidateCaptchaUtils;
import com.feitu.common.constant.Constants;
import com.feitu.common.core.domain.entity.SysRole;
import com.feitu.common.core.domain.entity.SysUser;
import com.feitu.common.core.domain.entity.SysUserApp;
import com.feitu.common.core.domain.model.LoginUser;
import com.feitu.common.core.domain.model.RegisterBody;
import com.feitu.common.exception.base.BaseException;
import com.feitu.common.exception.user.UserPasswordNotMatchException;
import com.feitu.common.utils.MessageUtils;
import com.feitu.common.utils.SecurityUtils;
import com.feitu.common.utils.mylock.RedisDistributedLock;
import com.feitu.common.utils.uuid.UUID;
import com.feitu.framework.manager.AsyncManager;
import com.feitu.framework.manager.factory.AsyncFactory;
import com.feitu.framework.web.service.SysPermissionService;
import com.feitu.framework.web.service.TokenService;
import com.feitu.system.domain.SysBackConnectApp;
import com.feitu.system.domain.SysUserRole;
import com.feitu.system.mapper.SysRoleMapper;
import com.feitu.system.mapper.SysUserRoleMapper;
import com.feitu.system.service.FeituSysUserAppService;
import com.feitu.system.service.ISysUserService;
import com.feitu.system.service.SysBackConnectAppService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.regex.Pattern;

/**
 * 后台注册校验方法 ==> 同时添加app端注册信息
 *
 * @author feitu
 */
@Service
public class SysRegisterService {
    @Autowired
    private ISysUserService userService;

    @Autowired
    private TokenService tokenService;

    @Autowired
    private SysPermissionService permissionService;

    @Autowired
    private SysUserRoleMapper userRoleMapper;

    @Autowired
    private StringRedisTemplate stringRedisTemplate;

    @Autowired
    private SysRoleMapper sysRoleMapper;


    /**********************app用户登录******************************/

    @Autowired
    private AppSysRegisterService appSysRegisterService;

    @Autowired
    private FeituSysUserAppService feituSysUserAppService;

    @Autowired
    private SysBackConnectAppService sysBackConnectAppService;


    /***
     *	\* @param appRegisterBody 登录信息
     *	\* @return java.lang.String
     *  \* @Date 2023/10/14 16:26
     *  \* @Author Predator
     *  \* @Description
     *  \*  手机号注册 ==> 同时添加app端注册信息
     **/
    @Transactional
    public String register(RegisterBody registerBody) {
        String username = registerBody.getUsername();

        // 验证码代码实现
        CodeValidateCaptchaUtils.validateCaptcha(username, registerBody.getCode(),
                CodeCacheConstants.BACKGROUND_REGISTER_CODE_KEY);

        SysUser sysUser = new SysUser();
        sysUser.setUserName(username);

        //检验账号密码格式
        if (!Pattern.matches("^1[3-9]\\d{9}$", username)) {
            AsyncManager.me().execute(AsyncFactory.recordLogininfor(username, Constants.LOGIN_FAIL, MessageUtils.message("user.password.not.match")));
            throw new UserPasswordNotMatchException();
        }

        String msg;
        /*双检加锁*/
        if (!userService.checkUserNameUnique(sysUser)) {
            msg = "保存用户'" + username + "'失败，注册账号已存在";
            AsyncManager.me().execute(AsyncFactory.recordLogininfor(username, Constants.LOGIN_FAIL, msg));
            throw new BaseException(msg);
        }

        //构建对象
        sysUser.setPhonenumber(username);
        //生成用户id
        Long backUserId = Long.parseLong(UUID.NormalID());
        sysUser.setUserId(backUserId);

        //redis加锁
        RedisDistributedLock lock = new RedisDistributedLock(stringRedisTemplate, "register_lock:" + username);
        lock.lock();
        try {
            //账号密码验证
            if (!userService.checkUserNameUnique(sysUser)) {
                msg = "保存用户'" + username + "'失败，注册账号已存在";
                AsyncManager.me().execute(AsyncFactory.recordLogininfor(username, Constants.LOGIN_FAIL, msg));
                throw new BaseException(msg);
            } else {
                //后台注册用户信息
                if (userService.registerUser(sysUser)) {

                    Long userAppId = feituSysUserAppService.selectUserIdByUserName(username);

                    //判断app用户是否存在 false不存在=>创建
                    if (ObjectUtil.isEmpty(userAppId)) { //app用户不存在注册
                        //创建app初始化
                        SysUserApp sysUserApp = appSysRegisterService.tryRegister(username, null);
                        userAppId = sysUserApp.getUserId();
                    }

                    //维护 app存在后台不存在时维护关系
                    sysBackConnectAppService.save(new SysBackConnectApp(userAppId, backUserId));

                    //组合token
                    sysUser = userService.selectUserById(backUserId);
                } else {
                    throw new BaseException(MessageUtils.message("user.register.error"));
                }
            }

        } finally {
            lock.unlock();
        }

        return tokenService.createToken(new LoginUser(sysUser.getUserId(), sysUser.getDeptId(),
                sysUser, permissionService.getMenuPermission(sysUser)));
    }

    /***
     *	\* @param id 用户id
     *	\* @return com.feitu.common.core.domain.AjaxResult
     *  \* @Date 2023/11/17 11:53
     *  \* @Author Predator
     *  \* @Description
     *  \* 注册通过时添加用户id
     **/
    public boolean addRoles() {
        SysUserRole sysUserRole = new SysUserRole();
        sysUserRole.setUserId(SecurityUtils.getUserId());
        //根据权限关键key   查询权限id
        SysRole broadcast = sysRoleMapper.checkRoleKeyUnique("broadcast");
        //工会长权限
        sysUserRole.setRoleId(broadcast.getRoleId());
        return userRoleMapper.createUserRole(sysUserRole) > 0;
    }
}
