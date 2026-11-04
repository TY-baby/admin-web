package com.feitu.transfer.service;

import com.feitu.transfer.entity.MoneyGongmallTrans;

import java.util.List;
import java.util.Map;

public interface GongmallService {
    int findContractStatus(Long anchorId);

    int addTrans(MoneyGongmallTrans moneyGongmallTrans);

    int editTrans(MoneyGongmallTrans moneyGongmallTrans);

    int updTrans(MoneyGongmallTrans moneyGongmallTrans);

    Map<String,Object> findTransList(Long userId, Integer pageNum);
}
