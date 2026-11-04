package com.feitu.money.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class TransferRecordsAlipay {
    private Long userid;
    private String outBizNo;
    private String payFundOrderId;
    private String orderId;
    private String status;
    private String amount;
    private String transAmount;
    private String six;
    private String identityType;
    private String account;
    private String name;
    private String transDate;
    private String responseBody;
    private String oper;
    private Long operid;
    private String editTime;
    private String commitUserid;
    private Integer type;
}
