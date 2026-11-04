package com.feitu.operate.domain.room;

import lombok.Data;

/**
 * \* @author: Predator
 * \* Date: 2023/11/30 19:16
 * \* Description:
 * \  工会测试 数据中心
 */
@Data
public class NumCenter {
    /**
     * 时间key
     */
   private String timeId;
    /**
     * 数量
     */
   private Long num;

    /**
     * 总时长
     */
   private Long time;

    /**
     * 总人数
     */
   private Long numberOfPeople;
}
