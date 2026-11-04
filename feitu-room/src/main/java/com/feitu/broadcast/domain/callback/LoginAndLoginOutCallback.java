package com.feitu.broadcast.domain.callback;

import lombok.Data;

@Data
public class LoginAndLoginOutCallback {
    private Long id;
    private String appid;//APP 的唯一标识。
    private String event;//	回调事件，此回调返回值为 user_action。
    private Integer timestamp;//	callback服务器当前时间 Uinx 时间戳，单位为秒。
    private String nonce;//随机数。
    private String signature;//	检验串，详情见 检验说明 。
    private String user_id;//用户 ID。
    private String user_name;//用户昵称。
    private String os; // 操作系统说明，用户上线时同步。包含以下枚举：

    /**
     * PC
     * IOS_PHONE
     * ANDROID
     * MAC
     * LINUX
     * WEB
     * MINIPROGRAM（小程序）
     * ANDROID_TV
     */
    private Integer action;//状态：0：online（登录），表示用户端 App 成功调用 login 接口连接到 ZIM 服务器。1：logout（登出），表示用户端 App 成功调用 logout 接口推出登录。2：offline（离线）。
    private String session_id;//	一个连接的唯一 ID。如果同一用户在多端同时在线，则会有多个连接，可使用此 ID 进行区分。
    private Integer login_time;// 登录时间 Uinx时间戳， 单位为秒。
    private String relogin;    // 重新登录标识。0：首次登录。1：重新登录。
    private Integer logout_time; // 	登出时间 Uinx时间戳， 单位为秒。
    private String logout_reason;//登出原因
    private Integer offline_time;// 离线时间 Uinx时间戳， 单位为秒。
}
