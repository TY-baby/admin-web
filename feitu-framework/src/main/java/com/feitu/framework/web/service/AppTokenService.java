package com.feitu.framework.web.service;

import cn.hutool.core.util.ObjectUtil;
import com.feitu.broadcast.domain.BroadcastDebutLog;
import com.feitu.broadcast.domain.BroadcastSerial;
import com.feitu.broadcast.domain.vo.BroadcastRoomVo;
import com.feitu.broadcast.rest.RoomRest;
import com.feitu.broadcast.service.IBroadcastDebutLogService;
import com.feitu.broadcast.service.IBroadcastSerialService;
import com.feitu.common.constant.CacheConstants;
import com.feitu.common.constant.Constants;
import com.feitu.common.constant.TokenConstants;
import com.feitu.common.core.domain.model.LoginUser;
import com.feitu.common.core.redis.RedisCache;
import com.feitu.common.utils.ServletUtils;
import com.feitu.common.utils.StringUtils;
import com.feitu.common.utils.ip.AddressUtils;
import com.feitu.common.utils.ip.IpUtils;
import com.feitu.common.utils.uuid.IdUtils;
import eu.bitwalker.useragentutils.UserAgent;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import javax.servlet.http.HttpServletRequest;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.TimeUnit;

/**
 * \* @author: Predator
 * \* Date: 2023/11/9 13:08
 * \* Description:
 * \
 */
@Service
public class AppTokenService {
    private static final Logger log = LoggerFactory.getLogger(AppTokenService.class);

    // 令牌自定义标识
    @Value("${token.header}")
    private String header;

    // 令牌秘钥
    @Value("${token.secret}")
    private String secret;

    // 令牌有效期（默认3天 /分钟）
    @Value("${token.app.expireTime}")
    private int expireTime;


    // 是否允许账户多终端同时登录（true允许 false不允许）
    @Value("${token.soloLogin}")
    private boolean soloLogin;

    @Autowired
    private RedisCache redisCache;
    @Autowired
    private IBroadcastSerialService iBroadcastSerialService;
    @Autowired
    private RoomRest roomRest;
    @Autowired
    private IBroadcastDebutLogService iBroadcastDebutLogService;

    /**
     * 获取用户身份信息
     *
     * @return 用户信息
     */
    public LoginUser getLoginUser(HttpServletRequest request) {
        // 获取请求携带的令牌
        String token = getToken(request);
        if (StringUtils.isNotEmpty(token)) {
            try {
                Claims claims = parseToken(token);
                // 解析对应的权限以及用户信息
                String uuid = (String) claims.get(Constants.LOGIN_USER_KEY);
                String userKey = getTokenKey(uuid);
                return redisCache.getCacheObject(userKey);
            } catch (Exception e) {
                log.error("获取用户信息异常'{}'", e.getMessage());
            }
        }
        return null;
    }

    /**
     * 设置用户身份信息
     */
    public void setLoginUser(LoginUser loginUser) {
        if (StringUtils.isNotNull(loginUser) && StringUtils.isNotEmpty(loginUser.getToken())) {
            refreshToken(loginUser);
        }
    }


    /**
     * 删除用户身份信息
     */
    public void delLoginUser(String token, Long userId) {
        if (StringUtils.isNotEmpty(token)) {
            String userKey = getTokenKey(token);
            redisCache.deleteObject(userKey);
        }

        //判断是否   单用户登录
        if (!soloLogin && StringUtils.isNotNull(userId)) {
            String userIdKey = getUserIdKey(userId);
            redisCache.deleteObject(userIdKey);
        }
    }

    /**
     * 根据user id删除用户身份信息
     */
    public void delLoginUser(Long userId) {

        if (StringUtils.isNotNull(userId)) {
            String userIdKey = getUserIdKey(userId);
            String token = redisCache.getCacheObject(userIdKey);

            if (StringUtils.isNotEmpty(token)) {
                //删除token数据
                redisCache.deleteObject(token);
            }
            //删除userid
            redisCache.deleteObject(userIdKey);
        }

    }

    /**
     * 创建令牌
     *
     * @param loginUser 用户信息
     * @return 令牌
     */
    public String createToken(LoginUser loginUser) {
        String token = IdUtils.fastUUID();

        loginUser.setToken(token);

        setUserAgent(loginUser);

        refreshToken(loginUser);

        Map<String, Object> claims = new HashMap<>();

        claims.put(Constants.LOGIN_USER_KEY, token);

        return createToken(claims);
    }

    /***
     *	\* @param userId 用户id
     *  \* @Date 2023/12/6 12:15
     *  \* @Author Predator
     *  \* @Description
     *  \*  单点登录验证
     **/
    public void singleSignOnAuthentication(Long userId) {
        if (!soloLogin) {
            // 如果用户不允许多终端同时登录，清除缓存信息
            String userIdKey = Constants.APP_LOGIN_USERID_KEY + userId;
            String userKey = redisCache.getCacheObject(userIdKey);
            if (StringUtils.isNotEmpty(userKey)) {
                boolean bId = redisCache.deleteObject(userIdKey);
                boolean bInfo = redisCache.deleteObject(userKey);
                if (bId && bInfo) {
                    //用户被挤判断用户是否在麦上
                    BroadcastSerial bs = iBroadcastSerialService.checkSerialIdByUserId(userId);
                    if (ObjectUtil.isNotEmpty(bs) && bs.getRoomId() != null) {
                        BroadcastDebutLog bd = iBroadcastDebutLogService.findByRoomId(bs.getRoomId());
                        BroadcastSerial broadcastSerial =new BroadcastSerial();
                        broadcastSerial.setUserId(userId);
                        broadcastSerial.setRoomId(bs.getRoomId());
                        broadcastSerial.setDebutLogId(bd.getDebutLogId());
                        //将用户踢出房间
                        roomRest.Kick(bs.getRoomId(),userId);
                        return;
                    }
                    //判断用户是否开了个播厅
                    BroadcastRoomVo byUserId = iBroadcastDebutLogService.findByUserId(userId);
                        //如果用户在开播断掉rtc和zim
                        if (byUserId!=null)  roomRest.Kick(byUserId.getRoomId(),userId);

                }
            }
        }
    }

    /**
     * 验证令牌有效期，相差不足20分钟，自动刷新缓存
     *
     * @param loginUser 校验过期刷新对象
     */
    public void verifyToken(LoginUser loginUser) {
        long expireTime = loginUser.getExpireTime();
        long currentTime = System.currentTimeMillis();
        if (expireTime - currentTime <= TokenConstants.MILLIS_MINUTE_TEN) {
            refreshToken(loginUser);
        }
    }

    /**
     * 刷新令牌有效期
     *
     * @param loginUser 登录信息
     */
    public void refreshToken(LoginUser loginUser) {
        loginUser.setLoginTime(System.currentTimeMillis());
        loginUser.setExpireTime(loginUser.getLoginTime() + expireTime * TokenConstants.MILLIS_MINUTE);
        // 根据uuid将loginUser缓存
        String userKey = getTokenKey(loginUser.getToken());
        redisCache.setCacheObject(userKey, loginUser, expireTime, TimeUnit.MINUTES);

        //判断是否   单用户登录
        if (!soloLogin) {
            // 缓存用户唯一标识，防止同一帐号，同时登录
            String userIdKey = getUserIdKey(loginUser.getUserId());
            //缓存用户使用的 随机uuid
            redisCache.setCacheObject(userIdKey, userKey, expireTime, TimeUnit.MINUTES);
        }
    }

    /**
     * 设置用户代理信息
     *
     * @param loginUser 登录信息
     */
    public void setUserAgent(LoginUser loginUser) {
        UserAgent userAgent = UserAgent.parseUserAgentString(ServletUtils.getRequest().getHeader("User-Agent"));
        String ip = IpUtils.getIpAddr();
        loginUser.setIpaddr(ip);
        loginUser.setLoginLocation(AddressUtils.getRealAddressByIP(ip));
        loginUser.setBrowser(userAgent.getBrowser().getName());
        loginUser.setOs(userAgent.getOperatingSystem().getName());
    }

    /**
     * 从数据声明生成令牌
     *
     * @param claims 数据声明
     * @return 令牌
     */
    private String createToken(Map<String, Object> claims) {
        return Jwts.builder()
                .setClaims(claims)
                .signWith(SignatureAlgorithm.HS512, secret).compact();
    }

    /**
     * 从令牌中获取数据声明
     *
     * @param token 令牌
     * @return 数据声明
     */
    private Claims parseToken(String token) {
        return Jwts.parser()
                .setSigningKey(secret)
                .parseClaimsJws(token)
                .getBody();
    }

    /**
     * 从令牌中获取用户名
     *
     * @param token 令牌
     * @return 用户名
     */
    public String getUsernameFromToken(String token) {
        Claims claims = parseToken(token);
        return claims.getSubject();
    }

    /**
     * 获取请求token
     *
     * @param request HttpServletRequest对象
     * @return token
     */
    private String getToken(HttpServletRequest request) {
        String token = request.getHeader(header);
        if (StringUtils.isNotEmpty(token) && token.startsWith(Constants.TOKEN_PREFIX)) {
            token = token.replace(Constants.TOKEN_PREFIX, "");
        }
        if (StringUtils.isNotEmpty(token) && token.startsWith(Constants.TOKEN_PREFIX_)) {
            token = token.replace(Constants.TOKEN_PREFIX_, "");
        }
        return token;
    }

    private String getTokenKey(String uuid) {
        return CacheConstants.APP_LOGIN_TOKEN_KEY + uuid;
    }

    private String getUserIdKey(Long userId) {
        return Constants.APP_LOGIN_USERID_KEY + userId;
    }
}
