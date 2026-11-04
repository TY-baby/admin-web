package com.feitu;

import com.alibaba.fastjson2.JSONObject;
import com.feitu.broadcast.rest.RoomRest;
import com.feitu.common.utils.StreamIdUtil;
import com.feitu.common.utils.redis.RedisUtils;
import com.feitu.common.utils.zego.Rest;
import com.feitu.law.service.ILawSpecialService;
import lombok.extern.slf4j.Slf4j;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.cache.Cache;
import org.springframework.cache.CacheManager;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import java.util.List;
import java.util.Set;

import static com.feitu.broadcast.constant.CacheConstant.ROOM_LINK;
import static com.feitu.common.constant.RedisKeyConstant.SERIAL_REQUEST;
import static com.feitu.common.enums.ActionEnum.*;
import static com.feitu.common.enums.ZegoProductEnum.RTC;

@SpringBootTest(classes = FeiTuApplication.class)
@Slf4j
public class RoomRestTest {
    @Autowired
    private RoomRest roomRest;

    @Autowired
    private Rest rest;
    @Autowired
    private RedisUtils redisUtils;
    @Autowired
    private ILawSpecialService iLawSpecialService;
    @Autowired
    private CacheManager cacheManager;
    @Test
    public void test(){
//        JSONObject json =  rest.requestGet(RTC,CLOSEROOM,"&RoomId=464093");
//        JSONObject json = rest.requestGet(RTC,DELETESTREAM,"&RoomId=464093&UserId=558459&StreamId=464093-558459");
//        System.out.println(json);
//        Long aLong=redisUtils.hdel(String.format(SERIAL_REQUEST,null), "1234");
//        System.out.println(aLong);

        iLawSpecialService.jobSpecial();
    }


}
