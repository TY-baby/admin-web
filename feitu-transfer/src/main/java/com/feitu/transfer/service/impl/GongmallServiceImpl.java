package com.feitu.transfer.service.impl;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.feitu.money.mapper.TopUpMapper;
import com.feitu.money.model.ConsumeRecord;
import com.feitu.system.service.SysUserInformationService;
import com.feitu.transfer.entity.MoneyGongmallTrans;
import com.feitu.transfer.mapper.GongmallMapper;
import com.feitu.transfer.service.GongmallService;
import com.feitu.transfer.utils.GongmallApiUtil;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class GongmallServiceImpl implements GongmallService {
    @Autowired
    private GongmallMapper gongmallMapper;
    @Autowired
    private SysUserInformationService sysUserInformationService;
    @Autowired
    private TopUpMapper topUpMapper;

    @Override
    @Transactional
    public int findContractStatus(Long anchorId) {
        int m = 0;
        m = gongmallMapper.findContractStatus(anchorId);
        if (m == 0) {
            Map<String, String> userInfo = sysUserInformationService.selectRealAuthInfo(anchorId);

            Map<String, Object> map = new HashMap<>();
            map.put("identity", userInfo.get("Id_No"));
            String result = GongmallApiUtil.getContractStatus(map);
            ObjectMapper objectMapper = new ObjectMapper();
            Map<String, Object> params;
            params = (new Gson()).fromJson(result, new TypeToken<Map<String, Object>>() {
            }.getType());
            Double processStatusDouble = (Double) ((Map<String, Object>) params.get("data")).get("processStatus");
            int processStatus = processStatusDouble.intValue();
            if (processStatus == 3) {
                return gongmallMapper.updateContractStatus(1, anchorId);
            } else {
                return 0;
            }

        } else if (m == 1) {
            return m;
        } else {
            return 0;
        }
    }

    @Override
    @Transactional
    public int addTrans(MoneyGongmallTrans moneyGongmallTrans) {
        BigDecimal anchorAmount = topUpMapper.anchorBean(moneyGongmallTrans.getUserId()); //主播表查询收益余额
        BigDecimal amount = moneyGongmallTrans.getAmount().multiply(new BigDecimal("10"));
        if (anchorAmount.compareTo(amount) >= 0) {
            int i = topUpMapper.anchorBeanMinus(moneyGongmallTrans.getUserId(), amount); //主播表减收益
            int m = gongmallMapper.addTrans(moneyGongmallTrans); //转帐表加记录
            if (i == 0 || m == 0) {
                throw new RuntimeException("更新异常");
            }
            return 1;
        }
        return 0;
    }

    @Override
    @Transactional
    public int editTrans(MoneyGongmallTrans moneyGongmallTrans) {
        int m = 0;
        int n = 0;
        if (moneyGongmallTrans.getStatus().equals("SUCCESS")) {
            MoneyGongmallTrans trans = gongmallMapper.findTrans(moneyGongmallTrans.getOutBizNo());
            //公司表加手续费
            n = topUpMapper.addSix(trans.getSix());
            //更新提现记录
            m = gongmallMapper.editTrans(moneyGongmallTrans);
            if (n == 0 || m == 0) {
                throw new RuntimeException("提现记录更新失败" + moneyGongmallTrans.toString()+"重复回调或异常");
            }
            return 1;
        } else if (moneyGongmallTrans.getStatus().equals("FAILED")) {
            MoneyGongmallTrans trans = gongmallMapper.findTrans(moneyGongmallTrans.getOutBizNo());
            //收益退回
            n = topUpMapper.anchorBeanPlus(trans.getAmount().multiply(new BigDecimal("10")).toString(), trans.getUserId());
            //更新提现记录
            m = gongmallMapper.editTrans(moneyGongmallTrans);
            if (n == 0 || m == 0) {
                throw new RuntimeException("提现记录更新失败" + moneyGongmallTrans.toString()+"重复回调或异常");
            }
            return 0;
        }

        return -1;
    }

    @Override
    @Transactional
    public int updTrans(MoneyGongmallTrans moneyGongmallTrans) {
        int i=0;
        int m=0;
        i= gongmallMapper.updTrans(moneyGongmallTrans);
        //收益退回
        m = topUpMapper.anchorBeanPlus(moneyGongmallTrans.getAmount().multiply(new BigDecimal("10")).toString(), moneyGongmallTrans.getUserId());
        if (i == 0 || m == 0) {
            throw new RuntimeException("提现回滚失败" + moneyGongmallTrans.toString());
        }
        return 1;
    }

    @Override
    public Map<String,Object> findTransList(Long userId, Integer pageNum) {
        int count=gongmallMapper.findTransListCount(userId);
        int rows = 20;
        int totalPages = (int) Math.ceil((double) count / rows);
        Map<String,Object> result=new HashMap<>();
        result.put("totalPages",totalPages);
        result.put("pageNum",pageNum);
        if (pageNum < 1 || pageNum > totalPages) {
            result.put("list",new ArrayList<>());
            return result;
        }
        int offset = (pageNum - 1) * rows;
        List<MoneyGongmallTrans> list=gongmallMapper.findTransList(userId,offset,rows);

        result.put("list",list);
        return result;
    }
}
