package com.feitu.transfer.config;

import com.feitu.common.utils.uuid.SnowflakeIdWorker;

/**
 * https://opendoc.gongmall.com/merchant/dian-qian-he-tong/employee-contract-finish.html
 */
public class GongmallConfig {
//    正式环境
    private static final String HOST="https://openapi.gongmall.com";
    public static final String APP_KEY = "e361f9bc21744222a8d121f2cf87480f";
    public static final String APP_SECRET = "52c86aaad6ba7c6980105a785a624480";
    public static final String SERVICE_ID="15514";
//    TODO 测试环境
//    public static final String HOST = "https://openapi-qa.gongmall.com";
//    public static final String APP_KEY = "e35ec6e4f01649668e8254ef824c7439";
//    public static final String APP_SECRET = "236e5f4fe809c2365436a4ba853e62d2";
//    public static final String SERVICE_ID="846";

    public static final String TIMESTAMP = "timestamp";

    //API电签-查询合同模板
    public static final String MERCHANT_CONTRACT_GETLIST = HOST + "/api/merchant/contract/getList";
    //API电签-发起签署
    public static final String MERCHANT_EMPLOYEE_SYNCINFO = HOST + "/api/merchant/employee/syncInfo";
    //确认签署
    public static final String MERCHANT_EMPLOYEE_SIGNCONTRACT = HOST + "/api/merchant/employee/signContract";
    //API电签-查询合同状态（使用模板ID）
    public static final String MERCHANT_EMPLOYEE_GETCONTRACTSTATUS = HOST + "/api/merchant/employee/getContractStatus";
    //API电签-查询合同状态（使用合同ID）
    public static final String MERCHANT_EMPLOYEE_GETCONTRACTSTATUSBYCONTRACTID = HOST + "/api/merchant/employee/getContractStatusByContractId";
    //TODO API电签-电签合同完成回调
    public static final String CONTRACT_NOTIFY_URL="http://app.mfeitu.live/api/transfer/contract_notify_url";
    //API电签-解除签署
    public static final String MERCHANT_EMPLOYEE_DELETECONTRACT = HOST + "/api/merchant/employee/deleteContract";
    //员工-更新默认手机号或者账号
    public static final String MERCHANT_EMPLOYEE_UPDATEEMPLOYEE = HOST + "/api/merchant/employee/updateEmployee";
    //员工-添加银行卡
    public static final String MERCHANT_EMPLOYEE_ADDBANKACCOUNT = HOST + "/api/merchant/employee/addBankAccount";
    //提现
    public static final String MERCHANT_DOSINGLEPAYMENT = HOST + "/api/merchant/doSinglePayment";
    //查询单笔提现结果
    public static final String MERCHANT_TRANSQUERY = HOST + "/api/merchant/transQuery";
    //TODO 回调提现结果
    public static final String TRANS_NOTIFY_URL = "http://app.mfeitu.live/api/transfer/trans_notify_url";
    //查询月度限额
    public static final String MERCHANT_QUERYLIMIT = HOST + "/api/merchant/queryLimit";
    //TODO 提现退票通知
    public static final String REFUND_NOTIFY_URL="http://trans.mfeitu.live/api/transfer/refund_notify_url";
    //查询单笔提现回单
    public static final String MERCHANT_RECEIPTQUERY = HOST + "/api/merchant/receiptQuery";
    //查询商户余额
    public static final String MERCHANT_QUERY_BALANCE = HOST + "/api/merchant/queryBalance";
    //TODO 账户充值回调
    public static final String RECHARGE_NOTIFY_URL ="http://trans.mfeitu.live/api/transfer/recharge_notify_url";
    //查询月税费汇总
    public static final String MERCHANT_TAX_QUERYMONTHSUM = HOST + "/api/merchant/tax/queryMonthSum";
    //查询月税费明细
    public static final String MERCHANT_TAX_QUERYMONTH = HOST + "/api/merchant/tax/queryMonth";
    //查询商户充值信息
    public static final String MERCHANT_ACCOUNT_RECHARGEINFO = HOST + "/api/merchant/account/rechargeInfo";
    //查询其他户账户信息
    public static final String MERCHANT_ACCOUNT_MERCHANTINCOMEACCOUNTINFO = HOST + "/api/merchant/account/merchantIncomeAccountInfo";

}
