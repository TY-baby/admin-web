package com.feitu.broadcast.service.impl;

import com.feitu.broadcast.domain.BroadcastSerial;
import com.feitu.broadcast.domain.BroadcastSerialRequest;
import com.feitu.broadcast.domain.BroadcastSerialRequestLog;
import com.feitu.broadcast.mapper.BroadcastSerialMapper;
import com.feitu.broadcast.mapper.BroadcastSerialRequestMapper;
import com.feitu.broadcast.service.IBroadcastSerialRequestLogService;
import com.feitu.broadcast.service.IBroadcastSerialRequestService;
import com.feitu.broadcast.utils.ResultUtiles;
import com.feitu.common.exception.base.BaseException;
import com.feitu.common.exception.base.TransactionalExcepion;
import com.feitu.common.utils.SecurityUtils;
import com.feitu.common.utils.bean.MyBeanUtils;
import com.feitu.common.utils.redis.RedisUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Set;

import static com.feitu.broadcast.constant.BaseConstans.REQUES_MESS_1;
import static com.feitu.broadcast.constant.BaseConstans.REQUES_MESS_2;
import static com.feitu.broadcast.constant.CURDConstant.UPDATE;
import static com.feitu.common.constant.NumberConstant.*;
import static com.feitu.common.constant.RedisKeyConstant.SERIAL_REQUEST;


/**
 * 申请麦序
 *
 * @author LJ
 * @date 2023/11/3
 */
@Service
public class BroadcastSerialRequestServiceImpl implements IBroadcastSerialRequestService {
    @Autowired
    private BroadcastSerialMapper broadcastSerialMapper;
    @Autowired
    private BroadcastSerialRequestMapper broadcastSerialRequestMapper;
    @Autowired
    private IBroadcastSerialRequestLogService broadcastSerialRequestLogService;
    @Autowired
    private RedisUtils redisUtils;

    @Override
//    @RedisKeyAnnotation()
    public Boolean saveRequest(BroadcastSerialRequest broadcastSerialRequest) {
        Long userId = SecurityUtils.getUserId();
        Long roomId = broadcastSerialRequest.getRoomId();
        String roomIdKey = String.format(SERIAL_REQUEST,roomId);
        //判断是否存在申请和是否在麦上
        List<BroadcastSerialRequest> list = broadcastSerialRequestMapper.checkExist(broadcastSerialRequest);
        if (list != null) list.stream().forEach(l -> {
            if (l.getRequestId() != null) throw new BaseException(REQUES_MESS_1);
            if (l.getSerialId() != null) throw new BaseException(String.format(REQUES_MESS_2, l.getRoomId()));
        });
        Boolean result;

        //redis操作麦序逻辑（已废弃）
        if (redisUtils.hHasKey(roomIdKey,userId.toString()))throw new BaseException(REQUES_MESS_1);
        //获取用户头像
        String avatar=SecurityUtils.getLoginUser().getSysUserApp().getSysUserInformation().getAvatar();
        if (avatar!=null) broadcastSerialRequest.setAvatar(avatar);
        //获取用户昵称
        String nickName = SecurityUtils.getLoginUser().getSysUserApp().getSysUserInformation().getNickName();
        if (nickName!=null) broadcastSerialRequest.setUserName(nickName);
        broadcastSerialRequest.setUserId(userId);
        result=redisUtils.hset(roomIdKey,userId.toString(), broadcastSerialRequest);
        if(!result) throw new BaseException("申请麦序失败");
        // 添加申请记录
        BroadcastSerialRequest bsr =
                new BroadcastSerialRequest(roomId, userId, broadcastSerialRequest.getSerialId());
        result  = broadcastSerialRequestMapper.insert(bsr)== 0 ? false : true;
        return result;
    }

    /**
     * 获取申请麦序列表
     */
    @Override
//    @RedisKeyAnnotation()
    public List<BroadcastSerialRequest> findByRoomId(Long debutLogId, Long roomId) {
        //redis操作麦序逻辑（已废弃）
        List<BroadcastSerialRequest> list = new ArrayList<>();
        Map<Object, Object> hmget = redisUtils.hmget(String.format(SERIAL_REQUEST,roomId));
        Set<Object> keySet=hmget.keySet();
        //判断申请表的人是否在麦序上
        List<BroadcastSerial> byRoomId = broadcastSerialMapper.findByRoomId(roomId, debutLogId);
        for(Object key: keySet){
            BroadcastSerialRequest b = (BroadcastSerialRequest) hmget.get(key);
            Boolean is=Boolean.TRUE;
            //判断用户是否在麦序表或申请表中同时存在
            for (BroadcastSerial bi : byRoomId) {
                if (bi.getUserId()!=null &&  b.getUserId() == bi.getUserId()){
                    //移除redis中的申请
                    redisUtils.hdel(key.toString(), b.getUserId().toString());
                    //不加入申请列表中
                    is=Boolean.FALSE;
                }
            }
           if (is)list.add(b);
        }
        return list;
        //操作数据库
//        return broadcastSerialRequestMapper.findByRoomId(debutLogId, roomId);

    }

    @Override
//    @RedisKeyAnnotation()
    @Transactional
    public Long removeByUserId(BroadcastSerialRequest broadcastSerialRequest) {
        Long roomId = broadcastSerialRequest.getRoomId();
        Long userId = broadcastSerialRequest.getUserId();
        Long debutLogId = broadcastSerialRequest.getDebutLogId();
        Long aLong=ZERO_LONG;
        if (roomId!=null && userId != null) aLong= redisUtils.hdel(String.format(SERIAL_REQUEST,roomId), userId.toString());
        BroadcastSerialRequestLog broadcastSerialRequestLog = MyBeanUtils.entityListToVO(broadcastSerialRequest, BroadcastSerialRequestLog.class);
        //插入申请日志表
        broadcastSerialRequestLogService.saveLog(broadcastSerialRequestLog);
        //删除申请表数据
//        int delete = broadcastSerialRequestMapper.delete(
//                new LambdaQueryWrapper<BroadcastSerialRequest>()
//                        .eq(BroadcastSerialRequest::getRoomId, roomId)
//                        .eq(debutLogId!=null,BroadcastSerialRequest::getDebutLogId, debutLogId)
//                        .eq(BroadcastSerialRequest::getUserId, userId)
//        );
//        return new Long(delete);
        //redis操作麦序逻辑（已废弃）
//        if (aLong==ZERO) throw new BaseException(SERIAL_MESS_4);
        return aLong;
    }

    /**
     * 根据key删除所有参数
     *
     * @param roomId
     * @return
     */
    @Transactional
    public Boolean removeAll(Long roomId,Long debutLogId) {
        // 根据roomId初始化麦序状态
        BroadcastSerial broadcastSerial = new BroadcastSerial();
        broadcastSerial.setSerialStatus(ZERO_STRING);
        broadcastSerial.setRoomId(roomId);
        broadcastSerial.setMikeStatus(ZERO_STRING);
        try {
          broadcastSerialMapper.updateByRoomId(broadcastSerial);
        } catch (TransactionalExcepion transactionalExcepion) {
            transactionalExcepion.printStackTrace();
        }
        //redis逻辑已废弃
        //清空redis数据
        return redisUtils.delete(String.format(SERIAL_REQUEST,roomId));
        //清空麦序
//        int delete = broadcastSerialRequestMapper.delete(
//                new LambdaQueryWrapper<BroadcastSerialRequest>()
//                        .eq(BroadcastSerialRequest::getRoomId, roomId)
//                        .eq(debutLogId!=null,BroadcastSerialRequest::getDebutLogId, debutLogId)
//        );
//        return delete==0?false:true;
    }

    /**
     * 查询申请麦序
     *
     * @param requestId 申请麦序主键
     * @return 申请麦序
     */
    @Override
    public BroadcastSerialRequest selectBroadcastSerialRequestByRequestId(Long requestId, Long guildId) {
        return broadcastSerialRequestMapper.selectBroadcastSerialRequestByRequestId(requestId, guildId);
    }

    /**
     * 查询申请麦序列表
     *
     * @param broadcastSerialRequest 申请麦序
     * @return 申请麦序
     */
    @Override
    public List<BroadcastSerialRequest> selectBroadcastSerialRequestList(BroadcastSerialRequest broadcastSerialRequest) {
        return broadcastSerialRequestMapper.selectBroadcastSerialRequestList(broadcastSerialRequest);
    }

    /**
     * 新增申请麦序
     *
     * @param broadcastSerialRequest 申请麦序
     * @return 结果
     */
    @Override
    public int insertBroadcastSerialRequest(BroadcastSerialRequest broadcastSerialRequest) {
        return broadcastSerialRequestMapper.insertBroadcastSerialRequest(broadcastSerialRequest);
    }

    /**
     * 修改申请麦序
     *
     * @param broadcastSerialRequest 申请麦序
     * @return 结果
     */
    @Override
    public int updateBroadcastSerialRequest(BroadcastSerialRequest broadcastSerialRequest) {
        return broadcastSerialRequestMapper.updateBroadcastSerialRequest(broadcastSerialRequest);
    }

    /**
     * 批量删除申请麦序
     *
     * @param requestIds 需要删除的申请麦序主键
     * @return 结果
     */
    @Override
    public int deleteBroadcastSerialRequestByRequestIds(Long[] requestIds) {
        return broadcastSerialRequestMapper.deleteBroadcastSerialRequestByRequestIds(requestIds);
    }

    /**
     * 删除申请麦序信息
     *
     * @param requestId 申请麦序主键
     * @return 结果
     */
    @Override
    public int deleteBroadcastSerialRequestByRequestId(Long requestId) {
        return broadcastSerialRequestMapper.deleteBroadcastSerialRequestByRequestId(requestId);
    }

}
