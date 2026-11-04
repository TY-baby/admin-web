package com.feitu.common.result;

import java.util.List;

public class Result<T> {

    private Integer code=200;

    private String message;

    private T data;

    public static <S> Result<S> result(Class<S> type){
        Result<S> result = new Result<S>();
        return result;
    }
    public static <S> Result<List<S>> resultList(Class<S> type){
        Result<List<S>> result = new Result<List<S>>();
        return result;
    }

    public Result<T> setCode(Integer code) {
        this.code = code;
        return this;
    }

    public Result<T> setMssage(String message) {
        this.message = message;
        return this;
    }

    public Result setData(T data) {
        this.data = data;
        return this;
    }

    public Integer getCode() {
        return code;
    }

    public String getMssage() {
        return message;
    }

    public T getData() {
        return data;
    }
}
