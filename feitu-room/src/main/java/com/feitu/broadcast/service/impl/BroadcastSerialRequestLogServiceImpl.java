package com.feitu.broadcast.service.impl;

import java.util.List;

import com.feitu.broadcast.domain.BroadcastSerial;
import com.feitu.broadcast.domain.BroadcastSerialRequest;
import com.feitu.common.utils.DateUtils;
import com.feitu.common.utils.SecurityUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.feitu.broadcast.mapper.BroadcastSerialRequestLogMapper;
import com.feitu.broadcast.domain.BroadcastSerialRequestLog;
import com.feitu.broadcast.service.IBroadcastSerialRequestLogService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;

/**
 * 申请麦序日志Service业务层处理
 *
 * @author LJ
 * @date 2023-12-08
 */
@Service
public class BroadcastSerialRequestLogServiceImpl extends ServiceImpl<BroadcastSerialRequestLogMapper, BroadcastSerialRequestLog> implements IBroadcastSerialRequestLogService {
    @Autowired
    private BroadcastSerialRequestLogMapper broadcastSerialRequestLogMapper;

    /**
     * 查询申请麦序日志
     *
     * @param requestLogId 申请麦序日志主键
     * @return 申请麦序日志
     */
    @Override
    public BroadcastSerialRequestLog selectBroadcastSerialRequestLogByRequestLogId(Long requestLogId) {
        return broadcastSerialRequestLogMapper.selectBroadcastSerialRequestLogByRequestLogId(requestLogId);
    }

    /**
     * 查询申请麦序日志列表
     *
     * @param broadcastSerialRequestLog 申请麦序日志
     * @return 申请麦序日志
     */
    @Override
    public List<BroadcastSerialRequestLog> selectBroadcastSerialRequestLogList(BroadcastSerialRequestLog broadcastSerialRequestLog) {
        return broadcastSerialRequestLogMapper.selectBroadcastSerialRequestLogList(broadcastSerialRequestLog);
    }

    /**
     * 新增申请麦序日志
     *
     * @param broadcastSerialRequestLog 申请麦序日志
     * @return 结果
     */
    @Override
    public int insertBroadcastSerialRequestLog(BroadcastSerialRequestLog broadcastSerialRequestLog) {
            return broadcastSerialRequestLogMapper.insertBroadcastSerialRequestLog(broadcastSerialRequestLog);
    }

    /**
     * 修改申请麦序日志
     *
     * @param broadcastSerialRequestLog 申请麦序日志
     * @return 结果
     */
    @Override
    public int updateBroadcastSerialRequestLog(BroadcastSerialRequestLog broadcastSerialRequestLog) {
        return broadcastSerialRequestLogMapper.updateBroadcastSerialRequestLog(broadcastSerialRequestLog);
    }

    /**
     * 批量删除申请麦序日志
     *
     * @param requestLogIds 需要删除的申请麦序日志主键
     * @return 结果
     */
    @Override
    public int deleteBroadcastSerialRequestLogByRequestLogIds(Long[] requestLogIds) {
        return broadcastSerialRequestLogMapper.deleteBroadcastSerialRequestLogByRequestLogIds(requestLogIds);
    }

    /**
     * 删除申请麦序日志信息
     *
     * @param requestLogId 申请麦序日志主键
     * @return 结果
     */
    @Override
    public int deleteBroadcastSerialRequestLogByRequestLogId(Long requestLogId) {
        return broadcastSerialRequestLogMapper.deleteBroadcastSerialRequestLogByRequestLogId(requestLogId);
    }
    /**
     * 根据条件查询申请表将结果集写入日志表
     *  broadcastSerialRequest
     * @return 结果
     */
    public int saveLog(BroadcastSerialRequestLog broadcastSerialRequestLog){
        Long createBy= SecurityUtils.getUserId();
        broadcastSerialRequestLog.setCreateBy(createBy);
        return broadcastSerialRequestLogMapper.saveLog(broadcastSerialRequestLog);
    };
    /**
     * 向日志表写入下麦时间
     * @param broadcastSerial
     * @return
     */
    public int downMike(BroadcastSerial broadcastSerial){
        return broadcastSerialRequestLogMapper.downMike(broadcastSerial);
    };
}
