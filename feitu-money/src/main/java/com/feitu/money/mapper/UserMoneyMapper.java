package com.feitu.money.mapper;

import com.feitu.money.model.AnchorBeanRecord;
import com.feitu.money.model.ConsumeRecord;
import com.feitu.money.model.MoneyRechargeRecord;
import com.feitu.money.model.MoneyTransferRecordAlipay;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.math.BigDecimal;
import java.util.List;

@Mapper
public interface UserMoneyMapper {
    String userDiamondQuery(Long userid);

    List<MoneyRechargeRecord> userTopUpQuery(@Param("userid") Long userid, @Param("state") Long state, @Param("startRow") Integer startRow, @Param("pageSize") Integer pageSize);

    String receivedNum(Long userid);
String lockReceivedNum(Long userid);
    List<MoneyTransferRecordAlipay> userTransferList(@Param("userid") Long userid, @Param("startRow") Integer startRow, @Param("pageSize") Integer pageSize);

    int diamondMinus(@Param("amount")BigDecimal amount,@Param("userid")Long userid);
    int coinPlus(@Param("starCoin")BigDecimal starCoin,@Param("userid")Long userid);
    int coinExchangeRecord(@Param("userid")Long userid,@Param("amount")BigDecimal amount,@Param("createTime")String createTime,@Param("orderid")Long orderid);
    BigDecimal findCoin(Long userid);

    int createAnchor(Long userid);
    int createCoin(Long userid);
    int createDiamond(Long userid);
int transferTotal(Long userid);
    int topupTotal(Long userid);
    List<AnchorBeanRecord> findAnchorReceivedList(@Param("anchorId") Long anchorId,@Param("offset")Integer offset,@Param("rows")Integer rows);
    int findAnchorReceivedListCount(Long anchorId);
    List<ConsumeRecord> findConsumeRecord(@Param("userId") Long userId,@Param("offset")Integer offset,@Param("rows")Integer rows);
    int findConsumeRecordCount(Long userId);
    String findGiveAnchor(String orderId);
}
