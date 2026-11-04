package com.feitu.framework.config;

import com.feitu.framework.config.properties.PermitAllUrlProperties;
import com.feitu.framework.security.filter.AppJwtAuthenticationTokenFilter;
import com.feitu.framework.security.filter.JwtAuthenticationTokenFilter;
import com.feitu.framework.security.handle.AuthenticationEntryPointImpl;
import com.feitu.framework.security.handle.LogoutSuccessHandlerImpl;
import com.feitu.framework.web.service.SecurityAppAuthenticationProvider;
import com.feitu.framework.web.service.SecurityAuthenticationProvider;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Bean;
import org.springframework.http.HttpMethod;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.annotation.authentication.builders.AuthenticationManagerBuilder;
import org.springframework.security.config.annotation.method.configuration.EnableGlobalMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.builders.WebSecurity;
import org.springframework.security.config.annotation.web.configuration.WebSecurityConfigurerAdapter;
import org.springframework.security.config.annotation.web.configurers.ExpressionUrlAuthorizationConfigurer;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;
import org.springframework.security.web.authentication.logout.LogoutFilter;
import org.springframework.security.web.firewall.HttpFirewall;
import org.springframework.security.web.firewall.StrictHttpFirewall;
import org.springframework.web.filter.CorsFilter;

/**
 * spring security配置
 *
 * @author feitu
 */
@EnableGlobalMethodSecurity(prePostEnabled = true, securedEnabled = true)
public class  SecurityConfig extends WebSecurityConfigurerAdapter {
    /**
     * 自定义用户认证逻辑
     */
    @Autowired
    @Qualifier("userAppDetailsServiceImpl")
    private UserDetailsService userAppDetailsService;

    /**
     * 自定义后台认证逻辑管理器
     */
    @Autowired
    private SecurityAuthenticationProvider securityAuthenticationProvider;

    /**
     * 认证失败处理类
     */
    @Autowired
    private AuthenticationEntryPointImpl unauthorizedHandler;

    /**
     * 退出处理类
     */
    @Autowired
    private LogoutSuccessHandlerImpl logoutSuccessHandler;

    /**
     * token认证过滤器
     */
    @Autowired
    private JwtAuthenticationTokenFilter authenticationTokenFilter;

    @Autowired
    private AppJwtAuthenticationTokenFilter appJwtAuthenticationTokenFilter;

    /**
     * 跨域过滤器
     */
    @Autowired
    private CorsFilter corsFilter;

    /**
     * 允许匿名访问的地址
     */
    @Autowired
    private PermitAllUrlProperties permitAllUrl;

    /**
     * 解决 无法直接注入 AuthenticationManager
     *
     * @return
     * @throws Exception
     */
    @Bean
    @Override
    public AuthenticationManager authenticationManagerBean() throws Exception {
        return super.authenticationManagerBean();
    }

    /**
     * 强散列哈希加密实现
     */
    @Bean
    public BCryptPasswordEncoder bCryptPasswordEncoder() {
        return new BCryptPasswordEncoder();
    }

    /**
     * anyRequest          |   匹配所有请求路径
     * access              |   SpringEl表达式结果为true时可以访问
     * anonymous           |   匿名可以访问
     * denyAll             |   用户不能访问
     * fullyAuthenticated  |   用户完全认证可以访问（非remember-me下自动登录）
     * hasAnyAuthority     |   如果有参数，参数表示权限，则其中任何一个权限可以访问
     * hasAnyRole          |   如果有参数，参数表示角色，则其中任何一个角色可以访问
     * hasAuthority        |   如果有参数，参数表示权限，则其权限可以访问
     * hasIpAddress        |   如果有参数，参数表示IP地址，如果用户IP和参数匹配，则可以访问
     * hasRole             |   如果有参数，参数表示角色，则其角色可以访问
     * permitAll           |   用户可以任意访问
     * rememberMe          |   允许通过remember-me登录的用户访问
     * authenticated       |   用户登录后可访问
     */
    @Override
    protected void configure(HttpSecurity httpSecurity) throws Exception {
        // 注解标记允许匿名访问的url
        ExpressionUrlAuthorizationConfigurer<HttpSecurity>.ExpressionInterceptUrlRegistry registry = httpSecurity.authorizeRequests();
        permitAllUrl.getUrls().forEach(url -> registry.antMatchers(url).permitAll());


        httpSecurity
                // CSRF禁用，因为不使用session
                .csrf().disable()
                // 禁用HTTP响应标头
                .headers().cacheControl().disable().and()
                // 认证失败处理类
                .exceptionHandling().authenticationEntryPoint(unauthorizedHandler).and()
                // 基于token，所以不需要session
                .sessionManagement().sessionCreationPolicy(SessionCreationPolicy.STATELESS).and()
                // 过滤请求
                .authorizeRequests()
                // 对于登录login 注册register 验证码captchaImage 允许匿名访问
                .antMatchers("/login", "/register", "/captchaImage","/getRememberMe").permitAll()
                //app端开放接口
                .antMatchers("/feitu/login", "/feitu/login/*", "/feitu/register", "/feitu/retrievePassword", "/feitu/updatePassword").permitAll()
                //验证码
                .antMatchers("/feitu/modify/verificationCode","/feitu/codeLoginCode","/feitu/verificationCode", "/feitu/background/verificationCode","/feitu/code").permitAll()
                //验证码登录
                .antMatchers("/feitu/codeLogin","/feitu/agreement/**").permitAll()
                //用户获取联系官方
                .antMatchers("/feitu/contacttheofficial/get").permitAll()
                .antMatchers("/noble/noble/getNoble/*").permitAll()
                // 静态资源，可匿名访问
                .antMatchers(HttpMethod.GET, "/", "/*.html", "/**/*.html", "/**/*.css", "/**/*.js", "/profile/**").permitAll()
                //把我自己的swagger路径加进来了
                .antMatchers("/swagger-ui.html", "/swagger-resources/**", "/webjars/**", "/*/api-docs", "/druid/**").permitAll()
                //排行榜
                .antMatchers(HttpMethod.GET, "/board/**", "/test", "/money/**").permitAll()
                // 系统消息
                .antMatchers(HttpMethod.GET, "/message/**").permitAll()
                // 工会入驻
                .antMatchers(HttpMethod.POST, "/unionApplication/union/unionApp").permitAll()
//                .antMatchers(HttpMethod.GET,"/titivate/**/**").permitAll()
                //pay 装扮
                .antMatchers("/payment", "/payment/**").permitAll()
                // 塔罗牌
//                .antMatchers("/treasurebox/magic/getMagic10/**").permitAll()
                .antMatchers("/treasurebox/SeaPeople/lottery/**").permitAll()
                .antMatchers("/treasurebox/lottery/**").permitAll()
                .antMatchers("/treasurebox/gashapon/startCountdown").permitAll()
                .antMatchers("/treasurebox/gashapon/countdown").permitAll()
                .antMatchers("/treasurebox/gashapon/putInRedisBylist/*").permitAll()
                .antMatchers("/treasurebox/gashapon/isOpen/*").permitAll()
//                .antMatchers("/treasurebox/lottery/**").permitAll()
                //gift
//                .antMatchers(HttpMethod.GET,"/gift/**","/gift/gift_anchor_order/**").permitAll()

                //排行榜 pay
                .antMatchers(HttpMethod.GET, "/board/**"
                        //                .antMatchers("/ranking","/ranking/**").permitAll()
                        ///, "/test"
                        // ,"/money/**"
                ).permitAll()
                .antMatchers(
                        "/payment/notify_url",
                        "/payment/return_url/**","/api/transfer","/api/transfer/**").permitAll()
//                .antMatchers("/ranking","/ranking/**").permitAll()
//                .antMatchers("/user/money","/user/money/**").permitAll()
//                .antMatchers("/payment","/payment/**").permitAll()
                .antMatchers("/api/AliPayApp/**").permitAll()
                .antMatchers("/trends/**").permitAll()
                .antMatchers("/gift/**/**").permitAll()
                .antMatchers("/ranking", "/ranking/**").permitAll()
//                .antMatchers("/user/money","/user/money/**").permitAll()
                .antMatchers("/feiTu/**").permitAll()
                .antMatchers("/app/room/adfs").permitAll()
                //静态资源，可匿名访问
                .antMatchers(HttpMethod.GET, "/*.jpg","/*.png").permitAll()



                // 装扮商城
                .antMatchers("/titivate/shop/paymentAttire/**/**", "/fastDfs/**").permitAll()
                // 除上面外的所有请求全部需要鉴权认证
                .anyRequest().authenticated()
                .and()
                .headers().frameOptions().disable();
        // 后端添加Logout filter
        httpSecurity.logout().logoutUrl("/logout").logoutSuccessHandler(logoutSuccessHandler);
        // 添加JWT filter
        httpSecurity.addFilterBefore(authenticationTokenFilter, UsernamePasswordAuthenticationFilter.class);

        //添加app JWT filter
        httpSecurity.addFilterBefore(appJwtAuthenticationTokenFilter,UsernamePasswordAuthenticationFilter.class);
        // 添加CORS filter
        httpSecurity.addFilterBefore(corsFilter, JwtAuthenticationTokenFilter.class);

        httpSecurity.addFilterBefore(corsFilter, LogoutFilter.class);
    }


    @Autowired
    private SecurityAppAuthenticationProvider securityAppAuthenticationProvider;

    /**
     * 身份认证接口
     */
    @Override
    protected void configure(AuthenticationManagerBuilder auth) throws Exception {
//        //后台鉴权
//        auth.authenticationProvider(securityAuthenticationProvider).
//                //app鉴权
//                userDetailsService(userAppDetailsService).passwordEncoder(bCryptPasswordEncoder());
        //后台鉴权
        auth.authenticationProvider(securityAuthenticationProvider).
                //app鉴权
                authenticationProvider(securityAppAuthenticationProvider);
                //app鉴权
    }

    /***
     *	\* @return org.springframework.security.web.firewall.HttpFirewall
     *  \* @Date 2023/12/6 18:09
     *  \* @Author Predator
     *  \* @Description
     *  \*  配置请求报错 The request was rejected because the URL contained a potentially malicious String "//"
     **/
    @Bean
    public HttpFirewall allowUrlEncodedSlashHttpFirewall() {
        StrictHttpFirewall firewall = new StrictHttpFirewall();
        //此处可添加别的规则,目前只设置 允许双 //
        firewall.setAllowUrlEncodedDoubleSlash(true);
        return firewall;
    }

    @Override
    public void configure(WebSecurity web) throws Exception {
        //@formatter:off
        super.configure(web);
        web.httpFirewall(allowUrlEncodedSlashHttpFirewall());
    }

}
