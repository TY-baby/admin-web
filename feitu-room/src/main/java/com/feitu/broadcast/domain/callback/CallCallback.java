package com.feitu.broadcast.domain.callback;

import lombok.Data;

import java.util.List;

@Data
public class CallCallback{
    private Long id;
    private String event; // 	回调事件，此回调返回值为 stream_create。
    private String appid; // 	AppId。
    private String timestamp; // 	流创建后，服务器回调给客户时，服务器的当前时间。
    private String nonce; // 	随机数。
    private String signature; // 检验串

    private String call_id;//    呼叫 ID。
    private List<String> user_ids;//    呼叫对象用户 ID 列表。
    private String reason;//   取消的原因:主动取消（caller_cancel）;超时取消（timeout_cancel）
    private Integer create_time;//      创建会话的时间，Unix 时间戳。
    private String payload;//    呼叫创建填充的扩展字段。
    private String caller;//   呼叫创建用户。
    private String nickName;
    private String avatar;
    private String user_id;//   呼叫接受用户 ID。


    private Integer status;// 状态
}
