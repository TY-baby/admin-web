package com.feitu.broadcast.service.server;

import com.feitu.common.utils.SecurityUtils;
import com.feitu.common.utils.jigou.rtc.RtcWebClientUtils;
import com.feitu.common.utils.jigou.rtc.dto.param.roommessages.RoomMessage;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

/**
 * \* @Author: Predator
 * \* @Date: 2024/2/27 18:09
 * \* @Description:
 * \ 房间发送消息服务
 */
@Service
public class RoomSendMessagesServer {

    @Autowired
    private RtcWebClientUtils rtcWebClientUtils;

    /**
     * @param roomId 房间ID
     * @param context 发送文本内容
     * @return boolean
     * @Date 2024/2/27 18:10
     * @Author Predator
     * @Description 用户房间发送消息
     **/
    public boolean send(String roomId, String context) {
        return rtcWebClientUtils.sendRoomMessages(
                new RoomMessage(roomId,
                        SecurityUtils.getUserId().toString(),
                        SecurityUtils.getLoginUser().getSysUserApp().getSysUserInformation().getNickName(),
                        context));
    }
}
