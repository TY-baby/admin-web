package com.feitu.common.utils.jigou.rtc.dto.result.roommessages;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

/**
 * \* @Author: Predator
 * \* @Date: 2024/2/27 17:29
 * \* @Description:
 * \ 发送消息返回 响应数据。
 */
@Data
public class MessagesBody {

    @JsonProperty("MessageId")
    private String MessageId;
}
