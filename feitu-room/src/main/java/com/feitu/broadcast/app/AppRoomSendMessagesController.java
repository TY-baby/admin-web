package com.feitu.broadcast.app;

import com.feitu.broadcast.service.server.RoomSendMessagesServer;
import com.feitu.common.core.controller.BaseController;
import com.feitu.common.core.domain.AjaxResult;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * \* @Author: Predator
 * \* @Date: 2024/2/27 17:58
 * \* @Description: 房间发送消息
 * \
 */
@RequestMapping("/app/room")
@RestController
public class AppRoomSendMessagesController extends BaseController {

    @Autowired
    private RoomSendMessagesServer roomSendMessagesServer;


    @PutMapping("/send")
    public AjaxResult send(String roomId, String context) {
        return roomSendMessagesServer.send(roomId, context) ? success() : error();
    }
}
