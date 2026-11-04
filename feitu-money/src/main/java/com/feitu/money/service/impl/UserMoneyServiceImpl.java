package com.feitu.money.service.impl;

import cn.hutool.core.text.CharSequenceUtil;
import cn.hutool.core.util.ObjectUtil;
import com.feitu.common.exception.base.BaseException;
import com.feitu.common.utils.SecurityUtils;
import com.feitu.money.domain.MoneyAnchorExchangeLog;
import com.feitu.money.mapper.MoneyAnchorBeanMapper;
import com.feitu.money.mapper.MoneyUserDiamondMapper;
import com.feitu.money.mapper.OrderMapper;
import com.feitu.money.mapper.UserMoneyMapper;
import com.feitu.money.model.AnchorBeanRecord;
import com.feitu.money.model.ConsumeRecord;
import com.feitu.money.model.MoneyRechargeRecord;
import com.feitu.money.model.MoneyTransferRecordAlipay;
import com.feitu.money.service.MoneyAnchorExchangeLogService;
import com.feitu.money.service.UserMoneyService;
import com.feitu.system.mapper.SysUserInformationMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class UserMoneyServiceImpl implements UserMoneyService {
    @Autowired
    private UserMoneyMapper userMoneyMapper;
    @Autowired
    private SysUserInformationMapper sysUserInformationMapper;
    @Autowired
    private OrderMapper orderMapper;

    //收益mapper
    @Autowired
    private MoneyAnchorBeanMapper moneyAnchorBeanMapper;

    //账户mapper
    @Autowired
    private MoneyUserDiamondMapper moneyUserDiamondMapper;

    @Autowired
    private MoneyAnchorExchangeLogService moneyAnchorExchangeLogService;

    @Override
    public String userDiamondQuery(Long userid) {
        return userMoneyMapper.userDiamondQuery(userid);
    }

    @Override
    public List<MoneyRechargeRecord> userTopUpQuery(Long userid, Long state, Integer startRow, Integer pageSize) {
        return userMoneyMapper.userTopUpQuery(userid, state, startRow, pageSize);
    }

    @Override
    public String receivedNum(Long userid) {
        return userMoneyMapper.receivedNum(userid);
    }

    @Override
    public String lockReceivedNum(Long userid) {
        return userMoneyMapper.lockReceivedNum(userid);
    }

    @Override
    public List<MoneyTransferRecordAlipay> userTransferList(Long userid, Integer startRow, Integer pageSize) {
        return userMoneyMapper.userTransferList(userid, startRow, pageSize);
    }

    @Override
    public int diamondMinus(BigDecimal amount, Long userid) {
        return userMoneyMapper.diamondMinus(amount, userid);
    }

    @Override
    public int coinPlus(BigDecimal starCoin, Long userid) {
        return userMoneyMapper.coinPlus(starCoin, userid);
    }


    @Override
    @Transactional
    public int coinExchangeRecord(Long userid, BigDecimal amount, String createTime, Long orderid) {
        // TODO 待后续优化为统一扣钻接口

        //酷币转换不能为负
        if(amount.compareTo(BigDecimal.ZERO) < 0){
            throw new BaseException("不能转换负酷币数！");
        }

        BigDecimal beforeBalance = orderMapper.userDiamondQuery(userid);
        if (beforeBalance.compareTo(amount) < 0) {
            return -1;
        }
        BigDecimal afterBalance = beforeBalance.subtract(amount);

        int i = userMoneyMapper.diamondMinus(amount, userid);
        int m = orderMapper.addOrder(userid, amount, "exchange", String.valueOf(orderid), "", createTime, 0L, beforeBalance, afterBalance);
        int n = userMoneyMapper.coinPlus(amount, userid);
        BigDecimal beforeCoinBalance = orderMapper.userCoinQuery(userid);
        BigDecimal afterCoinBalance = beforeBalance.add(amount);
        int o = orderMapper.addCoinOrder(userid, amount, 0L, orderid, createTime, beforeCoinBalance, afterCoinBalance);
        if (i == 0) {
            throw new RuntimeException("兔币不足");
        }
        if (n == 0 || m == 0 || o == 0) {
            throw new RuntimeException("更新异常");
        }
        return 1;
    }

    @Override
    public BigDecimal findCoin(Long userid) {
        return userMoneyMapper.findCoin(userid);
    }

    @Override
    @Transactional
    public int createAccount(Long userid) {
        //TODO:创建钱包接口
        int i = userMoneyMapper.createAnchor(userid);
        int m = userMoneyMapper.createCoin(userid);
        int n = userMoneyMapper.createDiamond(userid);
        if (i == 0 || m == 0 || n == 0) {
            throw new RuntimeException("创建钱包账户错误");
        }
        return 1;
    }

    @Override
    public int transferTotal(Long userid) {
        return userMoneyMapper.transferTotal(userid);
    }

    @Override
    public int topupTotal(Long userid) {
        return userMoneyMapper.topupTotal(userid);
    }

    @Override
    public Map<String, Object> findAnchorReceivedList(Long anchorId, Integer pageNum) {
        int count = userMoneyMapper.findAnchorReceivedListCount(anchorId);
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
        List<AnchorBeanRecord> list = userMoneyMapper.findAnchorReceivedList(anchorId, offset, rows);
        for (AnchorBeanRecord anchorBeanRecord : list) {
            anchorBeanRecord.setUserNickName(sysUserInformationMapper.findNickName(anchorBeanRecord.getUserId()));
        }
        result.put("list", list);
        return result;
    }

    @Override
    public Map<String, Object> findUserConsumeList(Long userId, Integer pageNum) {
        int count = userMoneyMapper.findConsumeRecordCount(userId);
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
        List<ConsumeRecord> list = userMoneyMapper.findConsumeRecord(userId, offset, rows);
        for (ConsumeRecord consumeRecord : list) {
            if (consumeRecord.getName().equals("送礼")) {
                System.out.println(consumeRecord.getOrderId());
                System.out.println(userMoneyMapper.findGiveAnchor(consumeRecord.getOrderId()));
                consumeRecord.setAnchor(userMoneyMapper.findGiveAnchor(consumeRecord.getOrderId()));
            }
        }
        System.out.println(list);
        result.put("list", list);
        return result;
    }

    /**
     * @param money 兑换金额
     * @return boolean
     * @Date 2024/2/29 10:34
     * @Author Predator
     * @Description 收益兑换兔币
     **/
    @Override
    @Transactional
    public boolean exchangeIncome(String money) {
        if (CharSequenceUtil.isEmpty(money)) {
            throw new BaseException("提现金额不能为空！");
        }
        //金额转换
        BigDecimal decimal = new BigDecimal(money.trim());
        if(decimal.compareTo(BigDecimal.ZERO) < 0){
            throw new BaseException("不能转换负收益！");
        }

        Long userId = SecurityUtils.getUserId();
        //查询用户可提现金额
        BigDecimal bigDecimal = moneyAnchorBeanMapper.selectByUserId(userId);

        //比较收益是否足够兑换金额
        if (ObjectUtil.isNotEmpty(bigDecimal)
                && bigDecimal.compareTo(decimal) < 0) {
            throw new BaseException("用户收益不足兑换！");
        }

        //扣收益 加兔币
        if (moneyAnchorBeanMapper.reduceAnchorBean(userId, money) &&
                moneyUserDiamondMapper.addDiamondNum(userId, money)) {
            //日志
            MoneyAnchorExchangeLog moneyAnchorExchangeLog = new MoneyAnchorExchangeLog();
            moneyAnchorExchangeLog.setUserId(userId);
            moneyAnchorExchangeLog.setMoney(decimal);
            if (!moneyAnchorExchangeLogService.save(moneyAnchorExchangeLog)) {
                throw new BaseException("兑换失败！");
            }
            return true;
        }

        return false;
    }
}
