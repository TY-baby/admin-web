package com.feitu.framework.web.service;

import com.feitu.common.core.domain.entity.SysUserApp;
import com.feitu.common.core.domain.model.LoginUser;
import com.feitu.common.core.redis.RedisCache;
import com.feitu.common.enums.UserStatus;
import com.feitu.common.exception.ServiceException;
import com.feitu.common.exception.base.BaseException;
import com.feitu.common.utils.MessageUtils;
import com.feitu.common.utils.StringUtils;
import com.feitu.system.service.FeituSysUserAppService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

/**
 * \* @author: Predator
 * \* Date: 2023/11/8 15:36
 * \* Description:
 * \ app端用户鉴权方法
 */
@Service
public class UserAppDetailsServiceImpl implements UserDetailsService {
    private static final Logger log = LoggerFactory.getLogger(UserDetailsServiceImpl.class);

    @Autowired
    private FeituSysUserAppService feituSysUserAppService;

    @Autowired
    private AppSysPasswordService appSysPasswordService;

    @Autowired
    private SysPermissionService permissionService;

    @Autowired
    private RedisCache redisCache;


    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {


        SysUserApp userApp = feituSysUserAppService.selectUserByUserName(username);
        if (StringUtils.isNull(userApp)) {
            log.info("登录用户：{} 不存在.", username);
            throw new ServiceException(MessageUtils.message("user.not.exists"));
        } else if (UserStatus.DISABLE.getCode().equals(userApp.getDelFlag())) {
            log.info("登录用户：{} 已被删除.", username);
            throw new ServiceException(MessageUtils.message("user.password.delete"));
        } else if (UserStatus.DISABLE.getCode().equals(userApp.getStatus())) {
            log.info("登录用户：{} 已被停用.", username);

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
            log.info("用户注销审核中！", username);
            throw new BaseException("用户注销审核中！");
        }



        appSysPasswordService.validate(userApp);
        return createLoginUser(userApp);
    }

    public UserDetails createLoginUser(SysUserApp sysUserApp) {
        return new LoginUser(sysUserApp.getUserId(), sysUserApp.getDeptId(), sysUserApp,
                permissionService.getMenuPermission(sysUserApp));
    }
}