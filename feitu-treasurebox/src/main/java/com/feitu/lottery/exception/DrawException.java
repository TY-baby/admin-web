package com.feitu.lottery.exception;

import com.feitu.common.exception.GlobalException;
import lombok.Data;

/**
 * 自定义异常处理
 */
@Data
public class DrawException extends GlobalException {

    public DrawException(Integer code, String message) {
        super(code,message);
    }
    public DrawException(DrawExceptionCode e){

        super(e.getCode(), e.getMessge());
    }

    private static final long serialVersionUID=1L;


}
