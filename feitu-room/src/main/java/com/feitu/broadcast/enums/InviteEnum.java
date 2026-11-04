package com.feitu.broadcast.enums;


/**
 *
 *@author Jasing
 *@date 2023/10/14
 */
public enum InviteEnum{
    INVITE_CONFIRMING("主播ID为'%s'正在等在确认中","0"),
    INVITE_CONFIRM("主播ID为'%s'已与公会签约","1"),
    INVITE_FAIL("邀请失败","2"),
    INVITE_APPLY("主播正在申请加入您的公会","3"),
    INVITE_PASS("主播同意加入","4"),
    INVITE_REFUSE("主播拒绝加入","5");

    private String code;
    private String name;
    InviteEnum(String name, String code) {
        this.name = name;
        this.code = code;
    }
    public static String getName(String code) {
        for (InviteEnum inviteEnum : InviteEnum.values()) {
            if (inviteEnum.getCode().equals(code)){
                return inviteEnum.getName();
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
