package com.feitu.money.model;

public class CompanyLog {
    String accountType;
    String resourceKind;
    String account;
    String amount;
    String tradeNo;
    String notifyId;
    String notify;

    @Override
    public String toString() {
        return "CompanyLog{" +
                "accountType='" + accountType + '\'' +
                ", resourceKind='" + resourceKind + '\'' +
                ", account='" + account + '\'' +
                ", amount='" + amount + '\'' +
                ", tradeNo='" + tradeNo + '\'' +
                ", notifyId='" + notifyId + '\'' +
                ", notify='" + notify + '\'' +
                '}';
    }

    public String getAccountType() {
        return accountType;
    }

    public void setAccountType(String accountType) {
        this.accountType = accountType;
    }

    public String getResourceKind() {
        return resourceKind;
    }

    public void setResourceKind(String resourceKind) {
        this.resourceKind = resourceKind;
    }

    public String getAccount() {
        return account;
    }

    public void setAccount(String account) {
        this.account = account;
    }

    public String getAmount() {
        return amount;
    }

    public void setAmount(String amount) {
        this.amount = amount;
    }

    public String getTradeNo() {
        return tradeNo;
    }

    public void setTradeNo(String tradeNo) {
        this.tradeNo = tradeNo;
    }

    public String getNotifyId() {
        return notifyId;
    }

    public void setNotifyId(String notifyId) {
        this.notifyId = notifyId;
    }

    public String getNotify() {
        return notify;
    }

    public void setNotify(String notify) {
        this.notify = notify;
    }
}
