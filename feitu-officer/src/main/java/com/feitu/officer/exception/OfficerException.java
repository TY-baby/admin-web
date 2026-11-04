package com.feitu.officer.exception;

import com.feitu.common.exception.GlobalException;
import lombok.Data;

/**
 * 自定义异常处理
 */
@Data
public class OfficerException extends GlobalException {

    public OfficerException(Integer code, String message) {
        super(code,message);
    }
    public OfficerException(OfficerExceptionCode e){

        super(e.getCode(), e.getMessge());
    }

    private static final long serialVersionUID=1L;


}
