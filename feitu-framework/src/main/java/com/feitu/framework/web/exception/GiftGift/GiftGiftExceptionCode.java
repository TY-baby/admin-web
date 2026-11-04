package com.feitu.framework.web.exception.GiftGift;

public enum GiftGiftExceptionCode {
    HAS_NO_EXIST(3002,"该礼物不存在"),
    HASBENNDEL(3001,"该礼物删除标识符不为正常");
    Integer code;
    String messge;
    GiftGiftExceptionCode(Integer code, String messge) {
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
