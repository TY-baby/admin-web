package com.feitu.officer.exception;

/**
 * 错误码
 */
public enum OfficerExceptionCode {

    ACTIVATION_FAILED_PLEASE_TRY_AGAIN_LATER(6000,"激活失败，请稍后再试"),
    Please_upload_your_profile_picture_first(6001,"请先上传客服头像"),
    ABNORMAL_PHONE_NUMBER(6002,"手机号异常")

    ;
    Integer code;
    String messge;
    OfficerExceptionCode(Integer code, String messge) {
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
