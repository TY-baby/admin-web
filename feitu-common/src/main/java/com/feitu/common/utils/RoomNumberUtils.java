package com.feitu.common.utils;

import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Component;

import javax.annotation.Resource;

/**
 * \* @Author: Predator
 * \* @Date: 2024/2/17 17:45
 * \* @Description:
 * \ 统计房间人数工具类
 */
@Component
public class RoomNumberUtils {

    @Resource
    RedisTemplate<String, Object> redisTemplate;

    //房间人数统计前缀
    private static final String ROOM_ACCUMULATE_NUMBER = "room_accumulate_number: ";

    /**
     * @param roomId 房间id
     * @param userId 用户id
     * @Date 2024/2/17 17:50
     * @Author Predator
     * @Description 添加累计人数
     **/
    public void add(Long roomId, Long userId) {
        redisTemplate.opsForHyperLogLog().add(ROOM_ACCUMULATE_NUMBER + roomId, userId);
    }

    /**
     * @param roomId 房间id
     * @return java.lang.Long
     * @Date 2024/2/17 17:53
     * @Author Predator
     * @Description 获取累计人数
     **/
    public Long getSize(Long roomId) {
        return redisTemplate.opsForHyperLogLog().size(ROOM_ACCUMULATE_NUMBER + roomId);
    }

    /**
     * @param roomId 房间id
     * @return java.lang.Long
     * @Date 2024/2/17 17:54
     * @Author Predator
     * @Description 清空累计人数的房间id, 并返回房间累计人数
     **/
    public Long cleanUp(Long roomId) {
        Long size = getSize(roomId);
        redisTemplate.opsForHyperLogLog().delete(ROOM_ACCUMULATE_NUMBER + roomId);
        return size;
    }

}
