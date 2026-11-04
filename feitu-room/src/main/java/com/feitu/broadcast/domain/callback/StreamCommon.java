package com.feitu.broadcast.domain.callback;

import lombok.Data;

@Data
public class StreamCommon {
    private Long id;
    private String event; // 	回调事件，此回调返回值为 stream_create。
    private String appid; // 	AppId。
    private String timestamp; // 	流创建后，服务器回调给客户时，服务器的当前时间。
    private String nonce; // 	随机数。
    private String signature; // 检验串
}
