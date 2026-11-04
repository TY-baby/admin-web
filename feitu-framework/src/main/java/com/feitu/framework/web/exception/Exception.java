package com.feitu.framework.web.exception;

public class Exception extends RuntimeException{
    private Integer code;
    public  Integer getCode(){
        return code;
    }
    public Exception(Integer code, String message) {
        super(message);
        this.code = code;
    }
}
