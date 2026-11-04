package com.feitu.money.domain;

import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.feitu.common.annotation.Excel;
import com.feitu.common.core.domain.BaseEntity;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.validation.constraints.NotNull;

/**
 * 公司账户对象 money_company_diamond
 *
 * @author feitu
 * @date 2023-11-03
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
public class MoneyCompanyDiamond extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** id */
    private Long id;

    /** 方式：支付宝、微信、银行卡 */
    @Excel(name = "方式：支付宝、微信、银行卡")
    private String way;

    /** 来源：装扮、收礼抽成、很多很多。。。。 */
    @Excel(name = "来源：装扮、收礼抽成、很多很多。。。。")
    private String resourceKind;

    /** 来源账户 比如往账户www转账20钻--》这里就应该填www */
    @Excel(name = "来源账户 比如往账户www转账20钻--》这里就应该填www")
    private String account;

    /** 本次交易钻石数量--》转账20钻：-20 用户购买20钻装饰：+20 */
    @Excel(name = "本次交易钻石数量--》转账20钻：-20 用户购买20钻装饰：+20")
    private Long diamond;

    /** 增加时间 */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @Excel(name = "增加时间", width = 30, dateFormat = "yyyy-MM-dd HH:mm:ss")
    private Date addTime;

    /** 删除时间 */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @Excel(name = "删除时间", width = 30, dateFormat = "yyyy-MM-dd HH:mm:ss")
    private Date deleteTime;

    /** 操作人id */
    private Long operId;

    /** 操作人 */
    private String operPerson;



}
