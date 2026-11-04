package com.feitu.app.web.service;

import cn.hutool.core.text.StrFormatter;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.http.HttpUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.feitu.app.app.domain.UserThirdLogin;
import com.feitu.app.app.service.UserThirdLoginService;
import com.feitu.app.constant.CodeCacheConstants;
import com.feitu.app.utils.CodeValidateCaptchaUtils;
import com.feitu.app.utils.PreCheckUtils;
import com.feitu.app.web.domain.TokenUserInfo;
import com.feitu.common.constant.Constants;
import com.feitu.common.core.domain.entity.SysUserApp;
import com.feitu.common.core.domain.entity.SysUserInformation;
import com.feitu.common.core.domain.model.AppThirdLoginBody;
import com.feitu.common.core.domain.model.LoginBody;
import com.feitu.common.core.domain.model.LoginUser;
import com.feitu.common.enums.UserStatus;
import com.feitu.common.exception.ServiceException;
import com.feitu.common.exception.base.BaseException;
import com.feitu.common.exception.user.UserPasswordNotMatchException;
import com.feitu.common.utils.DateUtils;
import com.feitu.common.utils.MessageUtils;
import com.feitu.common.utils.SecurityUtils;
import com.feitu.common.utils.StringUtils;
import com.feitu.common.utils.ip.IpUtils;
import com.feitu.common.utils.mylock.RedisDistributedLock;
import com.feitu.framework.manager.AsyncManager;
import com.feitu.framework.manager.factory.AsyncFactory;
import com.feitu.framework.security.context.AuthenticationContextHolder;
import com.feitu.framework.web.domain.AppUsernamePasswordAuthenticationToken;
import com.feitu.framework.web.service.AppTokenService;
import com.feitu.framework.web.service.SysPermissionService;
import com.feitu.system.service.FeituSysUserAppService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.ObjectUtils;

import javax.annotation.Resource;
import java.util.Date;
import java.util.Objects;
import java.util.regex.Pattern;

/**
 * \* @author: Predator
 * \* Date: 2023/10/12 16:26
 * \* Description:
 * \ 登录服务
 */
@Service
@Slf4j
public class AppLoginService {
    @Autowired
    private AppTokenService appTokenService;

    @Resource
    private AuthenticationManager authenticationManager;

    @Autowired
    private FeituSysUserAppService feituSysUserAppService;

    @Autowired
    private UserThirdLoginService userThirdLoginService;

    @Autowired
    private BCryptPasswordEncoder bCryptPasswordEncoder;

    @Autowired
    private SysPermissionService permissionService;

    @Autowired
    private StringRedisTemplate stringRedisTemplate;

    @Autowired
    private AppSysRegisterService appSysRegisterService;

    /**
     * 登录验证
     *
     * @return 结果
     */
    public String login(LoginBody loginBody) {
        String username = loginBody.getUsername();
        String password = loginBody.getPassword();
        // 登录前置校验
        PreCheckUtils.loginPreCheck(username, password);
        // 用户验证
        Authentication authentication;

        try {
            AppUsernamePasswordAuthenticationToken authenticationToken = new AppUsernamePasswordAuthenticationToken(username, password);
            AuthenticationContextHolder.setContext(authenticationToken);
            // 该方法会去调用UserAppDetailsServiceImpl.loadUserByUsername
            authentication = authenticationManager.authenticate(authenticationToken);
        } catch (Exception e) {
            if (e instanceof BadCredentialsException) {
                AsyncManager.me().execute(AsyncFactory.recordLogininfor(username, Constants.LOGIN_FAIL, MessageUtils.message("user.password.not.match")));
                throw new UserPasswordNotMatchException();
            } else {
                AsyncManager.me().execute(AsyncFactory.recordLogininfor(username, Constants.LOGIN_FAIL, e.getMessage()));
                throw new ServiceException(e.getMessage());
            }
        } finally {
            AuthenticationContextHolder.clearContext();
        }

        AsyncManager.me().execute(AsyncFactory.recordLogininfor(username, Constants.LOGIN_SUCCESS, MessageUtils.message("user.login.success")));
        LoginUser loginUser = (LoginUser) authentication.getPrincipal();

        // 添加登录信息
        recordLoginInfo(loginUser.getUserId());

        // 判断单点登录判断 挤退前用户
        appTokenService.singleSignOnAuthentication(loginUser.getUserId());

        // 生成token（并缓存数据到redis）
        return appTokenService.createToken(loginUser);
    }

    /***
     *	\* @param loginBody 登录信息
     *	\* @return java.lang.String
     *  \* @Date 2023/11/22 10:32
     *  \* @Author Predator
     *  \* @Description
     *  \*  验证码登录
     **/
    public String codeLogin(LoginBody loginBody) {
        String username = loginBody.getUsername();
        String code = loginBody.getCode();

        // 手机号码匹配
        if (!Pattern.matches("^1[3-9]\\d{9}$", username)) {
            AsyncManager.me().execute(AsyncFactory.recordLogininfor(username, Constants.LOGIN_FAIL, MessageUtils.message("user.password.not.match")));
            throw new UserPasswordNotMatchException();
        }
        // 验证码验证
        CodeValidateCaptchaUtils.validateCaptcha(username, code, CodeCacheConstants.LOGIN_CODE_KEY);

        SysUserApp sysUserApp = feituSysUserAppService.selectUserByUserName(username);

        /*双检加锁*/
        if(ObjectUtils.isEmpty(sysUserApp)){
            //创建redis锁对象
            RedisDistributedLock lock = new RedisDistributedLock(stringRedisTemplate,"register_lock:"+username);
            lock.lock(); //加锁
            try {
                sysUserApp = feituSysUserAppService.selectUserByUserName(username);

                // 判断账号是否存在，不存在 => 则走注册流程
                if (ObjectUtils.isEmpty(sysUserApp)) {
                    sysUserApp = appSysRegisterService.tryRegister(username,null);
                }else {

                    //判断用户状态是否被封禁
                    status(sysUserApp);

                    // 判断单点登录判断 挤退前用户
                    appTokenService.singleSignOnAuthentication(sysUserApp.getUserId());
                }
            }finally {
                lock.unlock();//放锁
            }
        }else {

            //判断用户状态是否被封禁
            status(sysUserApp);

            // 判断单点登录判断 挤退前用户
            appTokenService.singleSignOnAuthentication(sysUserApp.getUserId());
        }


        // 账号存在     构建loginUser对象，并创建token
        return appTokenService.createToken(new LoginUser(sysUserApp.getUserId(), sysUserApp.getDeptId(),
                sysUserApp, permissionService.getMenuPermission(sysUserApp)));
    }


    /**
     * @param userApp 用户登录信息
     * @Date 2024/3/12 17:36
     * @Author Predator
     * @Description 用户封禁判断
     **/
    public void status(SysUserApp userApp){
        String userName = userApp.getUserName();
        if (UserStatus.DISABLE.getCode().equals(userApp.getDelFlag())) {
            log.info("登录用户：{} 已被删除.", userName);
            throw new ServiceException(MessageUtils.message("user.password.delete"));
        } else if (UserStatus.DISABLE.getCode().equals(userApp.getStatus())) {
            log.info("登录用户：{} 已被停用.", userName);

            // TODO:App处理违规
//            String key = Constants.REPORTED + userApp.getUserId();
//            String cacheObject = redisCache.getCacheObject(key);
//            //判断惩罚时间已经到
//            if(StringUtils.isEmpty(cacheObject)){
//                SysUserApp sysUserApp = new SysUserApp();
//                sysUserApp.setUserId(userApp.getUserId());
//                sysUserApp.setStatus("0");
//                feituSysUserAppService.updateUserStatus(sysUserApp);
//            }else {
//                throw new ProhibitionException("用户因"+cacheObject+"违规，用户已封禁到"+
//                        DateUtils.getProhibitionTime(redisCache.getExpire(key)) +"，请联系管理员");
//            }

            throw new ServiceException(MessageUtils.message("user.blocked"));
        }else if(UserStatus.LOGOFF.getCode().equals(userApp.getStatus())){
            //用户注销审核中
            log.info("用户注销审核中！", userName);
            throw new BaseException("用户注销审核中！");
        }
    }

    /***
     *	\* @param appThirdLoginBody 第三方登录的数据
     *	\* @return java.lang.String
     *  \* @Date 2023/10/20 16:25
     *  \* @Author Predator
     *  \* @Description
     *  \*  微信登录请求
     **/
    public String thirdLogin(AppThirdLoginBody appThirdLoginBody, String type) {
        String token = appThirdLoginBody.getToken();
        String opEndId = appThirdLoginBody.getOpEndId();
        SysUserApp sysUserResult = null;

        // 判断是否验证获取到token
        if (StringUtils.isEmpty(opEndId) || StringUtils.isEmpty(token)) {
            AsyncManager.me().execute(AsyncFactory.recordLogininfor(opEndId, Constants.LOGIN_FAIL, MessageUtils.message("app.uuid.not.exists")));
            throw new ServiceException(MessageUtils.message("app.uuid.not.exists"));
        }

        // 验证登录
        UserThirdLogin userThirdLogin = userThirdLoginService.getOne(
                new QueryWrapper<UserThirdLogin>().
                        eq("openid", opEndId));

        log.info("userThirdLogin 对象：" + userThirdLogin);
        // 已经第三方登录存在信息的数据
        if (Objects.nonNull(userThirdLogin)) {
            /*如果token的时效性过了重新缓存数据*/
            if (!token.equals(userThirdLogin.getAccessToken())) {
                userThirdLogin.setAccessToken(token);
                userThirdLoginService.updateById(userThirdLogin);
            }

            // 查询个人信息表
            SysUserApp sysUserApp = feituSysUserAppService.selectUserById(userThirdLogin.getUseId());

            if (Objects.nonNull(sysUserApp)) {
                sysUserResult = sysUserApp;
            }

        } else { // 第三方第一次登录
            sysUserResult = firstLogin(opEndId, token, type);
        }

        /*创建认证token*/
        LoginUser loginUser = new LoginUser(sysUserResult.getUserId(),
                sysUserResult.getDeptId(), sysUserResult, permissionService.getMenuPermission(sysUserResult));
        // 更新登录时间
        recordLoginInfo(sysUserResult.getUserId());

        // 生成token（并缓存数据到redis）
        return appTokenService.createToken(loginUser);
    }

    /***
     *	\* @param opEndId 参数openid
     *	\* @param token 参数token
     *	\* @param type 第三方登录平台
     *	\* @return com.feitu.common.core.domain.entity.SysUser
     *  \* @Date 2023/10/20 16:12
     *  \* @Author Predator
     *  \* @Description
     *  \* 微信的第一次登录
     **/
    /*第一次登录*/
    @Transactional
    public SysUserApp firstLogin(String opEndId, String token, String type) {

        // 根据token和openid获取个人信息
        // 添加路径参数(根据样式组合获取个人信息的地址)
        String UserInfoUrl = StrFormatter.format(MessageUtils.message(type + ".userAccessUsrInfo"), token, opEndId);

        log.info("第三方登录获取各人信息：" + UserInfoUrl);
        // 发送请求获取json字符串
        String data = HttpUtil.get(UserInfoUrl);
        log.info("获取第三方获取openid和access_token,返回结果======{}=====", data);
        //json=>bean
//        TokenUserInfo tokenUserInfo = JSONUtil.toBean(data, TokenUserInfo.class);


        // 测试数据
        TokenUserInfo tokenUserInfo = getTestTokenUserInfo(opEndId);

        // 判断是否验证获取到个人信息
        if (Objects.isNull(tokenUserInfo)) {
            AsyncManager.me().execute(AsyncFactory.recordLogininfor(tokenUserInfo.toString(), Constants.LOGIN_FAIL, type + "登录授权失败！"));
            throw new ServiceException(type + "登录授权失败！");
        }

        /*封装个人信息*/
        SysUserApp sysUserApp = getSysUser(tokenUserInfo);

        UserThirdLogin userThirdLogin = new UserThirdLogin();
        // 插入个人信息
        if (feituSysUserAppService.insertUser(sysUserApp) > 0) {
            Long id = feituSysUserAppService.selectUserIdByUnionId(opEndId);
            if (Objects.isNull(id)) {
                AsyncManager.me().execute(AsyncFactory.recordLogininfor(id.toString(), Constants.LOGIN_FAIL, "登录错误请重试"));
                throw new ServiceException(MessageUtils.message("app.login.error"));
            }
            userThirdLogin.setUseId(id);
        }

        userThirdLogin.setOpenid(tokenUserInfo.getOpenid());
        userThirdLogin.setLoginType(type);
        userThirdLogin.setAccessToken(token);
        userThirdLogin.setCreateTime(new Date());
        // 插入第三方登录信息
        userThirdLoginService.save(userThirdLogin);

        // 加入个人信息
        return sysUserApp;
    }

    /***
     *	\* @param  opEndId openid
     *	\* @return com.feitu.common.core.domain.entity.SysUser
     *  \* @Date 2023/10/20 16:00
     *  \* @Author Predator
     *  \* @Description
     *  \* 封装微信登录的个人信息
     **/
    public SysUserApp getSysUser(TokenUserInfo tokenUserInfo) {
        String openid = tokenUserInfo.getOpenid();
        SysUserApp sysUserApp = new SysUserApp();
        SysUserInformation sysUserInformation = new SysUserInformation();
        sysUserApp.setSysUserInformation(sysUserInformation);

        sysUserApp.setUserName(openid.substring(0, 11));
        sysUserApp.setPassword(bCryptPasswordEncoder.encode("666666"));
        sysUserApp.setCreateTime(new Date());

        sysUserInformation.setNickName(tokenUserInfo.getNickname());
        sysUserInformation.setSex(tokenUserInfo.getSex());
        sysUserInformation.setAvatar(tokenUserInfo.getHeadImgUrl());
        // 邀请码地址生成

        //
        sysUserApp.setUnionId(openid);

        return sysUserApp;
    }


    /**
     * 记录登录信息
     * 更新登录时间
     *
     * @param userId 用户ID
     */
    public void recordLoginInfo(Long userId) {
        SysUserApp sysUserApp = new SysUserApp();
        sysUserApp.setUserId(userId);
        sysUserApp.setLoginIp(IpUtils.getIpAddr());
        sysUserApp.setLoginDate(DateUtils.getNowDate());

        feituSysUserAppService.updateUserProfile(sysUserApp);
    }

    /***
     *	\* @param opEndId openid（测试使用）
     *	\* @return com.feitu.framework.web.app.domain.TokenUserInfo
     *  \* @Date 2023/10/20 15:59
     *  \* @Author Predator
     *  \* @Description 第三方登录 创建获取的测试数据
     *  \*
     **/
    public TokenUserInfo getTestTokenUserInfo(String opEndId) {
        TokenUserInfo tokenUserInfo = new TokenUserInfo();
        tokenUserInfo.setOpenid(opEndId);
        tokenUserInfo.setNickname("hyc");
        tokenUserInfo.setSex(1);
        tokenUserInfo.setHeadImgUrl("http://");
        return tokenUserInfo;
    }


    /***
     *  \* @Date 2023/11/9 16:22
     *  \* @Author Predator
     *  \* @Description
     *  \*  app用户退出
     **/
    public void appLogout() {
        LoginUser loginUser = SecurityUtils.getLoginUser();
        AsyncManager.me().execute(AsyncFactory.delStearm(loginUser.getSysUserApp().getSysUserInformation().getId()));
        if (ObjectUtil.isNotNull(loginUser)) {
            String userName = loginUser.getUsername();
            // 删除用户缓存记录
            appTokenService.delLoginUser(loginUser.getToken(), loginUser.getUserId());
            // 记录用户退出日志
            AsyncManager.me().execute(AsyncFactory.recordLogininfor(userName, Constants.LOGOUT, MessageUtils.message("app.logout.success")));
        }
    }


}
