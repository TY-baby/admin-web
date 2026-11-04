package com.feitu.broadcast.service;

import com.feitu.broadcast.domain.BroadcastSerial;
import com.feitu.broadcast.domain.BroadcastSerialRequest;

import java.util.List;
import java.util.Map;

/**
 * 麦序
 *
 * @author LJ
 * @date 2023-10-19
 */
public interface IBroadcastSerialService {
     List<BroadcastSerial> findByRoomId(Long roomId,Long debutLogId);
     int addAll(Long roomId);
     Map<String,String> updateStatus(BroadcastSerial broadcastSerial);
//     String updateStatus(BroadcastSerial broadcastSerial);

     /**
      * 下麦，锁麦
      * @param broadcastSerial
      * @return
      */
     int downMike(BroadcastSerial broadcastSerial);
     /**
      * 根据用户Id和房间id初始化麦序状态
      * broadcastSerialRequest
      * @return
      */
     public int  updateByUserIdAndRoomId(BroadcastSerialRequest broadcastSerialRequest);
     /**
      * 根据用户Id查看用户是否有麦序
      * broadcastSerialRequest
      * @return
      */
     public BroadcastSerial  checkSerialIdByUserId(Long userId);
     /**
      * 踢人
      */
     public String kickoutUser(BroadcastSerial broadcastSerial);
     //根据麦序id 修改麦克风状态
     int updateMikeStatus(BroadcastSerial broadcastSerial);
}
