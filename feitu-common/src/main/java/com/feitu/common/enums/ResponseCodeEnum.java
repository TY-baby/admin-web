package com.feitu.common.enums;

/**
 * @Description 返回状态码和说明
 * @Author Mr.Li
 * @Date 2021/1/29 0029 11:17
 */
public enum ResponseCodeEnum {

    OK("操作成功", 10000),
    FAIL("操作失败", 10001),
    PARAMTER_NULL("参数错误", 10002),
    REAPET_CLICK("重复点击", 10003),
    NOT_LOGIN("未登录", 10004),
    SERVICE_ERROR("服务器错误", 10005),
    NOT_FIND_ERROR("请求地址错误", 10006),
    UNKNOW_REEOR("其它错误", 10007),
    ERROR_REQUEST_TYPE("请求方式错误", 10008),
    NO_MORE_DATA("没有更多数据", 10009),
    NO_ROLE("无此角色", 10010),
    NO_PERMISSION("权限不足", 10011),
    ACCOUNT_STOP("账号已停用", 10012),
    REQUEST_PARAM_QUERY("请求参数放入query中", 10013),
    UPDATE_CACHE_FAIL("缓存更新失败", 10014),
    DATA_NOT_EXIT("请求数据不存在", 10015),
    STATE_ERROR("申请记录状态错误", 10016),
    SYSTEM_BUSY("The system is busy, please try again later", 10017),
    NUMBERFORMATEXCEPTION("数字格式错误", 10018),
    UNMANAGED("非托管用户", 10019),
    ILLEGAL_CHARACTER("非法字符",10020),
    ACCOUNT_CANCELLATION("账号已注销", 10021);

    private String name;
    private int code;

    ResponseCodeEnum(String name, int code) {
        this.name = name;
        this.code = code;
    }

    public static String getName(int code) {
        for (ResponseCodeEnum responseEnum : ResponseCodeEnum.values()) {
            if (responseEnum.getCode() == code) {
                return responseEnum.getName();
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

    public int getCode() {
        return code;
    }

    public void setCode(int code) {
        this.code = code;
    }

}

