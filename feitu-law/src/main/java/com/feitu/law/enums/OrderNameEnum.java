package com.feitu.law.enums;

/**
 * 靓号订单名
 */
public enum OrderNameEnum {
    //个播
    SINGLE_ORDER("LH-S","0"),
    //厅播
    MULTIPLE_ORDER("LH-M","1");

    private String code;
    private String name;
    OrderNameEnum(String name, String code) {
        this.name = name;
        this.code = code;
    }
    public static String getName(String code) {
        for (OrderNameEnum orderNameEnum : OrderNameEnum.values()) {
            if (orderNameEnum.getCode().equals(code)){
                return orderNameEnum.getName();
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
