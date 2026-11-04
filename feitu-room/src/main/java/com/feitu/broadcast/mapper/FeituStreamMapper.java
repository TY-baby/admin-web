package com.feitu.broadcast.mapper;

import com.feitu.broadcast.domain.callback.*;
import org.apache.ibatis.annotations.Param;

import java.util.List;

public interface FeituStreamMapper {
    int streamCreate(CreateAndCloseStream createStream);

    int streamClose(CreateAndCloseStream closeStream);

    int roomLogin(LoginAndLoginOutRoom loginRoom);

    int roomLoginOut(LoginAndLoginOutRoom loginOutRoom);

    int roomCreate(CreateAndCloseRoom createRoom);

    int roomClose(CreateAndCloseRoom closeRoom);

    List<Long> selectRoomUserStream(Long roomId);

    List<LoginAndLoginOutRoom> selectRoomUser(@Param("userAccount") String userAccount,@Param("roomId") Long roomId);
    int communicateLogin(LoginAndLoginOutCallback loginAndLoginOutCallback);

    int insertCall(CallCallback callCreate);

    CallCallback selectCallList(@Param("userId") String userId,@Param("caller") String caller);

    int updateCall(CallCallback callCallback);

    List<CallCallback> getCallList(@Param("userId") Long userId);

    List<CreateAndCloseStream> selectStreamList(@Param("roomId") Long roomId,@Param("userId") String userId);

    List<CreateAndCloseRoom> selectRoomList(@Param("roomId") Long roomId);
    int updateCallCancel(CallCallback callCancel);

    CallCallback selectHangUp(String userId);

    int updateCallStatus(CallCallback callCallback);

    void updateCallAll(Long userId);
}
