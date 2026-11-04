package com.feitu.broadcast.service.impl;


import com.feitu.broadcast.domain.BroadcastDebutLog;
import com.feitu.broadcast.domain.BroadcastSerial;
import com.feitu.broadcast.domain.callback.*;
import com.feitu.broadcast.mapper.BroadcastDebutLogMapper;
import com.feitu.broadcast.mapper.FeituStreamMapper;
import com.feitu.broadcast.rest.RoomRest;
import com.feitu.broadcast.service.IBroadcastSerialService;
import com.feitu.broadcast.service.IFeituStreamService;
import com.feitu.common.utils.DateUtils;
import com.feitu.common.utils.SnowFlakeUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;
import java.util.Objects;

@Service
public class FeituStreamServiceImpl implements IFeituStreamService {
    @Autowired
    private FeituStreamMapper feituStreamMapper;
//    @Autowired
//    private GiftGiftMapper giftGiftMapper;
    @Autowired
    private BroadcastDebutLogMapper broadcastDebutLogMapper;
    @Autowired
    private RoomRest roomRest;
    @Autowired
    private IBroadcastSerialService broadcastSerialService;

    @Override
    public void streamCreate(CreateAndCloseStream createStream) {
        System.out.println(createStream);
        if (createStream.getRtmp_url() != null) {
            createStream.setRtmpUrl(createStream.getRtmp_url().toString());
        }
        if (createStream.getHls_url() != null) {
            createStream.setHlsUrl(createStream.getHls_url().toString());
        }
        if (createStream.getHdl_url() != null) {
            createStream.setHdlUrl(createStream.getHdl_url().toString());
        }
        if (createStream.getPic_url() != null) {
            createStream.setPicUrl(createStream.getPic_url().toString());
        }
        createStream.setStatus(1);//1是开启流，0是关闭流
        feituStreamMapper.streamCreate(createStream);
    }

    @Override
    public void streamClose(CreateAndCloseStream closeStream) {
        List<CreateAndCloseStream> createAndCloseStreams = feituStreamMapper.selectStreamList(closeStream.getRoom_id(), closeStream.getUser_id());
        CreateAndCloseStream createAndCloseStream = createAndCloseStreams.get(createAndCloseStreams.size() - 1);
        if (Objects.isNull(createAndCloseStream.getDestroy_timemillis())) {
            closeStream.setId(createAndCloseStream.getId());
            closeStream.setStatus(0);
            feituStreamMapper.streamClose(closeStream);
        }
    }

    @Override
    public void roomLogin(LoginAndLoginOutRoom loginRoom) {
//        LoginAndLoginOutRoom loginAndLoginOutRoom = feituStreamMapper.selectRoomUser(loginRoom.getUser_account(),loginRoom.getRoom_id());
        System.out.println(loginRoom);
        loginRoom.setStatus(1);
        feituStreamMapper.roomLogin(loginRoom);
        // 登录房间，将数据初始化
        BroadcastDebutLog byRoomId = broadcastDebutLogMapper.findByRoomId(Long.valueOf(loginRoom.getRoom_id()));
        //        contribute.setDebutLogId(messageDTO.getGiftDTO().getDebutLogId());
        //        contribute.setUserId(messageDTO.getUserId());
        //        contribute.setUserNickName(messageDTO.getUser().getNickName());
        //        contribute.setUserAvatar(messageDTO.getUser().getAvatar());
        //        contribute.setContributeSum(messageDTO.getGiftMultiply());

        BigDecimal bigDecimal = new BigDecimal(0);
        int i = broadcastDebutLogMapper.selectChram(Long.valueOf(loginRoom.getUser_account()), byRoomId.getDebutLogId());
        int i1 = broadcastDebutLogMapper.selectContribute(Long.valueOf(loginRoom.getUser_account()), byRoomId.getDebutLogId());
        if(i<=0){
            broadcastDebutLogMapper.insertChram(byRoomId.getDebutLogId(),Long.valueOf(loginRoom.getUser_account()),bigDecimal); // 初始化魅力数据
        }
        if(i1<=0){
            broadcastDebutLogMapper.insertContribute(byRoomId.getDebutLogId(),Long.valueOf(loginRoom.getUser_account()),bigDecimal); // 初始化贡献数据
        }



//        int i =  Objects.isNull(loginAndLoginOutRoom) ? feituStreamMapper.roomLogin(loginRoom) : feituStreamMapper.roomLoginOut(loginRoom);
    }

    @Override
    public void roomLoginOut(LoginAndLoginOutRoom loginOutRoom) {
        List<LoginAndLoginOutRoom> loginAndLoginOutRoom = feituStreamMapper.selectRoomUser(loginOutRoom.getUser_account(), loginOutRoom.getRoom_id());
        System.out.println(loginOutRoom);
        LoginAndLoginOutRoom loginAndLoginOutRoom1 = loginAndLoginOutRoom.get(loginAndLoginOutRoom.size() - 1);
        if (Objects.isNull(loginAndLoginOutRoom1.getLogout_time())) {
            loginOutRoom.setId(loginAndLoginOutRoom1.getId());
            loginOutRoom.setStatus(0);
            feituStreamMapper.roomLoginOut(loginAndLoginOutRoom1);
        }

    }

    @Override
    public void roomCreate(CreateAndCloseRoom createRoom) {
        System.out.println(createRoom);
        createRoom.setStatus(1);
        feituStreamMapper.roomCreate(createRoom);
    }

    @Override
    public void roomClose(CreateAndCloseRoom closeRoom) {
        List<CreateAndCloseRoom> createAndCloseRooms = feituStreamMapper.selectRoomList(closeRoom.getRoom_id());
        CreateAndCloseRoom createAndCloseRoom = createAndCloseRooms.get(createAndCloseRooms.size() - 1);
        if (Objects.isNull(createAndCloseRoom.getRoom_close_time())) {
            closeRoom.setId(createAndCloseRoom.getId());
            closeRoom.setStatus(0);
            feituStreamMapper.roomClose(closeRoom);
        }
        System.out.println(closeRoom);
    }

    @Override
    public List<Long> roomUserStream(Long roomId) {
        List<Long> longs = feituStreamMapper.selectRoomUserStream(roomId);
        return longs;
    }

    @Override
    public int communicateLogin(LoginAndLoginOutCallback loginAndLoginOutCallback) {
        if (loginAndLoginOutCallback.getLogin_time() == 0) {
            loginAndLoginOutCallback.setLogin_time(null);
        }
        if (loginAndLoginOutCallback.getLogout_time() == 0) {
            loginAndLoginOutCallback.setLogout_time(null);
        }
        if (loginAndLoginOutCallback.getOffline_time() == 0) {
            loginAndLoginOutCallback.setOffline_time(null);
        }
        return feituStreamMapper.communicateLogin(loginAndLoginOutCallback);
    }

    @Override
    public int insertCall(CallCallback callCreate) {
        for (String userId : callCreate.getUser_ids()) {
            callCreate.setUser_id(userId);
        }
        CallCallback callCallback = feituStreamMapper.selectCallList(callCreate.getUser_id(), callCreate.getCaller());
        int i = 0;
        callCreate.setStatus(1);
        if (Objects.isNull(callCallback)) {
            i = feituStreamMapper.insertCall(callCreate);
        } else {
            i = feituStreamMapper.updateCall(callCreate);
        }
        return i;
    }

    @Override
    public List<CallCallback> getCallList(Long userId) {
        return feituStreamMapper.getCallList(userId);
    }

    @Override
    public int updateCall(CallCallback callCancel) {
        callCancel.setStatus(0);
        return feituStreamMapper.updateCallCancel(callCancel);
    }

    @Override
    public int updateCallAccept(CallCallback callAccept) {
        callAccept.setStatus(2);
        return feituStreamMapper.updateCallCancel(callAccept);
    }

    @Override
    public int updateCallReject(CallCallback callReject) {
        callReject.setStatus(3);
        return feituStreamMapper.updateCallCancel(callReject);
    }

    @Override
    public int updateCallTimeOut(CallCallback callTimeOut) {
        callTimeOut.setStatus(4);
        return feituStreamMapper.updateCallCancel(callTimeOut);
    }

    @Override
    public boolean hangUp(String callId) {
        CallCallback callCallback = feituStreamMapper.selectHangUp(callId);
        if (callCallback.getStatus() == 2) {
            callCallback.setStatus(0);
            feituStreamMapper.updateCallStatus(callCallback);
            return true;
        } else {
            return false;
        }
    }

    @Override
    public void updateCallAll(Long userId) {
        feituStreamMapper.updateCallAll(userId);
    }

    @Override
    public void delStearm(Long id) {
        BroadcastSerial broadcastSerial = broadcastSerialService.checkSerialIdByUserId(id);
        if(Objects.nonNull(broadcastSerial)){
            Long roomId = broadcastSerial.getRoomId();
            roomRest.deleteStream(roomId,id);
        }
    }


}
