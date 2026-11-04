package com.feitu.individuation.utils;

import com.feitu.common.exception.base.BaseException;
import com.feitu.common.result.Result;
import com.feitu.common.utils.redis.RedisUtils;
import com.feitu.individuation.domain.IndividuationGuardianshipPrompt;
import com.feitu.individuation.service.IIndividuationGuardianshipPromptService;
import com.feitu.individuation.service.impl.IndividuationGuardianshipPromptServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Configuration;
import org.springframework.validation.BindingResult;

import static com.feitu.common.constant.NumberConstant.TWO_STRING;
import static com.feitu.common.constant.RedisKeyConstant.GUARDIANSHIP_DURATION;

public class DurationUtils {
    public static Long time;
    //青少年模式写入限制倒计时
    public static Boolean setRedisDuration(Long userId,IIndividuationGuardianshipPromptService igp) {
        if (time==null){
            IndividuationGuardianshipPrompt one = igp.getOne();
            if (one==null) throw new BaseException("开启青少年模式失败，请联系管理员");
            time=one.getDuration() * 60L * 1000L;
        }
        RedisUtils redisUtils = new RedisUtils();
        //value无意义只是占个位置
        boolean set = redisUtils.set(String.format(GUARDIANSHIP_DURATION, userId), TWO_STRING, time);
        return set;
    }
    //判断是否需要做出限制
    public static Boolean isTimeout(Long userId) {
        RedisUtils redisUtils = new RedisUtils();
      return !redisUtils.hasKey(String.format(GUARDIANSHIP_DURATION,userId));

    }
}
