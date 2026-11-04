package com.feitu.common.utils.jigou.rtc.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;

/**
 * \* @author: Predator
 * \* Date: 2024/1/5
 * \* Time: 10:42
 * \* Description:
 * \ 机构返回公共参数魔板类
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
public class RTCResult implements Serializable {

    //返回码。 @JsonProperty ==>指定json中的属性绑定
    @JsonProperty("Code")
    private Long code;

    //请求结果的说明信息。
    @JsonProperty("Message")
    private String message;

    //请求 ID。
    @JsonProperty("RequestId")
    private String requestId;
}
