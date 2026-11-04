package com.feitu.treasurebox.domain;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class SessionListDTO implements Serializable {

    /** 会话id */
    private String conversationId;

    /** 发送人id */
    private String userId;

    /** 接收人id */
    private String recipientId;

    /** 消息 */
    private String message;

    /** 类型：0礼物，1图片，2文本 */
    private Integer type;

//    /** 接收人头像 */
//    private String recipientPortrait;
//
//    /** 发送人头像 */
//    private String userPortrait;

}
