package com.feitu.broadcast.enums;

public enum  CheckJoinEnum {
    JOINED(1,"已是公会成员"),
    APPLIED (2,"已申请加入其它公会"),
    MAY (0,"尚未加入任何公会 ");
    private int code;
    private String msg;
    CheckJoinEnum(int code, String msg) {
        this.code = code;
        this.msg = msg;
    }
    public static String getName(int code) {
        for (CheckJoinEnum checkJoinEnum : CheckJoinEnum.values()) {
            if (checkJoinEnum.getCode()==code){
                return checkJoinEnum.getMsg();
            }
        }
        return null;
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
