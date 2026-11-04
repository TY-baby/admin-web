package com.feitu.broadcast.domain.callback;

import lombok.Data;

import java.util.List;

@Data
public class CreateAndCloseStream extends StreamCommon {
    private Long room_id; // 	房间 ID，对应客户端的 RoomID，同 channel_id 意义相同，不超过 127 字节。
    private String user_id; // 用户 ID，同 publish_id 意义相同，不超过 255 字节。
    private String type;
    private String user_name; // 	用户昵称，同 publish_name 意义相同，不超过 255 字节。
    private String channel_id; // 	频道 ID，对应客户端的 RoomID，不超过 127 字节。
    private String stream_id; // 	流 ID，对应客户端的 StreamID，同 stream_alias 意义相同
    private String stream_sid; // 	流 server ID, 流的唯一标识，由 ZEGO 后台生成，开发者可不关注。
    private String title; // 标题，不超过 255 字节。
    private String stream_alias; // 	流名，对应客户端的 StreamID，不超过 255 字节。
    private String stream_attr; // 	是否重复推流。1：表示客户端重新推了一条服务器已存在的流。0：表示新流。
    private String stream_seq; // 服务器流列表变更的 seq，每次流变更都会加 1。
    private String create_time; // 	流创建时间戳，单位：秒。
    private String create_time_ms; // 流创建时间戳，单位：毫秒。
    private String extra_info; // 流附加信息。
    private String recreate; //是否重复推流。 1：表示客户端重新推了一条服务器已存在的流。0：表示新流。
    private String publish_id; // 	发布者 ID，对应客户端的 UserID，不超过 255 字节。
    private String publish_name; // 	发布者名字，对应客户端的 UserName，不超过 255 字节。
    private List<String> rtmp_url; // RTMP 拉流地址，不超过 1024 字节。
    private String rtmpUrl;
    private List<String> hls_url; // HLS 拉流地址，不超过 1024 字节。
    private String hlsUrl;
    private List<String> hdl_url; // HDL 拉流地址，不超过 1024 字节。
    private String hdlUrl;
    private List<String> pic_url;  // 截图地址，不超过 255 字节。
    private String picUrl;  // 截图地址，不超过 255 字节。
    private String destroy_timemillis;
    private String third_define_data;
    private Integer status;// 状态  1是开启流，0是关闭流
}
