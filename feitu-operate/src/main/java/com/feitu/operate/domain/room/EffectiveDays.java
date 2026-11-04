package com.feitu.operate.domain.room;

import lombok.Data;

import java.util.Date;

/**
 * \* @author: Predator
 * \* Date: 2023/11/29 15:08
 * \* Description:
 * \ 查询 用户   有效天数数据
 */
@Data
public class EffectiveDays {
    /**
     * 开始时间
     */
    private Date startTime;
    /**
     * 结束时间
     */
    private Date endTime;
    /**
     * 用户id
     */
    private Long userId;
}
