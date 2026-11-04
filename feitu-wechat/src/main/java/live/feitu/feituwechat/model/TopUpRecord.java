package live.feitu.feituwechat.model;


public class TopUpRecord {
    private Long userId;
    private String rechargeTime;
    private Long topUpAmount;
    private Long rechargeDiamond;
    private String outTradeNo;
    private String type;
    private Long delFlag;
    private Long state;
    private String endTime;
    private String tradeNo;
    private String notify;

    @Override
    public String toString() {
        return "TopUpRecord{" +
                "userId=" + userId +
                ", rechargeTime='" + rechargeTime + '\'' +
                ", topUpAmount=" + topUpAmount +
                ", rechargeDiamond=" + rechargeDiamond +
                ", outTradeNo='" + outTradeNo + '\'' +
                ", type='" + type + '\'' +
                ", delFlag=" + delFlag +
                ", state=" + state +
                ", endTime='" + endTime + '\'' +
                ", tradeNo='" + tradeNo + '\'' +
                ", notify='" + notify + '\'' +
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

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public Long getDelFlag() {
        return delFlag;
    }

    public void setDelFlag(Long delFlag) {
        this.delFlag = delFlag;
    }

    public Long getState() {
        return state;
    }

    public void setState(Long state) {
        this.state = state;
    }

    public String getEndTime() {
        return endTime;
    }

    public void setEndTime(String endTime) {
        this.endTime = endTime;
    }

    public String getTradeNo() {
        return tradeNo;
    }

    public void setTradeNo(String tradeNo) {
        this.tradeNo = tradeNo;
    }

    public String getNotify() {
        return notify;
    }

    public void setNotify(String notify) {
        this.notify = notify;
    }
}