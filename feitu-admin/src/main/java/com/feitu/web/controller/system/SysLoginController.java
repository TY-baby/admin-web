package com.feitu.web.controller.system;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.feitu.common.constant.Constants;
import com.feitu.common.core.domain.AjaxResult;
import com.feitu.common.core.domain.entity.SysMenu;
import com.feitu.common.core.domain.entity.SysUser;
import com.feitu.common.core.domain.model.LoginBody;
import com.feitu.common.core.redis.RedisCache;
import com.feitu.common.utils.SecurityUtils;
import com.feitu.framework.web.service.SysLoginService;
import com.feitu.framework.web.service.SysPermissionService;
import com.feitu.system.domain.RememberMe;
import com.feitu.system.service.IRememberMeService;
import com.feitu.system.service.ISysMenuService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpServletRequest;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Set;

import static com.feitu.app.constant.CodeCacheConstants.CAPTCHA_CODE_KEY;
/**
 * 登录验证
 *
 * @author feitu
 */
@RestController
public class SysLoginController {
    @Autowired
    private SysLoginService loginService;

    @Autowired
    private ISysMenuService menuService;

    @Autowired
    private SysPermissionService permissionService;
    @Autowired
    private IRememberMeService rememberMeService;

    @Autowired
    private RedisCache redisCache;
    /**
     * 登录方法
     *
     * @param loginBody 登录信息
     * @return 结果
     */
    @PostMapping("/login")
    public AjaxResult login(@RequestBody LoginBody loginBody,  HttpServletRequest request) {
        AjaxResult ajax = AjaxResult.success();
        // 生成令牌
        String token = loginService.login(loginBody.getUsername(), loginBody.getPassword(), loginBody.getCode(),
                loginBody.getUuid());

        ajax.put(Constants.TOKEN, token);
        //判断是否记住我
        if (loginBody.getRememberMeNew()!=null && loginBody.getRememberMeNew()) {
            RememberMe rememberMe = new RememberMe();
            rememberMe.setUserName(loginBody.getUsername());
            rememberMe.setPassword(loginBody.getPassword());
            rememberMe.setToken(token);
            rememberMe.setLastUsed(LocalDateTime.now());
            rememberMe.setExpirationTime(LocalDateTime.now().plusDays(7));
            String header = request.getHeader("User-Agent");
            rememberMe.setSeries(header);
            RememberMe one = rememberMeService.getOne(
                    new LambdaQueryWrapper<RememberMe>()
                            .eq(RememberMe::getSeries, header)
            );
            if (one !=null )rememberMe.setId(one.getId());
            rememberMeService.insertRememberMe(rememberMe);

        }


        return ajax;
    }

    /**
     * 获取用户信息
     *
     * @return 用户信息
     */
    @GetMapping("getInfo")
    public AjaxResult getInfo() {
        SysUser user = SecurityUtils.getLoginUser().getUser();
        // 角色集合
        Set<String> roles = permissionService.getRolePermission(user);
        // 权限集合
        Set<String> permissions = permissionService.getMenuPermission(user);

        AjaxResult ajax = AjaxResult.success();
        ajax.put("user", user);
        ajax.put("roles", roles);
        ajax.put("permissions", permissions);
        return ajax;
    }

    /**
     * 获取路由信息
     *
     * @return 路由信息
     */
    @GetMapping("getRouters")
    public AjaxResult getRouters() {
        Long userId = SecurityUtils.getUserId();
        List<SysMenu> menus = menuService.selectMenuTreeByUserId(userId);
        return AjaxResult.success(menuService.buildMenus(menus));
    }

    /**
     * 获取记住我信息
     *
     * @return 记住我信息
     */
    @GetMapping("getRememberMe")
    public AjaxResult getRememberMe(HttpServletRequest request) {
        AjaxResult ajax = AjaxResult.success();
        String header = request.getHeader("User-Agent");
        RememberMe one = rememberMeService.getOne(
                new LambdaQueryWrapper<RememberMe>()
                        .eq(RememberMe::getSeries, header)
                        .gt(RememberMe::getExpirationTime, LocalDateTime.now())
        );
        if (one != null ){
            redisCache.setCacheObject(CAPTCHA_CODE_KEY+one.getUserName(),"101010");
            // 生成令牌
            String token = loginService.login(one.getUserName(), one.getPassword(), "101010",
                    null);
            ajax.put(Constants.TOKEN, token);
            return ajax;
        }
        return AjaxResult.error(5001,"");
    }
}
