package com.feitu.framework.manager.factory;

import java.text.SimpleDateFormat;
import java.util.*;

import com.feitu.broadcast.service.IFeituStreamService;
import com.feitu.common.constant.BaseConstans;
import com.feitu.common.domain.MessageDTO;
import com.feitu.common.utils.DateUtils;
import com.feitu.common.utils.redis.RedisUtils;
import com.feitu.gift.service.IGiftGiftService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import com.feitu.common.constant.Constants;
import com.feitu.common.utils.LogUtils;
import com.feitu.common.utils.ServletUtils;
import com.feitu.common.utils.StringUtils;
import com.feitu.common.utils.ip.AddressUtils;
import com.feitu.common.utils.ip.IpUtils;
import com.feitu.common.utils.spring.SpringUtils;
import com.feitu.system.domain.SysLogininfor;
import com.feitu.system.domain.SysOperLog;
import com.feitu.system.service.ISysLogininforService;
import com.feitu.system.service.ISysOperLogService;
import eu.bitwalker.useragentutils.UserAgent;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Component;


/**
 * 异步工厂（产生任务用）
 *
 * @author feitu
 */
@Component
public class AsyncFactory {
    private static final Logger sys_user_logger = LoggerFactory.getLogger("sys-user");


    /**
     * 记录登录信息
     *
     * @param username 用户名
     * @param status   状态
     * @param message  消息
     * @param args     列表
     * @return 任务task
     */
    public static TimerTask recordLogininfor(final String username, final String status, final String message,
                                             final Object... args) {
        final UserAgent userAgent = UserAgent.parseUserAgentString(ServletUtils.getRequest().getHeader("User-Agent"));
        final String ip = IpUtils.getIpAddr();
        return new TimerTask() {
            @Override
            public void run() {
                String address = AddressUtils.getRealAddressByIP(ip);
                StringBuilder s = new StringBuilder();
                s.append(LogUtils.getBlock(ip));
                s.append(address);
                s.append(LogUtils.getBlock(username));
                s.append(LogUtils.getBlock(status));
                s.append(LogUtils.getBlock(message));
                // 打印信息到日志
                sys_user_logger.info(s.toString(), args);
                // 获取客户端操作系统
                String os = userAgent.getOperatingSystem().getName();
                // 获取客户端浏览器
                String browser = userAgent.getBrowser().getName();
                // 封装对象
                SysLogininfor logininfor = new SysLogininfor();
                logininfor.setUserName(username);
                logininfor.setIpaddr(ip);
                logininfor.setLoginLocation(address);
                logininfor.setBrowser(browser);
                logininfor.setOs(os);
                logininfor.setMsg(message);
                // 日志状态
                if (StringUtils.equalsAny(status, Constants.LOGIN_SUCCESS, Constants.LOGOUT, Constants.REGISTER)) {
                    logininfor.setStatus(Constants.SUCCESS);
                } else if (Constants.LOGIN_FAIL.equals(status)) {
                    logininfor.setStatus(Constants.FAIL);
                }
                // 插入数据
                SpringUtils.getBean(ISysLogininforService.class).insertLogininfor(logininfor);
            }
        };
    }

    /**
     * 操作日志记录
     *
     * @param operLog 操作日志信息
     * @return 任务task
     */
    public static TimerTask recordOper(final SysOperLog operLog) {
        return new TimerTask() {
            @Override
            public void run() {
                // 远程查询操作地点
                operLog.setOperLocation(AddressUtils.getRealAddressByIP(operLog.getOperIp()));
                SpringUtils.getBean(ISysOperLogService.class).insertOperlog(operLog);
            }
        };
    }


    public static TimerTask advance(final String phonenumber, final Integer status,
                                    final Object... args) {
        final UserAgent userAgent = UserAgent.parseUserAgentString(ServletUtils.getRequest().getHeader("User-Agent"));
        final String ip = IpUtils.getIpAddr();
        return new TimerTask() {
            @Override
            public void run() {
                String address = AddressUtils.getRealAddressByIP(ip);
                StringBuilder s = new StringBuilder();
                s.append(LogUtils.getBlock(ip));
                s.append(address);
                s.append(LogUtils.getBlock(phonenumber));
                s.append(LogUtils.getBlock(status));
                // 打印信息到日志
                sys_user_logger.info(s.toString(), args);
                // 获取客户端操作系统
                String os = userAgent.getOperatingSystem().getName();
                // 获取客户端浏览器
                String browser = userAgent.getBrowser().getName();
                // 封装对象
                SysLogininfor logininfor = new SysLogininfor();
                logininfor.setUserName(phonenumber);
                logininfor.setIpaddr(ip);
                logininfor.setLoginLocation(address);
                logininfor.setBrowser(browser);
                logininfor.setOs(os);
                logininfor.setDailyStatus(status);// 1进，2出
                // 插入数据
                SpringUtils.getBean(ISysLogininforService.class).dailyActivity(logininfor);
            }
        };
    }

    public static TimerTask delStearm(Long id) {
        return new TimerTask() {
            @Override
            public void run() {
                SpringUtils.getBean(IFeituStreamService.class).delStearm(id);
            }
        };
    }

}
