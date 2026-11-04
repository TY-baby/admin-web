package com.feitu.broadcast.mapper;

import java.util.List;
import com.feitu.broadcast.domain.BroadcastMuted;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.feitu.broadcast.domain.vo.BroadcastMutedVo;

/**
 * 禁言记录Mapper接口
 * 
 * @author LJ
 * @date 2023-12-26
 */
public interface BroadcastMutedMapper extends BaseMapper<BroadcastMuted>
{
    /**
     * 查询禁言记录
     * 
     * @param mutedId 禁言记录主键
     * @return 禁言记录
     */
    public BroadcastMuted selectBroadcastMutedByMutedId(Long mutedId);

    /**
     * 查询禁言记录列表
     * 
     * @param broadcastMuted 禁言记录
     * @return 禁言记录集合
     */
    public List<BroadcastMuted> selectBroadcastMutedList(BroadcastMuted broadcastMuted);
    /**
     * 查询禁言记录列表
     *
     * @param broadcastMuted 禁言记录
     * @return 禁言记录集合
     */
    public List<BroadcastMutedVo> mutedList(BroadcastMuted broadcastMuted);
    /**
     * 新增禁言记录
     * 
     * @param broadcastMuted 禁言记录
     * @return 结果
     */
    public int insertBroadcastMuted(BroadcastMuted broadcastMuted);

    /**
     * 修改禁言记录
     * 
     * @param broadcastMuted 禁言记录
     * @return 结果
     */
    public int updateBroadcastMuted(BroadcastMuted broadcastMuted);

    /**
     * 删除禁言记录
     * 
     * @param mutedId 禁言记录主键
     * @return 结果
     */
    public int deleteBroadcastMutedByMutedId(Long mutedId);

    /**
     * 批量删除禁言记录
     * 
     * @param mutedIds 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteBroadcastMutedByMutedIds(Long[] mutedIds);
    /**
     * 根据开播清除禁言表
     * @return
     */
    public int clearByDebutLogId(Long debutLogId);
}
