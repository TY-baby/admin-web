package com.feitu.operate.domain.room;

import lombok.Data;

import java.util.Date;

/**
 * \* @author: Predator
 * \* Date: 2023/11/30 10:40
 * \* Description:
 * \ 单条直播数据
 */
@Data
public class EffectiveCenter {
    /**
     * 房间id
     */
    private Long roomId;
    /**
     * 用户id
     */
    private Long userId;

    /**
     * 总收听人数(累计人数)
     */
    private Long debutActivePop;

    /**
     * 开始时间
     */
    private Date startTime;
    /**
     * 结束时间
     */
    private Date endTime;
}
