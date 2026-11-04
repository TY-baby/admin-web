package com.feitu.broadcast.enums;

import static com.feitu.broadcast.constant.BaseConstans.*;

/**
 *
 *@author LJ
 *@date 2023/11/27
 */
public enum ErrorEnum {
    MESS_200(200,ROOM_MESS_200),
    MESS_201(201,ROOM_MESS_201),
    MESS_202(202,ROOM_MESS_202),
    MESS_203(203,ROOM_MESS_203);
    private int code;
    private String msg;
    ErrorEnum(int code, String msg) {
        this.code = code;
        this.msg = msg;
    }
    public static String getName(int code) {
        for (ErrorEnum errorEnum : ErrorEnum.values()) {
            if (errorEnum.getCode()==code){
                return errorEnum.getMsg();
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
