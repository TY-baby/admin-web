package com.feitu.common.utils.zego.message;

import lombok.Data;

@Data
public class RequestParamVO {


    private String FromUserId;

    private Long MessageType;

    private MessageBody MessageBody;

    private Long SubMsgType;

    private Long PushType;


}
