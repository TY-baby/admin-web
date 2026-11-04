package com.feitu.common.exception.file;

import com.feitu.common.exception.base.BaseException;

/**
 * 文件信息异常类
 * 
 * @author feitu
 */
public class FileException extends BaseException
{
    private static final long serialVersionUID = 1L;

    public FileException(String code, Object[] args)
    {
        super("file", code, args, null);
    }

}
