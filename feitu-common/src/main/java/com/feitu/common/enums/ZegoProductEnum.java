package com.feitu.common.enums;
/**
 *即构产品标识
 *@author LJ
 *@date 2023/12/14
 */
public enum ZegoProductEnum {
    RTC(1,"rtc"),
    WHITEBOARD(2,"whiteboard"),
    DOCS(3,"docs"),
    CLOUDRECORD(4,"cloudrecord"),
    ZIM(5,"zim");
    private int code;
    private String msg;
    ZegoProductEnum(int code, String msg) {
        this.code = code;
        this.msg = msg;
    }

    public static String getName(int code) {
        for (ZegoProductEnum zegoProductEnum : ZegoProductEnum.values()) {
            if (zegoProductEnum.getCode()==code){
                return zegoProductEnum.getMsg();
            }
        }
        return "";
    }
    public static String getAllName() {
        StringBuffer all=new StringBuffer();
        for (ZegoProductEnum zegoProductEnum : ZegoProductEnum.values()) {
            all.append(zegoProductEnum.getMsg());
        }
        return all.toString();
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

