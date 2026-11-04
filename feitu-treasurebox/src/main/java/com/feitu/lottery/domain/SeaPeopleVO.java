package com.feitu.lottery.domain;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;

/**
 * 扭蛋前端传来的参数
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
public class SeaPeopleVO implements Serializable {

    // 玩家选择位置的id集合
    private Long[] ids;

    // 房间id
    private Long liveRoomId;

    // 主播id
    private Long anchorId;


}
