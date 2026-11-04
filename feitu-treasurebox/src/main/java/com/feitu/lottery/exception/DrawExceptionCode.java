package com.feitu.lottery.exception;

/**
 * 错误码
 */
public enum DrawExceptionCode {

    COOL_COIN_NOT_SUFFICIENT_FUNDS(5000,"酷币不够请充值"),
    DO_NOT_CHOOSE_MORE_THAN_ONE(5001,"请勿多选"),
    PLEASE_SELECT_AT_LEAST_ONE(5002,"请至少选择1个位置"),
    DO_NOT_DOUBLE_SELECT(5003,"请勿重复选择"),
    ACCOUNT_EXCEPTION(5004,"账户异常"),
    YOU_HAVE_PLACED_YOUR_BET_PLEASE_WAIT_FOR_THE_RESULT(5005,"您已参与，请等待结果"),
    NO_ONE_IS_CURRENTLY_INTHE_GAME(5006,"当前无人参与"),
    CURRENT_NETWORK_EXCEPTION(5007,"当前网络异常"),
    ANCHOR_IS_EMPTY(5008,"请选择想要赠与的主播"),
    RABBIT_COIN_NOT_SUFFICIENT_FUNDS(5009,"兔币不够请充值"),
    THE_NETWORK_IS_BUSY_PLEASE_TRY_AGAIN_LATER(5010,"当前网络繁忙，请稍后再试"),
    PLEASE_DO_NOT_GIVE_IT_TO_YOURSELF(5011,"请勿送给自己哦"),
    RABBIT_COIN_DEFICIENCY_WHETHER_COOL_COIN(5012,"5012"),
    PLEASE_WAIT_FOR_THE_NEXT_ROUND(5013,"请等待下一轮游戏"),
    PRIZES_HAVE_BEEN_AWARDED_PLEASE_CHECK_THE_HISTORY(5014,"已出奖，请点击查看历史记录"),
    THE_SENT_MESSAGE_CANNOT_BE_EMPTY(5015,"发送消息内容不能为空"),
    SEND_CONTENT_VIOLATION(5016,"发送内容违规"),
    THE_NETWORK_BUSY(5017,"网络繁忙，酷币已返回原账户")


    ;
    Integer code;
    String messge;
    DrawExceptionCode(Integer code, String messge) {
        this.code = code;
        this.messge = messge;
    }
    public Integer getCode() {
        return code;
    }

    public void setCode(Integer code) {
        this.code = code;
    }

    public String getMessge() {
        return messge;
    }

    public void setMessge(String messge) {
        this.messge = messge;
    }


}
