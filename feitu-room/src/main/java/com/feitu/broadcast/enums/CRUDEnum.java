package com.feitu.broadcast.enums;


/**
 *
 *@author LJ
 *@date 2023/12/5
 */
public enum CRUDEnum {
    UPDATE(1,"UPDATE"),
    INSERTE(2,"INSERTE"),
    DELETE(3,"DELETE");
    private int code;
    private String msg;
    CRUDEnum(int code, String msg) {
        this.code = code;
        this.msg = msg;
    }
    public static String getName(int code) {
        for (CRUDEnum crudEnum : CRUDEnum.values()) {
            if (crudEnum.getCode()==code){
                return crudEnum.getMsg();
            }
        }
        return null;
    }

    public int getCode() {
        return code;
    }

    public void setCode(int code) {
        this.code = code;
    }

    public String getMsg() {
        return msg;
    }

    public void setMsg(String msg) {
        this.msg = msg;
    }
}
