package com.feitu.money.utils;

import cn.hutool.core.date.DateTime;
import cn.hutool.core.date.DateUtil;
import cn.hutool.core.text.CharSequenceUtil;
import cn.hutool.core.util.ObjectUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.feitu.broadcast.domain.BroadcastGuild;
import com.feitu.broadcast.mapper.BroadcastGuildMapper;
import com.feitu.common.constant.CacheConstants;
import com.feitu.common.exception.base.BaseException;
import com.feitu.money.domain.MoneyTrans;
import com.feitu.money.mapper.TransMapper;
import com.feitu.system.domain.SysBackConnectApp;
import com.feitu.system.service.SysBackConnectAppService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.data.redis.core.ValueOperations;
import org.springframework.stereotype.Component;

import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.List;
import java.util.concurrent.TimeUnit;

/**
 * \* @Author: Predator
 * \* @Date: 2024/2/19 10:18
 * \* @Description:
 * \ 提现限制工具类
 */
@Component
@Slf4j
public class WithdrawalLimitUtil {

    @Autowired
    private TransMapper transMapper;

    @Autowired
    private StringRedisTemplate stringRedisTemplate;

    //app和back用户
    @Autowired
    private SysBackConnectAppService sysBackConnectAppService;
    //工会操作
    @Autowired
    private BroadcastGuildMapper broadcastGuildMapper;

    /**
     * @param userId 用户id
     * @Date 2024/2/19 10:29
     * @Author Predator
     * @Description 检验用户提现 限制
     **/
    public void validate(Long userId) {
        //先从redis中获取数据
        String value = redisString().get(getKey(userId));

        if (CharSequenceUtil.isEmpty(value)) { //查询数据库检验
            //判断获取工会长还是 其他标志位
            Integer corporatePresident = isCorporatePresident(userId);
            //获取提现数据
            List<MoneyTrans> moneyTrans = transMapper.withdrawalToDay(userId);

            if (ObjectUtil.isNotEmpty(moneyTrans)) {
                //插入
                redisString().set(getKey(userId), corporatePresident + ":" + moneyTrans.size(), getTime(), TimeUnit.SECONDS);
                //检验
                redisValidate(corporatePresident + ":" + moneyTrans.size());
            }

        } else if (!redisValidate(value)) { //判断检验提现
            log.info("redis提现检验数据错误！");
            throw new BaseException("网络异常提现失败！");
        }

    }

    /**
     * @param userId 用户id
     * @return boolean
     * @Date 2024/2/19 11:43
     * @Author Predator
     * @Description 添加数据
     **/
    public void add(Long userId) {
        String key = getKey(userId);
        String value = redisString().get(key);
        if (CharSequenceUtil.isNotEmpty(value)) {
            //分割解析数据
            String[] values = value.split(":");
            if (values.length != 2) {
                return;
            }
            //检验
            String flag = values[0].trim();
            int count = Integer.parseInt(values[1].trim());
            //次数限制+1
            redisString().set(key, flag + ":" + (count + 1), getTime(), TimeUnit.SECONDS);
        } else {
            //判断获取工会长还是 其他标志位
            Integer corporatePresident = isCorporatePresident(userId);
            //获取提现数据
            List<MoneyTrans> moneyTrans = transMapper.withdrawalToDay(userId);
            redisString().set(key, corporatePresident + ":" + moneyTrans.size(), getTime(), TimeUnit.SECONDS);
        }
    }

    /**
     * @return java.lang.Long
     * @Date 2024/2/19 11:52
     * @Author Predator
     * @Description 获取当天剩余时间
     **/
    private Long getTime() {
        Calendar cal = Calendar.getInstance();
        cal.add(Calendar.DATE, 1);//这里改为1

        //去掉小时数
        String format = new SimpleDateFormat("yyyy-MM-dd 00:00:00").format(cal.getTime());
        DateTime parse = DateUtil.parse(format, "yyyy-MM-dd HH:mm:ss");

        //获取秒数计算
        return parse.getTime() / 1000 - DateUtil.currentSeconds();
    }


    /**
     * @param userId app端用户id
     * @return java.lang.Integer
     * @Date 2024/2/19 10:58
     * @Author Predator
     * @Description 判断用户是否是工会长
     **/
    private Integer isCorporatePresident(Long userId) {
        //查询app用户关联（后台）用户数据 存在查询id
        SysBackConnectApp sysBackConnectApp = sysBackConnectAppService.getOne(new LambdaQueryWrapper<SysBackConnectApp>().
                eq(SysBackConnectApp::getUserAppId, userId));

        if (ObjectUtil.isNotEmpty(sysBackConnectApp) &&
                //查询工会判断工会是否存在
                ObjectUtil.isNotEmpty(broadcastGuildMapper.selectOne(new LambdaQueryWrapper<BroadcastGuild>().
                        eq(BroadcastGuild::getUserId, sysBackConnectApp.getUserId())))) {

            return 0;
        }
        return 1;
    }

    /**
     * @param value description
     * @return boolean
     * @Date 2024/2/19 10:31
     * @Author Predator
     * @Description 判断检验提现
     **/
    private boolean redisValidate(String value) {
        String[] values = value.split(":");
        if (values.length != 2) {
            return false;
        }
        //检验
        String flag = values[0].trim();
        int count = Integer.parseInt(values[1].trim());
        //判断限制
        // 0工会长标志位  ==> 限制提现3次
        // 1其他         ==> 限制提现1次
        if (("0".equals(flag) && count >= 3) || ("1".equals(flag) && count > 0)) {
            throw new BaseException("提现次数已达上限");
        }

        return true;
    }

    /**
     * @param userId app用户id
     * @return java.lang.String
     * @Date 2024/2/19 10:22
     * @Author Predator
     * @Description 构建key值
     **/
    private String getKey(Long userId) {
        if (ObjectUtil.isEmpty(userId)) {
            log.info("userId传输异常！");
            throw new BaseException("网络异常提现失败！");
        }
        return CacheConstants.WITHDRAWAL_LIMIT + userId;
    }

    /**
     * @return org.springframework.data.redis.core.ValueOperations<java.lang.String, java.lang.String>
     * @Date 2024/2/19 10:24
     * @Author Predator
     * @Description 构建redis使用String工具
     **/
    private ValueOperations<String, String> redisString() {
        return stringRedisTemplate.opsForValue();
    }
}
