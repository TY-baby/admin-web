package com.feitu.treasurebox.domain;

import com.feitu.common.utils.zego.message.MessageBody;
import lombok.Data;

import java.util.List;

@Data
public class SendPeerMessageVO {

    private String FromUserId;

    private List<Long> ToUserId;

    private Long MessageType;

    private Long Priority;

    private MessageBody messageBody;

    private Long SubMsgType;

    private String SearchedContent;

    private Long SenderUnaware;


}
