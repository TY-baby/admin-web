package com.feitu.common.utils.jigou.rtc.dto.param.roommessages;

import lombok.Data;

/**
 * \* @Author: Predator
 * \* @Date: 2024/2/27 17:09
 * \* @Description: 发送消息体对象
 */
@Data
public class RoomMessage {

    /**房间ID*/
    private String roomId;

    /**发送人ID*/
    private String userId;

    /**发送者用户昵称*/
    private String nickName;

    /**消息类型*/
    private Integer messageCategory;

    /**发送消息体*/
    private String messageContent;

    public RoomMessage(){}


    public RoomMessage(String roomId,String userId,String nickName,String messageContent){
        this.roomId = roomId;
        this.userId = userId;
        this.nickName = nickName;
        this.messageCategory = 2;
        this.messageContent = messageContent;
    }

}
