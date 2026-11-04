package com.feitu.broadcast.enums;

public enum NobleEnum {
   QS("1001","骑士"),
   NJ("1002","男爵"),
   ZJ("1003","子爵"),
   BJ("1004","伯爵"),
   HJ("1005","侯爵"),
   GJ("1006","公爵"),
   GW("1007","国王"),
   HD("1008","皇帝");

    private String code;
    private String name;
    NobleEnum(String code,String name) {
        this.name = name;
        this.code = code;
    }
    public static String getName(String code) {
        for (NobleEnum nobleEnum : NobleEnum.values()) {
            if (nobleEnum.getCode().equals(code)){
                return nobleEnum.getName();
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