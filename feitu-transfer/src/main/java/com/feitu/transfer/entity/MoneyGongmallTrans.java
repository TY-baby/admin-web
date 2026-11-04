package com.feitu.transfer.entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class MoneyGongmallTrans {
    private Long id; // 自增主键
    private Long userId; // 提现用户
    private String outBizNo; // 提现单号
    private String status; // 提现状态
    private BigDecimal amount; // 提现金额
    private BigDecimal transAmount; // 扣除手续费后实际金额
    private BigDecimal six; // 手续费
    private String name; // 收款方的标识类型
    private String mobile; // 用户手机号
    private String identity; // 身份证号
    private String bankAccount; // 提现账号(可以是银行账号或支付宝账号)
    private String salaryType; // 提现账户类型 银行通道:BANK 支付宝通道:ALIPAY
    private String notify; // 回调，使用JSON格式
    private String commitTime; // 发起时间
    private String endTime; // 结束时间
}
