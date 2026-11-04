package com.feitu.common.utils.jigou.rtc.dto.result.roommessages;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.feitu.common.utils.jigou.rtc.dto.RTCResult;
import lombok.Data;
import lombok.ToString;

/**
 * \* @Author: Predator
 * \* @Date: 2024/2/27 17:09
 * \* @Description: 发送消息体对象
 */
@Data
@ToString(callSuper = true) //输出加上父类字段
public class RoomResult extends RTCResult {

    /**响应数据*/
    @JsonProperty("Data")
    private MessagesBody data;
}
