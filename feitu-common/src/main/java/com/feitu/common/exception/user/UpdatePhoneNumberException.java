package com.feitu.common.exception.user;

/**
 * \* @author: Predator
 * \* Date: 2023/12/18 17:45
 * \* Description:
 * \ 修改手机号
 */
public class UpdatePhoneNumberException extends RuntimeException {

    public UpdatePhoneNumberException(String msg){
        super(msg);
    }
}
