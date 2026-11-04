package com.feitu.framework.web.exception.GiftGift;


import com.feitu.common.exception.GlobalException;
import lombok.Data;

@Data

public class GiftGiftException extends GlobalException {

//    public GiftGiftException(Integer code, String message) {
//        super(code,message);
//    }


    public GiftGiftException() {
    }

    public GiftGiftException(GiftGiftExceptionCode e){

        super(e.getCode(), e.getMessge());
    }

    private static final long serialVersionUID=1L;
}
