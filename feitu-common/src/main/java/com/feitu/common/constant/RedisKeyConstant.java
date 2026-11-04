package com.feitu.common.constant;
/**
 *
 *@author LJ
 *@date 2023/11/3
 */
public class RedisKeyConstant {
    public static final String  SERIAL_REQUEST = "SERIAL_REQUEST:%s";//申请麦序
    public static final String  ROOM_COUNT ="ROOM_COUNT:%s";//直播结束统计
    public static final String  ROOM_NUMBER ="ROOM_NUMBER:%s";//房间
    public static final String  ROOM_PEOPLE_INFO ="ROOM_PEOPLE_INFO:%s";//房间内用户信息
    public static final String  ROOM_NUMBER_OF_PEOPLE ="ROOM_NUMBER_OF_PEOPLE";//房间内人数
    public static final long  ROOM_COUNT_TIME =259200l;//直播结束统计(3天) 值为0表示永久不失效
    public static final String  VISITOR_NUMBER ="VISITOR_NUMBER";//访客累计数
    public static final String  REAL_NUMBER ="REAL_NUMBER_%s";//在线人数
    public static final String  GIFT_NUMBER ="GIFT_NUMBER";//收礼统计
    public static final String  HIST_SEARCH ="HIST_SEARCH:";//历史搜索记录
    public static final String  GUARDIANSHIP_DURATION ="GUARDIANSHIP_DURATION_%s";//青少年时间限制

    public static final String GIFT_REDIS_BILLBOARD = "GIFT_BILLBOARD:";
    public static final String GIFT_REDIS_CONTRIBUTION = "GIFT_CONTRIBUTION";

}
