package com.feitu.money.service;

import com.feitu.money.model.CompanyLog;
import com.feitu.money.model.TopUpRecord;
import com.feitu.money.model.TransferRecordsAlipay;
import org.apache.ibatis.annotations.Param;

import java.math.BigDecimal;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public interface TopUpService {

    int addTopUpOrder(TopUpRecord topUpRecord);

    int updateTopUpOrder(TopUpRecord topUpRecord,Long diamond_num, Long user_id);

    int userTopUp(@Param("rechargeDiamond") Long diamond_num, @Param("user_id") Long user_id);

    TopUpRecord orderByOutTrade(String out_trade_no);
    int companyBalanceUpdate(@Param("balance")String balance,@Param("id")Long id,CompanyLog companyLog);
    int companyMoneyLog(CompanyLog companyLog);
    int addTransferAli(TransferRecordsAlipay transferRecordsAlipay);
    int companyTransferBalanceUpdate(@Param("balance")String balance,@Param("id")Long id);
    int editTransfer(TransferRecordsAlipay transferRecordsAlipay);
    int rejectTransfer(TransferRecordsAlipay transferRecordsAlipay);

    int doTransfer(TransferRecordsAlipay transferRecordsAlipay);
    int underwayTransfer(TransferRecordsAlipay transferRecordsAlipay);
    TransferRecordsAlipay underwayQuery(@Param("outBizNo") String outBizNo);
    int addFamilyTransferAli(TransferRecordsAlipay transferRecordsAlipay);
    int updateIndex(String value);
    BigDecimal getFamilyBalance(List<String> userids);
    int addNotify(@Param("orderId") String orderId,@Param("notify") String notyfy);
    LinkedHashMap<String, LinkedHashMap<String, String>> findTopUpConfig();
    int findFirst12Status(@Param("userId")Long userId);
    int addFirst12Used(@Param("userId")Long userId,@Param("useTime")String useTime);
    TopUpRecord findTopUpResult(String order);
}
