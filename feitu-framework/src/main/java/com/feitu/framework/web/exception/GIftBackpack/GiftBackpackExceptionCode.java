package com.feitu.framework.web.exception.GIftBackpack;

public enum GiftBackpackExceptionCode {
    NO_ENOUGH_GIFT(3002,"背包礼物不存在"),
    NO_BACKPACK(3001,"该背包礼物不存在");
    Integer code;
    String messge;
    GiftBackpackExceptionCode(Integer code, String messge) {
        this.code = code;
        this.messge = messge;
    }
    public Integer getCode() {
        return code;
    }

    public void setCode(Integer code) {
        this.code = code;
    }

    public String getMessge() {
        return messge;
    }

    public void setMessge(String messge) {
        this.messge = messge;
    }
}
