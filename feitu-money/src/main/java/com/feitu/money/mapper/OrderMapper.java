package com.feitu.money.mapper;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.math.BigDecimal;

@Mapper
public interface OrderMapper {
    int addOrder(@Param("userid") Long userid,
                 @Param("consumeDiamond") BigDecimal consumeDiamond,
                 @Param("type") String type,
                 @Param("orderId") String orderId,
                 @Param("description") String description,
                 @Param("time") String time,
                 @Param("status") Long status,
                 @Param("beforeBalance") BigDecimal beforeBalance,
                 @Param("afterBalance") BigDecimal afterBalance);

    int minusDiamond(@Param("userid") Long userid,
                     @Param("consumeDiamond") BigDecimal consumeDiamond,
                     @Param("type") String type,
                     @Param("orderId") String orderId,
                     @Param("description") String description,
                     @Param("time") String time,
                     @Param("status") Long status);

    int anchorBeanPlus(@Param("amount") BigDecimal amount, @Param("anchorid") Long anchorid);

    int anchorBeanRecord(@Param("userid") Long userid,
                         @Param("anchorid") Long anchorid,
                         @Param("familyid") Long familyid,
                         @Param("liveRoomId") Long liveRoomId,
                         @Param("amount") BigDecimal amount,
                         @Param("time") String time,
                         @Param("orderid") Long orderid,
                         @Param("type") Long type,
                         @Param("mode") int mode);

    int minusCoin(@Param("userid") Long userid,
                  @Param("consumeDiamond") BigDecimal consumeCoin,
                  @Param("type") String type,
                  @Param("orderId") String orderId,
                  @Param("time") String time,
                  @Param("status") Long status);

    int addDiamond(@Param("userId") Long userId, @Param("amount") BigDecimal amount);

    Integer decreaseDiamond(@Param("userId") Long userId, @Param("giftDiamond") BigDecimal giftDiamond);

    BigDecimal userDiamondQuery(Long userid);

    int decreaseCoin(@Param("userId") Long userId, @Param("giftDiamond") BigDecimal giftDiamond);

    BigDecimal userCoinQuery(Long userid);
    int addCoinOrder(@Param("userid") Long userid,
                     @Param("amount") BigDecimal amount,
                     @Param("type") Long type,
                     @Param("orderid") Long orderid,
                     @Param("time") String time,
                     @Param("beforeBalance") BigDecimal beforeBalance,
                     @Param("afterBalance") BigDecimal afterBalance);

    int coinPlus(@Param("starCoin") BigDecimal starCoin, @Param("userid") Long userid);

    BigDecimal findCoin(Long userid);

    String findGuildMode(Long guildId);
    int anchorBeanLockPlus(@Param("amount") BigDecimal amount, @Param("anchorId") Long anchorId);
    int companyAccept(BigDecimal amount);

    int addCompanyCoin(BigDecimal amount);
}
