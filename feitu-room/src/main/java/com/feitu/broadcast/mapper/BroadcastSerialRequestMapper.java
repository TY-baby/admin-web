package com.feitu.broadcast.mapper;

import java.util.List;
import com.feitu.broadcast.domain.BroadcastSerialRequest;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.feitu.common.annotation.RedisKeyAnnotation;
import org.apache.ibatis.annotations.Param;

/**
 * 申请麦序Mapper接口
 * 
 * @author LJ
 * @date 2023-11-20
 */
public interface BroadcastSerialRequestMapper extends BaseMapper<BroadcastSerialRequest>
{
    /**
     * 查询申请麦序
     * 
     * @param requestId 申请麦序主键
     * @return 申请麦序
     */
    public BroadcastSerialRequest selectBroadcastSerialRequestByRequestId(@Param("requestId") Long requestId, @Param("guildId") Long guildId);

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
     * 删除申请麦序
     * 
     * @param requestId 申请麦序主键
     * @return 结果
     */
    public int deleteBroadcastSerialRequestByRequestId(Long requestId);

    /**
     * 批量删除申请麦序
     * 
     * @param requestIds 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteBroadcastSerialRequestByRequestIds(Long[] requestIds);

    //判断是否存在申请和是否在麦上
    public List<BroadcastSerialRequest> checkExist(BroadcastSerialRequest broadcastSerialRequest);
    /**
     *获取申请麦序列表
     */
    public List<BroadcastSerialRequest> findByRoomId(@Param("debutLogId") Long debutLogId,@Param("roomId")Long roomId);
}
