package com.feitu.broadcast.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.feitu.broadcast.domain.BroadcastDebutLog;
import com.feitu.broadcast.domain.vo.BroadcastRoomVo;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.math.BigDecimal;
import java.util.List;

/**
 *开播时间记录表
 *@author LJ
 *@date 2023/11/1
 */
@Mapper
public interface BroadcastDebutLogMapper extends BaseMapper<BroadcastDebutLog> {
    /**
     * 根据房间号查看房间是否在播
     */
    BroadcastDebutLog findByRoomId(Long roomId);
    /**
     * 根据用户id查看房间是否在播
     */
    public BroadcastRoomVo findByUserId(Long userId);
    /**
     * 根据用户id查看开播记录
     */
    public BroadcastDebutLog findByUserIdDebutLog(Long userId);
    /**
     * 根据用户id查看开播记录（直播）
     */
    public BroadcastDebutLog findByUserIdDebutLogLive(Long userId);
    /**
     * 查看用户上传使用的厅播还是个播
     */
    BroadcastRoomVo findNowInfo(Long userId);
    int selectChram(@Param("anchorId") Long anchorId, @Param("debutLogId") Long debutLogId);
    int selectContribute(@Param("userId") Long userId,@Param("debutLogId") Long debutLogId);
    void insertChram(@Param("debutLogId") Long debutLogId,@Param("aLong") Long aLong,@Param("bigDecimal") BigDecimal bigDecimal);
    void insertContribute(@Param("debutLogId") Long debutLogId,@Param("aLong") Long aLong,@Param("bigDecimal") BigDecimal bigDecimal);

    BroadcastDebutLog findByDebutLogId(Long debutLogId);

    Long findRoomUserId(Long debutLogId);

    List<Long> selectAllRoom();
}
