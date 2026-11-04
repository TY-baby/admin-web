package com.feitu.framework.web.domain;

import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.GrantedAuthority;

import java.util.Collection;

/**
 * \* @author: Predator
 * \* Date: 2023/11/8 17:49
 * \* Description:
 * \ app认证包装类
 */
public class AppUsernamePasswordAuthenticationToken extends UsernamePasswordAuthenticationToken {


    public AppUsernamePasswordAuthenticationToken(Object principal, Object credentials) {
        super(principal, credentials);
    }

    public AppUsernamePasswordAuthenticationToken(Object principal, Object credentials,
                                                  Collection<? extends GrantedAuthority> authorities) {
        super(principal, credentials, authorities);
    }

    private static final long serialVersionUID = 8665690993060353849L;

}