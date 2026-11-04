package com.feitu.common.enums;

/**
 * 用户状态
 * 
 * @author feitu
 */
public enum UserStatus
{
    OK("0", "正常"), DISABLE("1", "停用/注销"), LOGOFF("2", "注销审核");

    private final String code;
    private final String info;

    UserStatus(String code, String info)
    {
        this.code = code;
        this.info = info;
    }

    public String getCode()
    {
        return code;
    }

    public String getInfo()
    {
        return info;
    }
}
