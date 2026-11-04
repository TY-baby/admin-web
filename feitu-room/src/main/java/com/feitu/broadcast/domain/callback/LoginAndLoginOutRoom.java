package com.feitu.broadcast.domain.callback;

import lombok.Data;

import java.math.BigInteger;

@Data
public class LoginAndLoginOutRoom extends StreamCommon{
    private Long room_id;//房间 ID。
    private String room_name;//房间名。
    private String room_seq; //	房间生命周期唯一标识，在该房间的整个生命周期中保持不变。房间创建后，会生成唯一的 room_seq；如果房间被销毁后，再用相同的 room_id 创建一个新的房间，会生成新的唯一的 room_seq。该参数与 房间创建回调、房间关闭回调 中的参数 room_session_id 一致。
    private String user_account; //	登录房间的用户账号 ID。
    private String user_nickname; //登录房间的用户昵称。
    private String session_id; //登录房间的用户会话 ID。
    private String login_time; //用户登录房间时间戳，单位：毫秒。
    private String logout_time; // 	用户退出房间时间戳，单位：毫秒。
    private String reason; //	用户退出房间的原因。0：正常退出。1：业务层心跳超时。2：接入层连接断开或心跳超时。3：调用后台接口被踢出。4：token 过期退出。
    private String user_role; //登录房间的用户角色。1：主播。2：观众。4：管理员，该类型用户主要存在于云录制、音视频流审核等场景中，客户端 SDK 的用户相关接口会过滤该类型用户。该返回参数，仅在接入 LiveRoom 服务时有实际意义，接入 Express 服务时请忽略此参数。
    private String relogin; //重新登录标识。0：首次登录。1：重新登录。
    private String user_update_seq; // 房间用户列表变更 seq，用户登录或者退出都会递增 1。
    private String callback_data; // 用户登录时的自定义回调信息，默认为空字符串。
    private Integer status;
}
