package com.feitu.app.web.service;

import cn.hutool.core.util.ObjectUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.feitu.app.constant.CodeCacheConstants;
import com.feitu.app.domain.SysUserInformationLog;
import com.feitu.app.service.SysUserInformationLogService;
import com.feitu.app.utils.CodeValidateCaptchaUtils;
import com.feitu.app.utils.PreCheckUtils;
import com.feitu.app.utils.userinformation.InitializationInformationUtils;
import com.feitu.broadcast.domain.BroadcastMember;
import com.feitu.broadcast.mapper.BroadcastMemberMapper;
import com.feitu.broadcast.mapper.BroadcastSerialMapper;
import com.feitu.common.constant.Constants;
import com.feitu.common.core.domain.entity.SysUserApp;
import com.feitu.common.core.domain.model.AppRegisterBody;
import com.feitu.common.core.domain.model.LoginUser;
import com.feitu.common.enums.UserStatus;
import com.feitu.common.exception.base.BaseException;
import com.feitu.common.utils.MessageUtils;
import com.feitu.common.utils.SecurityUtils;
import com.feitu.common.utils.StringUtils;
import com.feitu.common.utils.mylock.RedisDistributedLock;
import com.feitu.framework.manager.AsyncManager;
import com.feitu.framework.manager.factory.AsyncFactory;
import com.feitu.framework.web.service.AppTokenService;
import com.feitu.framework.web.service.SysPermissionService;
import com.feitu.money.service.UserMoneyService;
import com.feitu.system.domain.SysBackConnectApp;
import com.feitu.system.service.FeituSysUserAppService;
import com.feitu.system.service.ISysUserService;
import com.feitu.system.service.SysBackConnectAppService;
import com.feitu.system.service.SysUserInformationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.TimerTask;

/**
 * \* @author: Predator
 * \* Date: 2023/11/8 14:39
 * \* Description:
 * \
 */
@Service
public class AppSysRegisterService {
    @Autowired
    private FeituSysUserAppService feituSysUserAppService;

    @Autowired
    private SysUserInformationService sysUserInformationService;

    @Autowired
    private UserMoneyService userMoneyService;

    @Autowired
    private AppTokenService appTokenService;

    @Autowired
    private SysPermissionService permissionService;

    @Autowired
    private StringRedisTemplate stringRedisTemplate;

    @Autowired
    private SysUserInformationLogService sysUserInformationLogService;

    @Autowired
    private SysBackConnectAppService sysBackConnectAppService;

    @Autowired
    private ISysUserService userService;

    @Autowired
    private BroadcastSerialMapper broadcastSerialMapper;

    @Autowired
    private BroadcastMemberMapper broadcastMemberMapper;


    /***
     *	\* @param appRegisterBody 登录信息
     *	\* @return java.lang.String token
     *  \* @Date 2023/10/14 16:26
     *  \* @Author Predator
     *  \* @Description
     *  \*  手机号注册
     **/
    @Transactional
    public String register(AppRegisterBody appRegisterBody) {
        String username = appRegisterBody.getUsername(), password = appRegisterBody.getPassword();

        //校验账号密码格式
        PreCheckUtils.loginPreCheck(username, password);

        // 验证码代码实现
        CodeValidateCaptchaUtils.validateCaptcha(username, appRegisterBody.getCode(), CodeCacheConstants.APP_REGISTER_CODE_KEY);

        /*双检枷锁*/
        String msg;
        if (feituSysUserAppService.checkUserNameUnique(username)) {
            msg = "保存用户'" + username + "'失败，注册账号已存在";
            AsyncManager.me().execute(AsyncFactory.recordLogininfor(username, Constants.LOGIN_FAIL, msg));
            throw new BaseException(msg);
        }

        //创建redis锁对象
        RedisDistributedLock lock = new RedisDistributedLock(stringRedisTemplate, "register_lock:" + username);
        SysUserApp sysUserApp;
        lock.lock(); //加锁
        try {
            //账号密码验证
            if (feituSysUserAppService.checkUserNameUnique(username)) {
                msg = "保存用户'" + username + "'失败，注册账号已存在";
                AsyncManager.me().execute(AsyncFactory.recordLogininfor(username, Constants.LOGIN_FAIL, msg));
                throw new BaseException(msg);
            } else {
                //注册流程
                sysUserApp = tryRegister(username, password);
            }
        } finally {
            lock.unlock(); //放锁
        }

        return appTokenService.createToken(new LoginUser(sysUserApp.getUserId(), sysUserApp.getDeptId(),
                sysUserApp, permissionService.getMenuPermission(sysUserApp)));
    }


    /***
     *	\* @param username 用户名 账号
     *	\* @param password 密码
     *	\* @return com.feitu.common.core.domain.entity.SysUserApp
     *  \* @Date 2023/12/17 13:47
     *  \* @Author Predator
     *  \* @Description
     *  \* App 注册流程
     **/
    public SysUserApp tryRegister(String username, String password) {
        //构建sysUserApp信息
        SysUserApp sysUserApp = InitializationInformationUtils.getSysUserApp(username);

        //判断用户id是否重复
        while (ObjectUtil.isNotEmpty(sysUserInformationService.getById(sysUserApp.getUserId()))) {
            sysUserApp = InitializationInformationUtils.getSysUserApp(username);
        }

        Long userId = sysUserApp.getUserId();
        //组件密码
        if (StringUtils.isNotEmpty(password)) {
            sysUserApp.setPassword(SecurityUtils.encryptPassword(password));
        }

        //注册用户信息 === 插入个人信息
        if (feituSysUserAppService.registerUser(sysUserApp) && sysUserInformationService.save(sysUserApp.getSysUserInformation())) {

            try {
                //初始化账户
                userMoneyService.createAccount(userId);
            } catch (Exception e) {
                throw new BaseException(MessageUtils.message("user.register.error"));
            }

            SysUserInformationLog sysUserInformationLog = new SysUserInformationLog(sysUserApp);
            AsyncManager.me().execute(new TimerTask() {
                @Override
                public void run() {
                    //查询后台账号 维护back和app账户关系表
                    Long backUserId = userService.selectUserIdByUserName(username);

                    if (ObjectUtil.isNotEmpty(backUserId)) { //存在后台账户 创建app用户时维护
                        sysBackConnectAppService.save(new SysBackConnectApp(userId, backUserId));
                    }

                    //插入日志
                    sysUserInformationLogService.save(sysUserInformationLog);
                    //个人统计数量
                    sysUserInformationService.increaseUserStatistics();
                }
            });

            //查询用户并 创建app token
            sysUserApp = feituSysUserAppService.selectUserById(userId);
            //单点登录
//            appTokenService.singleSignOnAuthentication(userId);

            //Zim注册到即构
//            ZimWebClientUtils.registerOne(new UserInfo(sysUserApp.getSysUserInformation()));

            return sysUserApp;
        } else {
            throw new BaseException(MessageUtils.message("user.register.error"));
        }

    }

    /***
     *  \* @Date 2023/10/27 15:25
     *  \* @Author Predator
     *  \* @Description
     *  \*  注销用户
     **/
    public boolean logOff() {
        Long userId = SecurityUtils.getUserId();

        //判断是否在房间内（只查看了麦序）
        if (ObjectUtil.isNotEmpty(broadcastSerialMapper.checkMaishang(userId))) {
            throw new BaseException("用户在房间内，请退出房间后再注销！");
        }

        //查看主播签约表，查看是否入住工会
        List<BroadcastMember> broadcastMembers = broadcastMemberMapper
                .selectList(new LambdaQueryWrapper<BroadcastMember>()
                        .eq(BroadcastMember::getUserId, userId));

        if (ObjectUtil.isNotEmpty(broadcastMembers)) {
            throw new BaseException("用户存在工会，请退出工会后再注销！");
        }

        //删除token
        appTokenService.delLoginUser(SecurityUtils.getLoginUser().getToken(), userId);

        //改变status状态
        return feituSysUserAppService.updateUserStatus(userId, UserStatus.LOGOFF.getCode()) > 0;
    }

}
