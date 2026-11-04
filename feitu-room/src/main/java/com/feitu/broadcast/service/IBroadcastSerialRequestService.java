package com.feitu.broadcast.service;

import com.feitu.broadcast.domain.BroadcastSerialRequest;
import com.feitu.common.core.domain.AjaxResult;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.List;

/**
 *申请麦序
 *
 *@author LJ
 *@date 2023/11/3
 */
public interface IBroadcastSerialRequestService {
    /**
     * 新增麦序申请
     */
    public Boolean saveRequest(BroadcastSerialRequest broadcastSerialRequest);

    /**
     * 获取申请麦序列表
     */
    public List<BroadcastSerialRequest> findByRoomId(Long debutLogId,Long roomId);
    /**
     * 取消麦序
     *  需要 roomId, userId
     * @param broadcastSerialRequest
     */
    public Long removeByUserId(BroadcastSerialRequest broadcastSerialRequest);
    /**
     * 根据key删除所有参数
     * @param roomId
     * @return
     */
    public Boolean removeAll(Long roomId,Long debutLogId);
    /**
     * 查询申请麦序
     *
     * @param requestId 申请麦序主键
     * @return 申请麦序
     */
    public BroadcastSerialRequest selectBroadcastSerialRequestByRequestId(Long requestId,Long guildId);

    /**
     * 查询申请麦序列表
     *
     * @param broadcastSerialRequest 申请麦序
     * @return 申请麦序集合
     */
    public List<BroadcastSerialRequest> selectBroadcastSerialRequestList(BroadcastSerialRequest broadcastSerialRequest);

    /**
     * 新增申请麦序
     *
     * @param broadcastSerialRequest 申请麦序
     * @return 结果
     */
    public int insertBroadcastSerialRequest(BroadcastSerialRequest broadcastSerialRequest);

    /**
     * 修改申请麦序
     *
     * @param broadcastSerialRequest 申请麦序
     * @return 结果
     */
    public int updateBroadcastSerialRequest(BroadcastSerialRequest broadcastSerialRequest);

    /**
     * 批量删除申请麦序
     *
     * @param requestIds 需要删除的申请麦序主键集合
     * @return 结果
     */
    public int deleteBroadcastSerialRequestByRequestIds(Long[] requestIds);

    /**
     * 删除申请麦序信息
     *
     * @param requestId 申请麦序主键
     * @return 结果
     */
    public int deleteBroadcastSerialRequestByRequestId(Long requestId);
}