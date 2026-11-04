package com.feitu.framework.web.exception.utils.exception;

import com.feitu.common.exception.base.BaseException;

/**
 * \* @author: Predator
 * \* Date: 2023/11/13 14:33
 * \* Description:
 * \ 封禁异常
 */
public class ProhibitionException extends BaseException {
    public ProhibitionException(String module, String code, Object[] args, String defaultMessage) {
        super(module, code, args, defaultMessage);
    }

    public ProhibitionException(String module, String code, Object[] args) {
        super(module, code, args);
    }

    public ProhibitionException(String module, String defaultMessage) {
        super(module, defaultMessage);
    }

    public ProhibitionException(String code, Object[] args) {
        super(code, args);
    }

    public ProhibitionException(String defaultMessage) {
        super(defaultMessage);
    }
}
