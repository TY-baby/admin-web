package com.feitu.broadcast.service;

import com.feitu.broadcast.domain.callback.*;

import java.util.List;

public interface IFeituStreamService {
    void streamCreate(CreateAndCloseStream createStream);

    void streamClose(CreateAndCloseStream closeStream);

    void roomLogin(LoginAndLoginOutRoom loginRoom);

    void roomLoginOut(LoginAndLoginOutRoom loginOutRoom);

    void roomCreate(CreateAndCloseRoom createRoom);

    void roomClose(CreateAndCloseRoom closeRoom);

    List<Long> roomUserStream(Long roomId);

    int communicateLogin(LoginAndLoginOutCallback loginAndLoginOutCallback);

    int insertCall(CallCallback callCreate);

    List<CallCallback> getCallList(Long userId);

    int updateCall(CallCallback callCancel);

    int updateCallAccept(CallCallback callAccept);

    int updateCallReject(CallCallback callReject);

    int updateCallTimeOut(CallCallback callTimeOut);

    boolean hangUp(String userId);

    void updateCallAll(Long userId);

    void delStearm(Long id);
}
