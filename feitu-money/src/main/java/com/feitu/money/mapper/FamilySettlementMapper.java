package com.feitu.money.mapper;


import com.feitu.money.model.AnchorReceived;
import com.feitu.money.model.MoneyAnchorCycleTotal;
import com.feitu.money.model.MoneySettlementLetter;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.math.BigDecimal;
import java.util.List;

@Mapper
public interface FamilySettlementMapper {

    BigDecimal findFamilyTotalByTime(@Param("familyId") Long familyId, @Param("startTime") String startTime, @Param("endTime") String endTime);

    int createLetter(
            @Param("familyId") Long familyId,
            @Param("familyName") String familyName,
            @Param("familyCompany") String familyCompany,
            @Param("periodStartDate") String periodStartDate,
            @Param("periodEndDate") String periodEndDate,
            @Param("totalAmount") BigDecimal totalAmount,
            @Param("settlementLetterPath") String settlementLetterPath,
            @Param("status") Long status,
            @Param("hidden") Long hidden,
            @Param("isMonth") Long isMonth
    );

    List<MoneySettlementLetter> findLetterByMonth(@Param("startTime") String startTime, @Param("endTime") String endTime);

    List<Long> findFamilyIdByTime(@Param("startTime") String startTime, @Param("endTime") String endTime);

    List<Long> familyListInAnchor(@Param("startTime") String startTime, @Param("endTime") String endTime);

    List<AnchorReceived> findAnchorReceivedByTime(@Param("familyId") Long familyId, @Param("startTime") String startTime, @Param("endTime") String endTime);

    List<MoneySettlementLetter> findTimeFromLetter(@Param("familyId") Long familyId, @Param("isMonth") Long isMonth, @Param("startTime") String startTime, @Param("endTime") String endTime);

    List<String> findLetterPathByTime(@Param("familyId") Long familyId, @Param("startTime") String startTime, @Param("endTime") String endTime);

    int anchorReceiveMinus(@Param("amount")BigDecimal amount,@Param("anchorId")Long anchorId);
}
