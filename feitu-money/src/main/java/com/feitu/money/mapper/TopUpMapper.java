package com.feitu.money.mapper;

import com.feitu.money.model.CompanyLog;
import com.feitu.money.model.TopUpRecord;
import com.feitu.money.model.TransferRecordsAlipay;
import com.feitu.money.model.UserInfo;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.math.BigDecimal;
import java.util.List;

@Mapper
public interface TopUpMapper {

    int addTopUpOrder(TopUpRecord topUpRecord);

    int updateTopUpOrder(TopUpRecord topUpRecord);

    int userTopUp(@Param("rechargeDiamond") Long diamond_num, @Param("user_id") Long user_id);

    TopUpRecord orderByOutTrade(String out_trade_no);

    int companyBalanceUpdate(@Param("balance") String balance, @Param("id") Long id);

    int companyMoneyLog(CompanyLog companyLog);

    int addTransferAli(TransferRecordsAlipay transferRecordsAlipay);

    int companyTransferBalanceUpdate(@Param("balance") String balance, @Param("id") Long id);

    BigDecimal anchorBean(@Param("userid") Long userid);

    int anchorBeanMinus(@Param("userid") Long userid, @Param("amount") BigDecimal amount);

    int editTransfer(TransferRecordsAlipay transferRecordsAlipay);

    int doTransfer(TransferRecordsAlipay transferRecordsAlipay);

    int underwayTransfer(TransferRecordsAlipay transferRecordsAlipay);

    TransferRecordsAlipay underwayQuery(@Param("outBizNo") String outBizNo);

    int addFamilyTransferAli(TransferRecordsAlipay transferRecordsAlipay);

    int updateIndex(String value);

    BigDecimal getFamilyBalance(@Param("userids") List<String> userids);

    int addNotify(@Param("orderId") String orderId, @Param("notify") String notyfy);

    int addSix(BigDecimal six);
    int anchorBeanPlus(@Param("amount")String amount,@Param("userid")Long userid);
    List<String> findUnderwayTopUp(@Param("startTime") String startTime, @Param("endTime") String endTime);

    String findTopUpConfig();
    int findFirst12Status(@Param("userId")Long userId);
    int addFirst12Used(@Param("userId")Long userId,@Param("useTime")String useTime);
    int ediTopUpOrderFirst(TopUpRecord topUpRecord);
    UserInfo findUserById(Long userId);
    UserInfo findUserByPhone(String phone);
    TopUpRecord findTopUpResult(String order);
}
