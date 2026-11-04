package com.feitu.framework.web.service;

import com.feitu.framework.web.domain.AppUsernamePasswordAuthenticationToken;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.security.authentication.AuthenticationProvider;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.stereotype.Service;

import java.util.Collection;

/**
 * \* @author: Predator
 * \* Date: 2023/11/8 17:09
 * \* Description:
 * \  后台鉴权方法
 */
@Service
public class SecurityAppAuthenticationProvider implements AuthenticationProvider {

    @Autowired
    @Qualifier("userAppDetailsServiceImpl")
    private UserDetailsService userAppDetailsService;

    @Override
    public Authentication authenticate(Authentication authentication) throws AuthenticationException {
        String password = (String) authentication.getCredentials();
        //获取用户信息
        UserDetails loginUser =  userAppDetailsService.loadUserByUsername(authentication.getName());
        //获取用户权限信息
        Collection<? extends GrantedAuthority> authorities = loginUser.getAuthorities();
        return new AppUsernamePasswordAuthenticationToken(loginUser, password, authorities);
    }

    @Override
    public boolean supports(Class<?> authentication) {
        return authentication.equals(AppUsernamePasswordAuthenticationToken.class);
    }
}