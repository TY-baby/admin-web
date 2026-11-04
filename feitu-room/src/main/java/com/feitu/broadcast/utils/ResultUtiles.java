package com.feitu.broadcast.utils;

import com.feitu.common.exception.base.BaseException;
import com.feitu.common.exception.base.TransactionalExcepion;

public class ResultUtiles {
    public static int resultNumber(int i,String message) throws TransactionalExcepion {

            if (i==0)throw new BaseException(message);
       return i;
    }
    public static int resultNumber(boolean i,String message) throws TransactionalExcepion {

            if (!i)throw new BaseException(message);

        return i==false?0:1;
    }
}
