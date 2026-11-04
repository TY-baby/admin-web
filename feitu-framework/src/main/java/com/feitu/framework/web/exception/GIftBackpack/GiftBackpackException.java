package com.feitu.framework.web.exception.GIftBackpack;


import com.feitu.common.exception.GlobalException;
import lombok.Data;

@Data

public class GiftBackpackException extends GlobalException {

//    public GiftGiftException(Integer code, String message) {
//        super(code,message);
//    }


    public GiftBackpackException() {
    }

    public GiftBackpackException(GiftBackpackExceptionCode e){

        super(e.getCode(), e.getMessge());
    }

    private static final long serialVersionUID=1L;
}
