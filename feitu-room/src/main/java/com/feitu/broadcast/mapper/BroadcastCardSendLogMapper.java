package com.feitu.broadcast.mapper;

import java.util.List;
import com.feitu.broadcast.domain.BroadcastCardSendLog;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;

/**
 * 热门卡赠送记录Mapper接口
 * 
 * @author LJ
 * @date 2023-11-18
 */
public interface BroadcastCardSendLogMapper extends BaseMapper<BroadcastCardSendLog>
{
    /**
     * 查询热门卡赠送记录
     * 
     * @param cardSendId 热门卡赠送记录主键
     * @return 热门卡赠送记录
     */
    public BroadcastCardSendLog selectBroadcastCardSendLogByCardSendId(Long cardSendId);

    /**
     * 查询热门卡赠送记录列表
     * 
     * @param broadcastCardSendLog 热门卡赠送记录
     * @return 热门卡赠送记录集合
     */
    public List<BroadcastCardSendLog> selectBroadcastCardSendLogList(BroadcastCardSendLog broadcastCardSendLog);

    /**
     * 新增热门卡赠送记录
     * 
     * @param broadcastCardSendLog 热门卡赠送记录
     * @return 结果
     */
    public int insertBroadcastCardSendLog(BroadcastCardSendLog broadcastCardSendLog);

    /**
     * 修改热门卡赠送记录
     * 
     * @param broadcastCardSendLog 热门卡赠送记录
     * @return 结果
     */
    public int updateBroadcastCardSendLog(BroadcastCardSendLog broadcastCardSendLog);

    /**
     * 删除热门卡赠送记录
     * 
     * @param cardSendId 热门卡赠送记录主键
     * @return 结果
     */
    public int deleteBroadcastCardSendLogByCardSendId(Long cardSendId);

    /**
     * 批量删除热门卡赠送记录
     * 
     * @param cardSendIds 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteBroadcastCardSendLogByCardSendIds(Long[] cardSendIds);
}
