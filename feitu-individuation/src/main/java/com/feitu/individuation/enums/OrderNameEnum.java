package com.feitu.individuation.enums;

/**
 * vip订单名
 */
public enum OrderNameEnum {
    //普通vip
    VIP_O("VIP_O","0");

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
