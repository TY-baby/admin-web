package com.feitu.money.model;

public class MoneyRechargeRecord {


    /**
     * 用户id
     */
    private Long userId;

    /**
     * 订单时间
     */
    private String rechargeTime;

    /**
     * 完成时间
     */
    private String endTime;

    /**
     * 充值金额
     */
    private Long topUpAmount;

    /**
     * 充值钻石数量
     */
    private Long rechargeDiamond;

    /**
     * 订单号
     */
    private String outTradeNo;

    /**
     * 充值平台订单号
     */
    private String tradeNo;

    /**
     * 支付方式（支付宝1，微信2）
     */
    private String type;



    /**
     * 充值状态 0进行中 1成功 2失败
     */
    private Long state;

    @Override
    public String toString() {
        return "MoneyRechargeRecord{" +
                "userId=" + userId +
                ", rechargeTime='" + rechargeTime + '\'' +
                ", endTime='" + endTime + '\'' +
                ", topUpAmount=" + topUpAmount +
                ", rechargeDiamond=" + rechargeDiamond +
                ", outTradeNo='" + outTradeNo + '\'' +
                ", tradeNo='" + tradeNo + '\'' +
                ", type='" + type + '\'' +
                ", state=" + state +
                '}';
    }

    public Long getUserId() {
        return userId;
    }

    public void setUserId(Long userId) {
        this.userId = userId;
    }

    public String getRechargeTime() {
        return rechargeTime;
    }

    public void setRechargeTime(String rechargeTime) {
        this.rechargeTime = rechargeTime;
    }

    public String getEndTime() {
        return endTime;
    }

    public void setEndTime(String endTime) {
        this.endTime = endTime;
    }

    public Long getTopUpAmount() {
        return topUpAmount;
    }

    public void setTopUpAmount(Long topUpAmount) {
        this.topUpAmount = topUpAmount;
    }

    public Long getRechargeDiamond() {
        return rechargeDiamond;
    }

    public void setRechargeDiamond(Long rechargeDiamond) {
        this.rechargeDiamond = rechargeDiamond;
    }

    public String getOutTradeNo() {
        return outTradeNo;
    }

    public void setOutTradeNo(String outTradeNo) {
        this.outTradeNo = outTradeNo;
    }

    public String getTradeNo() {
        return tradeNo;
    }

    public void setTradeNo(String tradeNo) {
        this.tradeNo = tradeNo;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public Long getState() {
        return state;
    }

    public void setState(Long state) {
        this.state = state;
    }
}
