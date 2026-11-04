package com.feitu.framework.security.filter;

import com.feitu.common.core.domain.model.LoginUser;
import com.feitu.common.core.redis.RedisCache;
import com.feitu.common.utils.SecurityUtils;
import com.feitu.common.utils.StringUtils;
import com.feitu.framework.web.domain.AppUsernamePasswordAuthenticationToken;
import com.feitu.framework.web.service.AppTokenService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import javax.servlet.FilterChain;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

/**
 * \* @author: Predator
 * \* Date: 2023/11/9 13:16
 * \* Description:
 * \ app端jwt过滤器
 */
@Component
public class AppJwtAuthenticationTokenFilter extends OncePerRequestFilter {
    @Autowired
    private AppTokenService appTokenService;

    @Autowired
    private RedisCache redisCache;

    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain chain)
            throws ServletException, IOException {

        LoginUser loginUser = appTokenService.getLoginUser(request);

        if (StringUtils.isNotNull(loginUser) && StringUtils.isNull(SecurityUtils.getAuthentication())) {

            // TODO: 处理正在登录的用户被封禁效果
//            String key = Constants.REPORTED + loginUser.getUserId();
//            Object cacheObject = redisCache.getCacheObject(key);
//            if (!ObjectUtils.isEmpty(cacheObject)) {
//                String msg = "用户因" + cacheObject + "违规，" + "用户已封禁到" +
//                        DateUtils.getProhibitionTime(redisCache.getExpire(key)) + "，请联系管理员";
//
//                request.setAttribute(Constants.REPORTED,msg);
//                throw new ProhibitionException(msg);
//            }


            appTokenService.verifyToken(loginUser);

            AppUsernamePasswordAuthenticationToken appUsernamePasswordAuthenticationToken =
                    new AppUsernamePasswordAuthenticationToken(loginUser, null, loginUser.getAuthorities());

            appUsernamePasswordAuthenticationToken.setDetails(
                    new WebAuthenticationDetailsSource().buildDetails(request));

            SecurityContextHolder.getContext().setAuthentication(appUsernamePasswordAuthenticationToken);

        }
        chain.doFilter(request, response);
    }
}