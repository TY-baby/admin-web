package com.feitu.common.exception;

/**
 * 定义错误异常码的枚举类
 */
public enum ResponseCode {

    RESPONSE_CODE_200(200,"操作成功!"),
    RESPONSE_CODE_400(400,"参数异常!"),
    RESPONSE_CODE_403(403,"没有操作权限!"),
    RESPONSE_CODE_404(404,"没有找到该访问资源,请重试!"),
    RESPONSE_CODE_40010(40010,"参数校验失败!"),
    RESPONSE_CODE_40011(40011,"两次密码不一致,请检查后重新提交!"),
    RESPONSE_CODE_40012(40012,"该名称已存在,请重新输入!"),
    RESPONSE_CODE_40013(40013,"该激活码已过期!!!"),
    RESPONSE_CODE_40014(40014,"无数据选中!!!"),
    RESPONSE_CODE_40015(40015,"请选择已下架并审核通过的数据!"),
    RESPONSE_CODE_40016(40016,"请选择产品类型!!!"),
    RESPONSE_CODE_500(500,"网络异常,请刷新后重试!"),
    RESPONSE_CODE_40017(40016,"图片验证码已过期,请重新获取!"),
    RESPONSE_CODE_40018(40017,"图片验证码不匹配,请输入输入!"),
    RESPONSE_CODE_40019(40018,"该手机号已注册,请直接登录!"),
    RESPONSE_CODE_40020(40019,"请不要频繁发送手机验证码!"),
    RESPONSE_CODE_40027(40027,"手机验证码错误!"),
    RESPONSE_CODE_40021(40011,"手机验证码已过期!"),
    RESPONSE_CODE_40022(40022,"手机验证码输入错误,请重新输入!"),
    RESPONSE_CODE_40023(40023,"用户名已注册,请重新输入!"),
    RESPONSE_CODE_40024(40024,"邮箱已注册,请重新输入!"),
    RESPONSE_CODE_40025(40025,"用户名或密码不正确，请重新输入!"),
    RESPONSE_CODE_40026(40026,"用户不存在!"),
    RESPONSE_CODE_40028(40028,"该手机号或用户或邮箱已存在!"),
    RESPONSE_CODE_40029(40029,"余额不足, 请充值"),
    RESPONSE_CODE_40030(40030,"全部装饰已取下"),
    RESPONSE_CODE_40031(40031,"请正确输入数据"),
    RESPONSE_CODE_40032(40032,"请登录"),

    RESPONSE_CODE_40033(40033, "余额不足请充值"),

    RESPONSE_CODE_40034(40034, "无此房间"),
    RESPONSE_CODE_40035(40035, "房间内无此主播"),

    RESPONSE_CODE_40036(40036, "背包内无此礼物"),
    RESPONSE_CODE_40037(40037, "请选择主播"),
    RESPONSE_CODE_40038(40038, "请不要给自己送礼哦~"),

    RESPONSE_CODE_40039(40039, "房间不存在"),

    RESPONSE_CODE_40040(40040, "当前贵族未到期"),
    RESPONSE_CODE_40041(40041, "认证失败，无法送礼"),
    RESPONSE_CODE_40042(40042, "兔币不足,您可以使用酷币支付"),
    RESPONSE_CODE_40043(40043, "身份证已过期"),
    RESPONSE_CODE_40044(40044, "此装扮为贵族装扮，无法使用"),
    RESPONSE_CODE_40045(40045, "礼物数量不足"),
    RESPONSE_CODE_40046(40046, "请不要重复提交"),
    RESPONSE_CODE_40047(40047, "请等待下一轮"),
    ;
    private Integer code;
    private String message;

    public Integer getCode() {
        return code;
    }

    public void setCode(Integer code) {
        this.code = code;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    ResponseCode(Integer code, String message) {
        this.code = code;
        this.message = message;
    }
}
