package com.feitu.money.utils;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Component;

@Component
public class AntiDupeCommit {
    @Autowired
    private RedisTemplate redisTemplate;
    public int user(){
        return 1;
    }
}
