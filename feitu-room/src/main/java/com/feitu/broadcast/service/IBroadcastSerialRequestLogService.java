package com.feitu.broadcast.service;

import java.util.List;

import com.feitu.broadcast.domain.BroadcastSerial;
import com.feitu.broadcast.domain.BroadcastSerialRequest;
import com.feitu.broadcast.domain.BroadcastSerialRequestLog;
import com.baomidou.mybatisplus.extension.service.IService;
import org.springframework.transaction.annotation.Transactional;

/**
 * 申请麦序日志Service接口
 * 
 * @author LJ
 * @date 2023-12-08
 */
public interface IBroadcastSerialRequestLogService extends IService<BroadcastSerialRequestLog>
{
    /**
     * 查询申请麦序日志
     * 
     * @param requestLogId 申请麦序日志主键
     * @return 申请麦序日志
     */
    public BroadcastSerialRequestLog selectBroadcastSerialRequestLogByRequestLogId(Long requestLogId);

    /**
     * 查询申请麦序日志列表
     * 
     * @param broadcastSerialRequestLog 申请麦序日志
     * @return 申请麦序日志集合
     */
    public List<BroadcastSerialRequestLog> selectBroadcastSerialRequestLogList(BroadcastSerialRequestLog broadcastSerialRequestLog);

    /**
     * 新增申请麦序日志
     * 
     * @param broadcastSerialRequestLog 申请麦序日志
     * @return 结果
     */
    public int insertBroadcastSerialRequestLog(BroadcastSerialRequestLog broadcastSerialRequestLog);

    /**
     * 修改申请麦序日志
     * 
     * @param broadcastSerialRequestLog 申请麦序日志
     * @return 结果
     */
    public int updateBroadcastSerialRequestLog(BroadcastSerialRequestLog broadcastSerialRequestLog);

    /**
     * 批量删除申请麦序日志
     * 
     * @param requestLogIds 需要删除的申请麦序日志主键集合
     * @return 结果
     */
    public int deleteBroadcastSerialRequestLogByRequestLogIds(Long[] requestLogIds);

    /**
     * 删除申请麦序日志信息
     * 
     * @param requestLogId 申请麦序日志主键
     * @return 结果
     */
    public int deleteBroadcastSerialRequestLogByRequestLogId(Long requestLogId);

    /**
     * 根据条件查询申请表将结果集写入日志表
     *broadcastSerialRequest
     */
    public int saveLog(BroadcastSerialRequestLog broadcastSerialRequestLog);

    /**
     * 向日志表写入下麦时间
     * @param broadcastSerial
     * @return
     */
    public int downMike(BroadcastSerial broadcastSerial);
}
