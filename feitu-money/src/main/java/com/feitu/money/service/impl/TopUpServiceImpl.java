package com.feitu.money.service.impl;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.feitu.money.mapper.TopUpMapper;
import com.feitu.money.model.CompanyLog;
import com.feitu.money.model.TopUpRecord;
import com.feitu.money.model.TransferRecordsAlipay;
import com.feitu.money.service.TopUpService;
import com.feitu.money.utils.PostUtil;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;
import org.springframework.dao.DuplicateKeyException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

@Service
@Slf4j
public class TopUpServiceImpl implements TopUpService {
    @Autowired
    private TopUpMapper topUpMapper;
    @Autowired
    public TopUpServiceImpl(TopUpMapper topUpMapper) {
        this.topUpMapper = topUpMapper;
    }

    @Override
    @Transactional
    public int addTopUpOrder(TopUpRecord topUpRecord) {
        return topUpMapper.addTopUpOrder(topUpRecord);
    }

    @Override
    @Transactional
    public int updateTopUpOrder(TopUpRecord topUpRecord, Long diamond_num, Long user_id
                                //, String balance,Long id
    ) {
        int i = topUpMapper.updateTopUpOrder(topUpRecord);  //用户充值表加充值记录
        int m = topUpMapper.userTopUp(diamond_num, user_id);  //用户表加钻石
        int n = 0;
        int o = 1;

        if (diamond_num != 120L || topUpMapper.findFirst12Status(user_id) != 0){
            //非12元档位
            n = 1;
        } else {
                //没充过
                n = topUpMapper.addFirst12Used(user_id, LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss")));
                TopUpRecord record = new TopUpRecord();
                record.setOutTradeNo(topUpRecord.getOutTradeNo());
                record.setRechargeDiamond(150L);
                if (n == 1) {
                    //发首充大礼包
                    o = topUpMapper.ediTopUpOrderFirst(record);
                    String result= PostUtil.doPost("http://app.mfeitu.live/titivate/shop/paymentAttire/"+user_id.toString()+"/erjnjkl1789u22354pj5tmnl2k3hj45",null);
                    log.info(user_id+"12元首充礼包"+result);
                }
                n = 1;
            }

        if (i == 0 || m == 0 || n == 0 || o == 0) {
            throw new RuntimeException("更新异常");
        }
//        topUpMapper.companyBalanceUpdate(balance,id);  //公司表加公司余额
        return 1;
    }

    @Override
    public int userTopUp(Long diamond_num, Long user_id) {
        return topUpMapper.userTopUp(diamond_num, user_id);
    }

    @Override
    public TopUpRecord orderByOutTrade(String out_trade_no) {
        return topUpMapper.orderByOutTrade(out_trade_no);
    }

    @Override
    @Transactional
    public int companyBalanceUpdate(String balance, Long id, CompanyLog companyLog) {

        int i = topUpMapper.companyBalanceUpdate(balance, id); //公司表加余额
        int m = topUpMapper.companyMoneyLog(companyLog);  //流水表加记录
        if (i == 0 || m == 0) {
            throw new RuntimeException("更新异常");
        }
        return 1;

    }

    @Override
    public int companyMoneyLog(CompanyLog companyLog) {
        return topUpMapper.companyMoneyLog(companyLog);
    }

    @Override
    @Transactional
    public int addTransferAli(TransferRecordsAlipay transferRecordsAlipay) {
        BigDecimal anchorAmount = topUpMapper.anchorBean(transferRecordsAlipay.getUserid()); //主播表查询收益余额
        //TODO 10倍修改
        BigDecimal amount = (new BigDecimal(transferRecordsAlipay.getAmount())).multiply(BigDecimal.valueOf(10));
        if (anchorAmount.compareTo(amount) >= 0) {
            int i = topUpMapper.anchorBeanMinus(transferRecordsAlipay.getUserid(), amount); //主播表减收益
            int m = topUpMapper.addTransferAli(transferRecordsAlipay); //转帐表加记录
            if (i == 0 || m == 0) {
                throw new RuntimeException("更新异常");
            }
            return 1;
        }
        return 0;
    }

    @Override
    public int companyTransferBalanceUpdate(String balance, Long id) {
        return topUpMapper.companyTransferBalanceUpdate(balance, id);
    }

    @Override
    @Transactional
    public int editTransfer(TransferRecordsAlipay transferRecordsAlipay) {
        int i = topUpMapper.editTransfer(transferRecordsAlipay);
        int m = topUpMapper.anchorBeanPlus(BigDecimal.valueOf(Long.parseLong(transferRecordsAlipay.getAmount())).multiply(BigDecimal.valueOf(10)).toString(), transferRecordsAlipay.getUserid());
        if (i == 0 || m == 0) {
            throw new RuntimeException(transferRecordsAlipay + " editTransfer更新异常");
        }
        return 1;
    }

    @Override
    public int rejectTransfer(TransferRecordsAlipay transferRecordsAlipay) {
        int i = topUpMapper.editTransfer(transferRecordsAlipay);
        return i;
    }

    @Override
    @Transactional
    public int doTransfer(TransferRecordsAlipay transferRecordsAlipay) throws RuntimeException {
        //公司表减余额
//        int i = topUpMapper.companyTransferBalanceUpdate(transferRecordsAlipay.getTransAmount(), 1L);
        //公司表加手续费
        int n = topUpMapper.addSix(BigDecimal.valueOf(Double.valueOf(transferRecordsAlipay.getSix())));
        int m = topUpMapper.doTransfer(transferRecordsAlipay);
        if (n == 0 || m == 0) {
            throw new RuntimeException("提现记录更新失败" + transferRecordsAlipay.toString());
        }
        return 1;
    }

    @Override
    public int underwayTransfer(TransferRecordsAlipay transferRecordsAlipay) {
        return topUpMapper.underwayTransfer(transferRecordsAlipay);
    }

    @Override
    public TransferRecordsAlipay underwayQuery(String outBizNo) {
        return topUpMapper.underwayQuery(outBizNo);
    }

    @Override
    public int addFamilyTransferAli(TransferRecordsAlipay transferRecordsAlipay) {
        return topUpMapper.addFamilyTransferAli(transferRecordsAlipay);
    }

    @Override
    public int updateIndex(String value) {
        return topUpMapper.updateIndex(value);
    }

    @Override
    public BigDecimal getFamilyBalance(List<String> userids) {
        return topUpMapper.getFamilyBalance(userids);
    }

    @Override
    public int addNotify(String orderId, String notyfy) {
        return topUpMapper.addNotify(orderId, notyfy);
    }

    @Override
    public LinkedHashMap<String, LinkedHashMap<String, String>> findTopUpConfig() {
        String json = topUpMapper.findTopUpConfig();
        ObjectMapper objectMapper = new ObjectMapper();
        LinkedHashMap<String, LinkedHashMap<String, String>> result;
        TypeReference<LinkedHashMap<String, LinkedHashMap<String, String>>> typeRef
                = new TypeReference<LinkedHashMap<String, LinkedHashMap<String, String>>>() {
        };
        try {
            result = objectMapper.readValue(json, typeRef);
        } catch (JsonProcessingException e) {
            throw new RuntimeException(e);
        }
        return result;
    }

    @Override
    public int findFirst12Status(Long userId) {
        return topUpMapper.findFirst12Status(userId);
    }

    @Override
    public int addFirst12Used(Long userId, String useTime) {
        return 0;
    }

    @Override
    public TopUpRecord findTopUpResult(String order) {
        return topUpMapper.findTopUpResult(order);
    }
}
