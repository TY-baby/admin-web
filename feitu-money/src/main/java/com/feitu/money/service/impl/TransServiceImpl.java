package com.feitu.money.service.impl;

import com.feitu.money.domain.MoneyTrans;
import com.feitu.money.mapper.TopUpMapper;
import com.feitu.money.mapper.TransMapper;
import com.feitu.money.model.AnchorBeanRecord;
import com.feitu.money.service.TransService;
import com.feitu.system.mapper.SysUserInformationMapper;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
@Slf4j
public class TransServiceImpl implements TransService {
    @Autowired
    private TopUpMapper topUpMapper;
    @Autowired
    private TransMapper transMapper;
    @Autowired
    private SysUserInformationMapper sysUserInformationMapper;
    @Override
    @Transactional
    public int addTrans(MoneyTrans moneyTrans) {
        BigDecimal anchorAmount = topUpMapper.anchorBean(moneyTrans.getUserId()); //主播表查询收益余额
        BigDecimal amount = moneyTrans.getAmount().multiply(new BigDecimal("10"));
        if (anchorAmount.compareTo(amount) >= 0) {
            int i = topUpMapper.anchorBeanMinus(moneyTrans.getUserId(), amount); //主播表减收益
            int m = transMapper.addTrans(moneyTrans); //转帐表加记录
            if (i == 0 || m == 0) {
                throw new RuntimeException("更新异常");
            }
            return 1;
        }
        return 0;
    }

    @Override
    public Map<String, Object> findTransList(Long userId, Integer pageNum) {
        int count = transMapper.findTransListCount(userId);
        int rows = 20;
        int totalPages = (int) Math.ceil((double) count / rows);
        Map<String, Object> result = new HashMap<>();
        result.put("totalPages", totalPages);
        result.put("pageNum", pageNum);
        if (pageNum < 1 || pageNum > totalPages) {
            result.put("list", new ArrayList<>());
            return result;
        }
        int offset = (pageNum - 1) * rows;
        List<MoneyTrans> list = transMapper.findTransList(userId, offset, rows);

        result.put("list", list);
        return result;
    }
}
