package com.feitu.broadcast.service;

import com.feitu.broadcast.domain.BroadcastDebutLog;
import com.feitu.broadcast.domain.vo.BroadcastRoomVo;
import com.feitu.common.utils.SecurityUtils;

import java.util.List;

/**
 *开播时间记录表
 *@author LJ
 *@date 2023/11/1
 */
public interface IBroadcastDebutLogService {
    List<Long> selectAllRoom();
    int save(BroadcastDebutLog broadcastDebutLog);
    int updateEndTime(BroadcastDebutLog broadcastDebutLog);
    /**
     * 根据房间号查看房间是否在播
     */
    BroadcastDebutLog findByRoomId(Long roomId);
    BroadcastDebutLog findByDebutLogId(Long debutLogId);

    /**
     * 根据用户id查看开播记录（个播）
     */
    public BroadcastDebutLog findByUserIdDebutLog(Long userId);
    /**
     * 根据用户id查看开播记录（直播）
     */
    public BroadcastDebutLog findByUserIdDebutLogLive(Long userId);

    /**
     * 根据用户id查看房间是否在播
     */
    BroadcastRoomVo findByUserId(Long userId);
    /**
     * 查看用户上传使用的厅播还是个播
     */
    BroadcastRoomVo findNowInfo(Long userId);

}
