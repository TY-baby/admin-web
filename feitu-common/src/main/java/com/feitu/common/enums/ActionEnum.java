package com.feitu.common.enums;

public enum  ActionEnum {
    //踢出房间用户
    KICKOUTUSER(1,"KickoutUser"),
    //获取房间用户列表
    DESCRIBEUSERLIST(2,"DescribeUserList"),
    //增加房间流
    ADDSTREAM(3,"AddStream"),
    //删除房间流
    DELETESTREAM(4,"DeleteStream"),
    // 获取简易流列表
    DESCRIBESIMPLESTREAMLIST(5,"DescribeSimpleStreamList"),
    //关闭房间
    CLOSEROOM(6,"CloseRoom"),
    //获取房间人数
    DESCRIBEUSERNUM(7,"DescribeUserNum"),
    //移除房间成员
    KICKOUTROOMUSER(8,"KickoutRoomUser"),
    //销毁房间
    DESTROYROOM(9,"DestroyRoom"),
    // 用户注册
    USERREGISTER(100,"UserRegister"),
    // 消息全员推送
    SENDMESSAGETOALLUSERS(101,"SendMessageToAllUsers"),
    // 单人发送消息
    SENDPEERMESSAGE(102,"SendPeerMessage"),
    SENDROOMMESSAGE(103,"SendRoomMessage");

    private int code;
    private String msg;
    ActionEnum(int code, String msg) {
        this.code = code;
        this.msg = msg;
    }
    public static String getName(int code) {
        for (ActionEnum actionEnum : ActionEnum.values()) {
            if (actionEnum.getCode()==code){
                return actionEnum.getMsg();
            }
        }
        return "";
    }

    public int getCode() {
        return code;
    }

    public void setCode(int code) {
        this.code = code;
    }

    public String getMsg() {
        return msg;
    }

    public void setMsg(String msg) {
        this.msg = msg;
    }
}
