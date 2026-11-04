package com.feitu.money.service;

import com.feitu.money.domain.MoneyTrans;

import java.util.List;
import java.util.Map;

public interface TransService {
    int addTrans(MoneyTrans moneyTrans);
    Map<String,Object> findTransList(Long userId, Integer pageNum);

}
