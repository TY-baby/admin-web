package com.feitu.broadcast.enums;
/**
 *
 *@author Jasing
 *@date 2023/10/14
 */
public enum StatusEnum{
    REVIEW("审核","0"),
    PASS("通过","1"),
    NOPASS("未通过","2");
    private String code;
    private String name;
    StatusEnum(String name, String code) {
        this.name = name;
        this.code = code;
    }
    public static String getName(String code) {
        for (StatusEnum statusEnum : StatusEnum.values()) {
            if (statusEnum.getCode().equals(code)){
                return statusEnum.getName();
            }
        }
        return null;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

}
