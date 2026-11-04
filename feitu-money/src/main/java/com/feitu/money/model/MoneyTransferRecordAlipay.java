package com.feitu.money.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class MoneyTransferRecordAlipay {

    private Long userId;
    private String outBizNo;
    private String payFundOrderId;
    private String status;
    private String amount;
    private String transAmount;
    private String six;
    private String account;
    private String name;
    private String transDate;
    private Integer type;
private String addTime;
}
