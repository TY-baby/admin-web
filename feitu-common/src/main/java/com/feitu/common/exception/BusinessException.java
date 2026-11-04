package com.feitu.common.exception;


/**
 * 自定义异常用来处理业务
 */
public class BusinessException extends RuntimeException {


    Integer code;

    public Integer getCode() {
        return code;
    }

    public void setCode(Integer code) {
        this.code = code;
    }
    public BusinessException(ResponseCode responseCode) {
        // 一定要把msg放入code里面，要不然前端msg为null
        super(responseCode.getMessage());
        this.code =responseCode.getCode();
    }


    public BusinessException() {
        super();
    }

    public BusinessException(String message) {
        super(message);
    }

    public BusinessException(String message, Throwable cause) {
        super(message, cause);
    }
    public BusinessException(Integer code, String message){
        super(message);
        // 给当前类的code赋值为ResponseCode里面的code的值
        this.code = code;
    }

    public BusinessException(Throwable cause) {
        super(cause);
    }

    public BusinessException(String message, Throwable cause,
                             boolean enableSuppression,
                             boolean writableStackTrace) {
        super(message, cause, enableSuppression, writableStackTrace);
    }
}
