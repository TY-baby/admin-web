package com.feitu.money.service;

import com.feitu.money.model.AnchorBeanRecord;
import com.feitu.money.model.MoneyRechargeRecord;
import com.feitu.money.model.MoneyTransferRecordAlipay;
import org.apache.ibatis.annotations.Param;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;

@Service
public interface UserMoneyService {
    String userDiamondQuery(Long userid);

    List<MoneyRechargeRecord> userTopUpQuery(Long userid, Long state,  Integer startRow,Integer pageSize);

    String receivedNum(Long userid);
    String lockReceivedNum(Long userid);

    List<MoneyTransferRecordAlipay> userTransferList(@Param("userid") Long userid, @Param("startRow") Integer startRow, @Param("pageSize") Integer pageSize);
    int diamondMinus(@Param("amount") BigDecimal amount, @Param("userid")Long userid);
    int coinPlus(@Param("starCoin")BigDecimal starCoin,@Param("userid")Long userid);
    int coinExchangeRecord(@Param("userid")Long userid,@Param("amount")BigDecimal amount,@Param("createTime")String createTime,@Param("orderid")Long orderid);
    BigDecimal findCoin(Long userid);

    int createAccount(Long userid);
    int transferTotal(Long userid);
    int topupTotal(Long userid);
    Map<String,Object> findAnchorReceivedList(Long anchorId, Integer pageNum);
    Map<String,Object> findUserConsumeList(Long userId, Integer pageNum);

    /**
     * @param money 兑换金额
     * @return boolean
     * @Date 2024/2/29 10:34
     * @Author Predator
     * @Description 收益兑换兔币
     **/
    boolean exchangeIncome(String money);
}
