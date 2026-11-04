package com.feitu.common.utils.jigou.zim.dto.result.queryuseronlinestate;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

/**
 * \* @author: Predator
 * \* Date: 2024/1/5 10:47
 * \* Description:
 * \ zim用户在线状态
 */
@Data
public class ResultStatus{
    //注册失败的 UserID。
    @JsonProperty("UserId")
    private String userId;

    //用户注册失败的具体返回码。
    @JsonProperty("Status")
    private String status;
}