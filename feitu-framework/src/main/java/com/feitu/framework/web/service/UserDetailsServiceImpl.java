package com.feitu.framework.web.service;

import com.feitu.common.core.domain.entity.SysUser;
import com.feitu.common.core.domain.model.LoginUser;
import com.feitu.common.core.redis.RedisCache;
import com.feitu.common.enums.UserStatus;
import com.feitu.common.exception.ServiceException;
import com.feitu.common.utils.MessageUtils;
import com.feitu.common.utils.StringUtils;
import com.feitu.system.service.ISysUserService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

/**
 * 后台用户验证处理
 *
 * @author feitu
 */
@Service
public class UserDetailsServiceImpl implements UserDetailsService {
    private static final Logger log = LoggerFactory.getLogger(UserDetailsServiceImpl.class);

    @Autowired
    private ISysUserService userService;

    @Autowired
    private SysPasswordService passwordService;

    @Autowired
    private SysPermissionService permissionService;

    @Autowired
    private RedisCache redisCache;


    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        SysUser sysUser = userService.selectUserByUserName(username);
        if (StringUtils.isNull(sysUser)) {
            log.info("登录用户：{} 不存在.", username);
            throw new ServiceException(MessageUtils.message("user.not.exists"));
        } else if (UserStatus.DISABLE.getCode().equals(sysUser.getDelFlag())) {
            log.info("登录用户：{} 已被删除.", username);
            throw new ServiceException(MessageUtils.message("user.password.delete"));
        } else if (UserStatus.DISABLE.getCode().equals(sysUser.getStatus())) {
            log.info("登录用户：{} 已被停用.", username);

            //后台处理违规
//            String key = Constants.REPORTED + sysUser.getUserId();
//            String cacheObject = redisCache.getCacheObject(key);
//            //判断惩罚时间已经到
//            if(StringUtils.isEmpty(cacheObject)){
//                SysUser reportedSysUser = new SysUser();
//                reportedSysUser.setUserId(sysUser.getUserId());
//                reportedSysUser.setStatus("0");
//                userService.updateUserStatus(reportedSysUser);
//            }else {
//                throw new ProhibitionException("用户因"+cacheObject+"违规，"+"用户已封禁到"+
//                        DateUtils.getProhibitionTime(redisCache.getExpire(key)) +"天，请联系管理员");
//            }

            throw new ServiceException(MessageUtils.message("user.blocked"));
        }

        passwordService.validate(sysUser);
        return createLoginUser(sysUser);
    }

    public UserDetails createLoginUser(SysUser user) {
        return new LoginUser(user.getUserId(), user.getDeptId(), user, permissionService.getMenuPermission(user));
    }
}
