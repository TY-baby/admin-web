package com.feitu.transfer.mapper;

import com.feitu.transfer.entity.ContractNotify;
import com.feitu.transfer.entity.MoneyGongmallTrans;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@Mapper
public interface GongmallMapper {
    int findContractStatus(Long anchorId);
    int updateContractStatus(@Param("processStatus") Integer processStatus,@Param("anchorId")Long anchorId);
    int addTrans(MoneyGongmallTrans moneyGongmallTrans);
    int updTrans(MoneyGongmallTrans moneyGongmallTrans);
    int editTrans(MoneyGongmallTrans moneyGongmallTrans);
    MoneyGongmallTrans findTrans(String outBizNo);
    List<MoneyGongmallTrans> findTransList(@Param("userId") Long userId,@Param("offset")Integer offset,@Param("rows")Integer rows);
    int findTransListCount(Long userId);
    int addContractNotify(ContractNotify contractNotify);
    ContractNotify findContract(String identity);
}
