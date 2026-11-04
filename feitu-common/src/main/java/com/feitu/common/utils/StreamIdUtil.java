package com.feitu.common.utils;

/**
 * 生成流id
 */
public class StreamIdUtil {
    /**
     * 获取流id
     * @param roomId 房间id
     * @param userId 用户id
     * @return
     */
    public static String getStreamId(Long roomId,Long userId){
        return String.format("%s-%s",roomId,userId);
    }
}
