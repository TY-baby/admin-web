package com.feitu.common.utils.zego.message;

import lombok.Data;

import java.io.Serializable;

/**
 * ZEGO消息发送实体类
 */
@Data
public class MessageBody implements Serializable {

    private String Message;

    private String ExtendedData;

    private OfflinePush OfflinePush;

    private Long HasReceipt;

}
