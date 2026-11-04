package com.feitu.common.utils.jigou.zim.dto.result.userregister;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

/**
 * \* @author: Predator
 * \* Date: 2024/1/5 10:46
 * \* Description:
 * \ zim用户 注册失败原因
 */
@Data
public class ResultInfo{
    //注册失败的 UserID。
    @JsonProperty("UserId")
    private String userId;

    //用户注册失败的具体返回码。
    @JsonProperty("SubCode")
    private String subCode;

    //用户注册失败的原因说明。
    @JsonProperty("SubMessage")
    private String subMessage;
}