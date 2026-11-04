package com.feitu.framework.security.handle;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.feitu.system.domain.RememberMe;
import com.feitu.system.service.IRememberMeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.core.Authentication;
import org.springframework.security.web.authentication.logout.LogoutSuccessHandler;
import com.alibaba.fastjson2.JSON;
import com.feitu.common.constant.Constants;
import com.feitu.common.core.domain.AjaxResult;
import com.feitu.common.core.domain.model.LoginUser;
import com.feitu.common.utils.ServletUtils;
import com.feitu.common.utils.StringUtils;
import com.feitu.framework.manager.AsyncManager;
import com.feitu.framework.manager.factory.AsyncFactory;
import com.feitu.framework.web.service.TokenService;

/**
 * 后端 自定义退出处理类 返回成功
 *
 * @author feitu
 */
@Configuration
public class LogoutSuccessHandlerImpl implements LogoutSuccessHandler
{
    @Autowired
    private TokenService tokenService;
    @Autowired
    private IRememberMeService rememberMeService;

    /**
     * 退出处理
     *
     * @return
     */
    @Override
    public void onLogoutSuccess(HttpServletRequest request, HttpServletResponse response, Authentication authentication)
            throws IOException, ServletException
    {
        LoginUser loginUser = tokenService.getLoginUser(request);
        if (StringUtils.isNotNull(loginUser))
        {
            String userName = loginUser.getUsername();
            // 删除用户缓存记录
            tokenService.delLoginUser(loginUser.getToken(),loginUser.getUserId());
            // 记录用户退出日志
            AsyncManager.me().execute(AsyncFactory.recordLogininfor(userName, Constants.LOGOUT, "退出成功"));
        }
        //删除记住我
        String header = request.getHeader("User-Agent");
        RememberMe one = rememberMeService.getOne(
                new LambdaQueryWrapper<RememberMe>()
                        .eq(RememberMe::getSeries, header)
        );
        if (one!=null)rememberMeService.removeById(one.getId());
        ServletUtils.renderString(response, JSON.toJSONString(AjaxResult.success("退出成功")));
    }
}
