package com.feitu.broadcast.domain.callback;

import lombok.Data;

@Data
public class CreateAndCloseRoom extends StreamCommon{
    private Long room_id;// 	房间 ID。
    private String room_session_id;//房间生命周期唯一标识，在该房间的整个生命周期中保持不变。房间创建后，会生成唯一的 room_session_id；如果房间被销毁后，再用相同的 room_id 创建一个新的房间，会生成新的唯一的 room_session_id。该参数与 登录房间回调、退出房间回调 中的参数 room_seq 一致。
    private String room_create_time;//房间创建时间，单位：毫秒。
    private String room_close_time;//房间关闭时间，单位：毫秒。
    private String close_reason;//房间关闭原因。0：正常关闭。1：房间内的最后一个用户心跳超时，房间无人，所以关闭。2：房间内的最后一个用户掉线，房间无人，所以关闭。3：房间内的最后一个用户被 Kickout，房间无人，所以关闭。
    private String id_name;//房间创建者的用户 ID。
    private Integer status;
}
