package com.feitu.broadcast.enums;

/**
 *
 *@author Jasing
 *@date 2023/10/14
 */
public enum SpecialEnum{
    SINGLE("个厅","0"),
    MULTIPLE("大厅","1");

    private String code;
    private String name;
    SpecialEnum(String name, String code) {
        this.name = name;
        this.code = code;
    }
    public static String getName(String code) {
        for (SpecialEnum specialEnum : SpecialEnum.values()) {
            if (specialEnum.getCode().equals(code)){
                return specialEnum.getName();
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
