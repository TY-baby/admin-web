package com.feitu.broadcast.service.impl;

import com.feitu.broadcast.domain.BroadcastDebutLog;
import com.feitu.broadcast.domain.BroadcastRoom;
import com.feitu.broadcast.domain.vo.BroadcastRoomVo;
import com.feitu.broadcast.mapper.BroadcastDebutLogMapper;
import com.feitu.broadcast.rest.RoomRest;
import com.feitu.broadcast.service.IBroadcastDebutLogService;
import com.feitu.broadcast.service.IBroadcastMutedService;
import com.feitu.broadcast.service.IBroadcastRoomService;
import com.feitu.broadcast.service.IBroadcastSerialRequestService;
import com.feitu.broadcast.utils.ResultUtiles;
import com.feitu.common.exception.base.BaseException;
import com.feitu.common.exception.base.TransactionalExcepion;
import com.feitu.common.utils.cache.CacheUtils;
import com.feitu.common.utils.redis.RedisUtils;
import com.feitu.common.utils.ConversionTypeUtiles;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.List;

import static com.feitu.broadcast.constant.BaseConstans.*;
import static com.feitu.broadcast.constant.CURDConstant.DELETE;
import static com.feitu.broadcast.constant.CURDConstant.UPDATE;
import static com.feitu.broadcast.constant.CacheConstant.ROOM_LINK;
import static com.feitu.common.constant.NumberConstant.*;
import static com.feitu.common.constant.BaseConstans.BaseGift.GIFT_REDIS_BILLBOARD;
import static com.feitu.common.constant.RedisKeyConstant.*;

/**
 * 开播时间记录表
 *
 * @author LJ
 * @date 2023/11/1
 */
@Service
@Slf4j
public class BroadcastDebutLogImpl implements IBroadcastDebutLogService {
    @Autowired
    private BroadcastDebutLogMapper broadcastDebutLogMapper;

    @Autowired
    private IBroadcastRoomService iBroadcastRoomService;
    @Autowired
    private IBroadcastSerialRequestService iBroadcastSerialRequestService;
    @Autowired
    private RedisUtils redisUtils;
    @Autowired
    private RoomRest roomRest;
    @Autowired
    private IBroadcastMutedService broadcastMutedService;
    @Autowired
    private CacheUtils cacheUtils;


    @Override
    public List<Long> selectAllRoom() {
        return broadcastDebutLogMapper.selectAllRoom();
    }

    /**
     * 创建房间
     *
     * @param broadcastDebutLog
     * @return
     */
    @Override
    public int save(BroadcastDebutLog broadcastDebutLog) {
        broadcastDebutLog.setRoomId(broadcastDebutLog.getRoomId());
        broadcastDebutLog.setNoticeStatus(broadcastDebutLog.getNoticeStatus());
        broadcastDebutLog.setDebutStatus(ZERO_STRING);
        return broadcastDebutLogMapper.insert(broadcastDebutLog);
    }

    @Override
    @Transactional
    public int updateEndTime(BroadcastDebutLog broadcastDebutLog) {
        cacheUtils.clears(ROOM_LINK);
        Long debutLogId = broadcastDebutLog.getDebutLogId();
        String key =String.format(ROOM_COUNT, debutLogId);
        //魅力值key
        String key1 = GIFT_REDIS_BILLBOARD + debutLogId;
        String key2 = String.format(ROOM_NUMBER,debutLogId);
        //获取访客累计数
//        if (!redisUtils.hHasKey(key,VISITOR_NUMBER))throw new BaseException(DEBUT_MESS_2);
//        broadcastDebutLog.setDebutActivePop(redisUtils.hget(key,VISITOR_NUMBER)) ;
        BigDecimal hget = new BigDecimal(ZERO);
        int i = 0;
        //收礼统计
        try {
            if (!redisUtils.hHasKey(key, GIFT_NUMBER))
                log.info(DEBUT_MESS_3, debutLogId);
            else {
                Object o = redisUtils.hget(key, GIFT_NUMBER);
                hget = ConversionTypeUtiles.getBigDecimal(o);
            }

            broadcastDebutLog.setDebutIncome((hget));
            broadcastDebutLog.setDebutStatus(ONE_STRING);
            Long userId = broadcastDebutLogMapper.findRoomUserId(debutLogId);
            ResultUtiles.resultNumber(broadcastDebutLogMapper.updateById(broadcastDebutLog), UPDATE);
            //根据开播清除禁言表
            broadcastMutedService.clearByDebutLogId(debutLogId);

            //修改热门状态
            BroadcastRoom br = new BroadcastRoom();
            br.setRoomId(broadcastDebutLog.getRoomId());
            br.setRoomActive(ZERO_STRING);
            i = ResultUtiles.resultNumber(iBroadcastRoomService.updateById(br), UPDATE);

            //清空麦序
            if (!ZERO_STRING.equals(broadcastDebutLog.getRoomType()))
              iBroadcastSerialRequestService.removeAll(broadcastDebutLog.getRoomId(), broadcastDebutLog.getDebutLogId());
            //删除流
            roomRest.closeRoom(broadcastDebutLog.getRoomId(),userId);
        } catch (TransactionalExcepion transactionalExcepion) {
            log.error(String.format(DEBUT_MESS_4, debutLogId));
            transactionalExcepion.printStackTrace();
        } finally {
            redisUtils.del(key, key1,key2);
        }
        return i;
    }

    /**
     * 根据房间号查看房间是否在播
     */
    @Override
    public BroadcastDebutLog findByRoomId(Long roomId) {
        return broadcastDebutLogMapper.findByRoomId(roomId);
    }

    @Override
    public BroadcastDebutLog findByDebutLogId(Long debutLogId) {
        return broadcastDebutLogMapper.findByDebutLogId(debutLogId);
    }

    /**
     * 根据用户id查看开播记录
     */
    public BroadcastDebutLog findByUserIdDebutLog(Long userId) {
        return broadcastDebutLogMapper.findByUserIdDebutLog(userId);
    }

    ;

    /**
     * 根据用户id查看开播记录（直播）
     */
    public BroadcastDebutLog findByUserIdDebutLogLive(Long userId) {
        return broadcastDebutLogMapper.findByUserIdDebutLogLive(userId);
    }

    ;

    /**
     * 根据用户id查看房间是否在播
     */
    public BroadcastRoomVo findByUserId(Long userId) {
        return broadcastDebutLogMapper.findByUserId(userId);
    }

    /**
     * 查看用户上传使用的厅播还是个播
     */
    public BroadcastRoomVo findNowInfo(Long userId) {
        return broadcastDebutLogMapper.findNowInfo(userId);
    }
}
