package com.feitu.framework.web.exception.GIftAnchorOrder;


import com.feitu.common.exception.GlobalException;
import lombok.Data;

@Data
public class GiftAnchorOrderException extends GlobalException {

    public GiftAnchorOrderException(Integer code, String message) {
        super(code,message);
    }
    public GiftAnchorOrderException(GiftAnchorOrderExceptionCode e){

        super(e.getCode(), e.getMessge());
    }

    private static final long serialVersionUID=1L;
}
