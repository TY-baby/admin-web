package com.feitu.treasurebox.domain;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class RecipientVO implements Serializable {

    /** 会话id */
    private String conversationId;

    /** 接收人id */
    private String recipientId;

    /** 接收人头像 */
    private String recipientPortrait;

    /** 发送人头像地址 */
    private String userPortrait;

    /** 未读计数 */
    private Long unreadMessageCount;

    /** 时间戳 */
    private Long stamp;

    /** 消息 */
    private String message;

    /** 接收人名字 */
    private String nickName;

    /** 类型：0礼物，1图片，2文本 */
    private Integer type;

    /** 是否系统消息：1是0不是 */
    private Integer isment;

}
