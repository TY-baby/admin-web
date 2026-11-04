package com.feitu.broadcast.service.impl;

import java.util.List;
        import com.feitu.common.utils.DateUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.feitu.broadcast.mapper.BroadcastCardSendLogMapper;
import com.feitu.broadcast.domain.BroadcastCardSendLog;
import com.feitu.broadcast.service.IBroadcastCardSendLogService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;

/**
 * 热门卡赠送记录Service业务层处理
 *
 * @author LJ
 * @date 2023-11-18
 */
@Service
public class BroadcastCardSendLogServiceImpl extends ServiceImpl<BroadcastCardSendLogMapper, BroadcastCardSendLog> implements IBroadcastCardSendLogService {
    @Autowired
    private BroadcastCardSendLogMapper broadcastCardSendLogMapper;

    /**
     * 查询热门卡赠送记录
     *
     * @param cardSendId 热门卡赠送记录主键
     * @return 热门卡赠送记录
     */
    @Override
    public BroadcastCardSendLog selectBroadcastCardSendLogByCardSendId(Long cardSendId) {
        return broadcastCardSendLogMapper.selectBroadcastCardSendLogByCardSendId(cardSendId);
    }

    /**
     * 查询热门卡赠送记录列表
     *
     * @param broadcastCardSendLog 热门卡赠送记录
     * @return 热门卡赠送记录
     */
    @Override
    public List<BroadcastCardSendLog> selectBroadcastCardSendLogList(BroadcastCardSendLog broadcastCardSendLog) {
        return broadcastCardSendLogMapper.selectBroadcastCardSendLogList(broadcastCardSendLog);
    }

    /**
     * 新增热门卡赠送记录
     *
     * @param broadcastCardSendLog 热门卡赠送记录
     * @return 结果
     */
    @Override
    public int insertBroadcastCardSendLog(BroadcastCardSendLog broadcastCardSendLog) {
            return broadcastCardSendLogMapper.insert(broadcastCardSendLog);
    }

    /**
     * 修改热门卡赠送记录
     *
     * @param broadcastCardSendLog 热门卡赠送记录
     * @return 结果
     */
    @Override
    public int updateBroadcastCardSendLog(BroadcastCardSendLog broadcastCardSendLog) {
        return broadcastCardSendLogMapper.updateBroadcastCardSendLog(broadcastCardSendLog);
    }

    /**
     * 批量删除热门卡赠送记录
     *
     * @param cardSendIds 需要删除的热门卡赠送记录主键
     * @return 结果
     */
    @Override
    public int deleteBroadcastCardSendLogByCardSendIds(Long[] cardSendIds) {
        return broadcastCardSendLogMapper.deleteBroadcastCardSendLogByCardSendIds(cardSendIds);
    }

    /**
     * 删除热门卡赠送记录信息
     *
     * @param cardSendId 热门卡赠送记录主键
     * @return 结果
     */
    @Override
    public int deleteBroadcastCardSendLogByCardSendId(Long cardSendId) {
        return broadcastCardSendLogMapper.deleteBroadcastCardSendLogByCardSendId(cardSendId);
    }
}
