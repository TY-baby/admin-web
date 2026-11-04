package com.feitu.broadcast.enums;

public enum  RoleEnum {
    GLYS("gly",2l);

    private Long code;
    private String name;
    RoleEnum(String name, Long code) {
        this.name = name;
        this.code = code;
    }
    public static String getName(Long code) {
        for (RoleEnum roleEnum : RoleEnum.values()) {
            if (roleEnum.getCode().equals(code)){
                return roleEnum.getName();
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

    public Long getCode() {
        return code;
    }

    public void setCode(Long code) {
        this.code = code;
    }
}
