package com.feitu.framework.web.exception.GIftAnchorOrder;

public enum GiftAnchorOrderExceptionCode {
    NULL_PERSENTAGE(3017,"比例表中不存在该主播的比例记录"),
    USER_DIAMOND_DECREASE_FLASE(3015,"用户钻石扣除失败"),
    PROCESS_MISTAKE(3014,"程序异常,请检查"),
    NO_ORDER(3013,"不存在该订单"),
    NO_GIFTKIND(3012,"没有该礼物种类"),
    NO_LIVEROOM(3011,"没有该直播间"),
    NO_GIFT(3010,"没有该礼物"),
    NO_ANCHOR(3009,"没有该主播"),
    NO_USER(3008,"没有该用户"),
    ANCHOR_BEAN_WORRY(3007,"主播金豆数异常"),
    USER_HAS_NO_ENOUGHT_DIAMOND(3006,"用户钻石数不够"),
    ANCHOR_NOT_RIGHT(3005,"主播不正常"),
    LIVEROOM_NOT_RIGHT(3004,"直播间不正常"),
    USER_NOT_RIGHT(3003,"用户不正常"),
    GIFT_HAS_BEEN_DELETE(3002,"该礼物已经被删除"),
    No_GIFT(3001,"没有该礼物");
    Integer code;
    String messge;
    GiftAnchorOrderExceptionCode(Integer code, String messge) {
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
