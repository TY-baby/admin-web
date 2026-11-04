package com.feitu.lottery.domain;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

/**
 * 塔罗牌前端传来的参数封装
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
public class MagicParmVO {

    // 装有玩家选择位置的id的集合
    private List<Integer> ids;

    // 房间id
    private Long liveRoomId;

    // 主播id
    private Long anchorId;

}
