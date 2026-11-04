package com.feitu.app.controller;

import cn.hutool.core.util.ObjectUtil;
import com.alibaba.fastjson2.JSONObject;
import com.feitu.common.constant.BaseConstans;
import com.feitu.common.core.domain.AjaxResult;
import com.feitu.common.core.domain.entity.SysUserApp;
import com.feitu.common.core.domain.entity.SysUserInformation;
import com.feitu.common.utils.DateUtils;
import com.feitu.common.utils.SecurityUtils;
import com.feitu.framework.manager.AsyncManager;
import com.feitu.framework.manager.factory.AsyncFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.scheduling.concurrent.ThreadPoolTaskExecutor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.text.SimpleDateFormat;
import java.time.Duration;
import java.util.Map;
import java.util.concurrent.atomic.LongAdder;

/**
 * @Date 2024/3/2 10:06
 * @Author Predator
 * @Description 活跃人数
 **/
@RestController
@RequestMapping("/dailyActivity")
public class AppBriskController {
    @Autowired
    private ThreadPoolTaskExecutor threadPoolTaskExecutor;
    @Autowired
    private RedisTemplate redisTemplate;

    //AsyncManager.me().execute(AsyncFactory.recordLogininfor(username, Constants.LOGIN_SUCCESS, MessageUtils.message("user.login.success")));
    // 进
    /**
     * @return com.feitu.common.core.domain.AjaxResult
     * @Date 2024/3/2 10:08
     * @Author Predator
     * @Description 活跃人数接口
     **/
    @PostMapping
    public AjaxResult advance(@RequestBody String obj) {
        JSONObject object = JSONObject.parseObject(obj);
        SysUserApp sysUserApp = SecurityUtils.getLoginUser().getSysUserApp();
        String phonenumber = sysUserApp.getPhonenumber();
        Integer status1 = Integer.valueOf(object.getString("status"));
        SysUserInformation sysUserInformation = sysUserApp.getSysUserInformation();
        Long userId = sysUserInformation.getId();
        Integer sex = sysUserInformation.getSex();
        String format = new SimpleDateFormat("yyyy-MM-dd").format(DateUtils.getNowDate());
//        redisTemplate.opsForZSet().add(BaseConstans.ON_LINE+format,userId.toString(),sex);
        redisTemplate.opsForHash().put(BaseConstans.ON_LINE + format, userId.toString(), sex);
        if (status1 == 2) {
//            redisTemplate.opsForZSet().remove(BaseConstans.ON_LINE+format,userId.toString());
            redisTemplate.opsForHash().delete(BaseConstans.ON_LINE + format, userId.toString());
        }
        redisTemplate.expire(String.format(BaseConstans.ON_LINE, userId), Duration.ofDays(1));
        AsyncManager.me().execute(AsyncFactory.advance(phonenumber, status1));
        threadPoolTaskExecutor.execute(new Runnable() {
            @Override
            public void run() {
                final LongAdder girlNumber = new LongAdder();
                final LongAdder boyNumber = new LongAdder();
//                String format = new SimpleDateFormat("yyyy-MM-dd").format(DateUtils.getNowDate());
                Map<String, Object> entries = redisTemplate.opsForHash().entries(BaseConstans.ON_LINE + format);
                if (ObjectUtil.isNotEmpty(entries)) {
                    entries.forEach((key, value) -> {
                        if (!key.equals("boy") && !key.equals("girl")) {
                            if (value instanceof Integer && (Integer) value == 0) girlNumber.increment();
                            if (value instanceof Integer && (Integer) value == 1) boyNumber.increment();
                        }
                    });
                }
                redisTemplate.opsForHash().put(BaseConstans.ON_LINE + format, "boy", boyNumber.sum());
                redisTemplate.opsForHash().put(BaseConstans.ON_LINE + format, "girl", girlNumber.sum());
            }
        });
        return AjaxResult.success();
    }
}
