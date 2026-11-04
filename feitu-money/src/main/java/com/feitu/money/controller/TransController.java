package com.feitu.money.controller;

import cn.hutool.core.text.CharSequenceUtil;
import cn.hutool.crypto.CryptoException;
import com.feitu.common.core.domain.AjaxResult;
import com.feitu.common.exception.base.BaseException;
import com.feitu.common.utils.SecurityUtils;
import com.feitu.common.utils.uuid.SnowflakeIdWorker;
import com.feitu.money.domain.MoneyTrans;
import com.feitu.money.mapper.TransMapper;
import com.feitu.money.service.TransService;
import com.feitu.money.utils.WithdrawalLimitUtil;
import com.feitu.system.service.SysUserInformationService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/user/trans")
@Api(value = "提现", tags = "提现")
public class TransController {
    SnowflakeIdWorker idWorker = new SnowflakeIdWorker(0, 0);
    @Autowired
    private SysUserInformationService sysUserInformationService;
    @Autowired
    private TransMapper transMapper;
    @Autowired
    private TransService transService;

    @Autowired
    private WithdrawalLimitUtil withdrawalLimitUtil;

    @PostMapping("/addTrans")
    @ApiOperation("发起提现")
    public AjaxResult addTrans(@RequestBody Map<String, Object> params) {
        System.out.println(params);
        BigDecimal amount = new BigDecimal((Integer) params.get("amount"));
        // 判断大于100 并且 没有小数点amount.scale()
        boolean isAmountValid = amount.compareTo(new BigDecimal("100")) >= 0 && amount.scale() <= 0;
        if (!isAmountValid) {
            return AjaxResult.error("提现金额必须是大于等于100的整数");
        }
        //判断体现金额上限制
        if(new BigDecimal("50000").compareTo(amount) < 0){
            return AjaxResult.error("提现金额超过五万，请重新填写体现金额");
        }

        Long userId = SecurityUtils.getUserId();
        //提现判断
        withdrawalLimitUtil.validate(userId);

        MoneyTrans moneyTrans = new MoneyTrans();
        String order = "TS" + idWorker.nextId();

        //手续费
        BigDecimal transAmount = amount.multiply(new BigDecimal("0.94"));
        BigDecimal six = amount.multiply(new BigDecimal("0.06"));
        Map<String, String> userInfo;
        try {
            userInfo = sysUserInformationService.selectRealAuthInfo(userId);

        } catch (CryptoException e) {
            return AjaxResult.error("未实名");
        }
        //查找名字
        String name = transMapper.findName(userId);
        //手机号
        String mobile = transMapper.findMobile(userId);
        String identity = userInfo.get("Id_No");
        String account = String.valueOf(params.get("account"));
        //判断银行账户为null
        if (CharSequenceUtil.isEmpty(account)) {
            throw new BaseException("提现账户没有填写！");
        }
        String type = (String) params.get("type");
        String commitTime = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));
        String status = "进行中";

        moneyTrans.setUserId(userId);
        moneyTrans.setOutBizNo(order);
        moneyTrans.setAmount(amount);
        moneyTrans.setTransAmount(transAmount);
        moneyTrans.setSix(six);
        moneyTrans.setName(name);
        moneyTrans.setMobile(mobile);
        moneyTrans.setIdentity(identity);
        moneyTrans.setAccount(account);
        moneyTrans.setType(type);
        moneyTrans.setCommitTime(commitTime);
        moneyTrans.setStatus(status);
        //操作用户账户数据
        if (transService.addTrans(moneyTrans) == 1) {
            //提现添加记录
            withdrawalLimitUtil.add(userId);
            return AjaxResult.success();
        } else {
            return AjaxResult.error();
        }

    }

    @PostMapping("/findTransList")
    @ApiOperation("提现记录")
    private AjaxResult findTransList(@RequestBody Map<String, Object> params) {
        Integer pageNum = (Integer) params.get("pageNum");
        Long userId = SecurityUtils.getUserId();
        return AjaxResult.success(transService.findTransList(userId, pageNum));
    }
}
