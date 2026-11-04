package com.feitu.common.enums;

/**
 * \* @author: Predator
 * \* Date: 2023/11/11 16:14
 * \* Description:
 * \ 认证状态枚举
 */
public enum RealAuthStatus {
    NORMAL(1, "认证成功！"),
    NOMATCH(2, "与主播实名认证姓名不一致！"),
    FAIL(3, "没有进行实名认证");

    private int value;
    private String msg;


    RealAuthStatus(int value, String msg) {
        this.value = value;
        this.msg = msg;
    }

    public static String getName(int value) {
        for (RealAuthStatus realAuthStatus : RealAuthStatus.values()) {
            if (realAuthStatus.getValue()==value ){
                return realAuthStatus.getMsg();
            }
        }
        return "";
    }
    public int getValue() {
        return value;
    }

    public void setValue(int value) {
        this.value = value;
    }

    public String getMsg() {
        return msg;
    }

    public void setMsg(String msg) {
        this.msg = msg;
    }
}
