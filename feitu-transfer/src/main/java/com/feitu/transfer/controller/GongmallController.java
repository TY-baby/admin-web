package com.feitu.transfer.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.feitu.common.core.domain.AjaxResult;
import com.feitu.common.utils.AntiDupeUtil;
import com.feitu.common.utils.SecurityUtils;
import com.feitu.common.utils.uuid.SnowflakeIdWorker;
import com.feitu.system.service.SysUserInformationService;
import com.feitu.transfer.config.GongmallConfig;
import com.feitu.transfer.entity.ContractNotify;
import com.feitu.transfer.entity.MoneyGongmallTrans;
import com.feitu.transfer.mapper.GongmallMapper;
import com.feitu.transfer.service.GongmallService;
import com.feitu.transfer.utils.GongmallApiUtil;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiParam;
import lombok.extern.slf4j.Slf4j;
import org.aspectj.weaver.loadtime.Aj;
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

@Slf4j
@RestController
@Api(value = "提现接口", tags = "提现接口")
@RequestMapping("/transfer")
public class GongmallController {
    @Autowired
    private GongmallService gongmallService;
    @Autowired
    private GongmallMapper gongmallMapper;
    @Autowired
    private SysUserInformationService sysUserInformationService;
    @Autowired
    private AntiDupeUtil antiDupeUtil;
    SnowflakeIdWorker idWorker = new SnowflakeIdWorker(0, 0);

    @ApiOperation(value = "查询用户签约状态", notes = "如未签约引导其去公众号签约")
    @PostMapping("/findContractStatus")
    public AjaxResult findContractStatus() {
        Long userid = SecurityUtils.getUserId();
        try {
            if (gongmallService.findContractStatus(userid) == 1) {
                return AjaxResult.success("用户已签约工猫");
            } else {
                return AjaxResult.error(400, "用户未签约工猫");
            }
        } catch (IllegalArgumentException e) {
            return AjaxResult.error(500, "查询签约异常，用户未实名或实名有误" + e.getMessage());
        } catch (cn.hutool.crypto.CryptoException e) {
            return AjaxResult.error(500, "查询签约异常，用户未实名或实名有误" + e.getMessage());
        }
    }

    @ApiOperation(value = "发起提现请求", notes = "参数集合，amount(提现金额,大于等于100的整数), bankAccount(提现账户，银行通道是银行卡，支付宝通道是支付宝账号，需要与飞兔实名信息匹配), salaryType(提现通道BANK银行 ALIPAY支付宝)")
    @PostMapping("/UserTransferCommit")
    public AjaxResult userTransferCommit(
            @ApiParam(value = "参数集合，包括amount(提现金额), bankAccount(提现账户), salaryType(提现通道)", required = true)
            @RequestBody Map<String, String> params) {
        Long userid = SecurityUtils.getUserId();
        if(!antiDupeUtil.antiDupe("userTransferCommit",userid.toString(),2)){
            return AjaxResult.error("提交过快");
        }
        if (gongmallMapper.findContractStatus(userid) == 0) {
            return AjaxResult.error(401, "请求不合规");
        }
        //提现金额 必须是大于等于100的整数
        String amount = params.get("amount");
        //提现账户
        String bankAccount = null;
        //提现通道 "salaryType":"BANK"银行 "salaryType":"ALIPAY"支付宝
        String salaryType = params.get("salaryType");
// 检查金额
        if (amount == null || !amount.matches("\\d{1,20}")) {
            return AjaxResult.error(401, "非法参数");
        }

// 检查银行账户
//        if (bankAccount == null || !bankAccount.matches("\\d{1,20}")) {
//            return AjaxResult.error(401, "非法参数");
//        }

// 检查提现通道
        if (salaryType == null || (!salaryType.equals("BANK") && !salaryType.equals("ALIPAY"))) {
            return AjaxResult.error(401, "非法参数");
        }

        Integer transferAmount;
        try {
            transferAmount = Integer.parseInt(amount);
            if (transferAmount < 100) {
                return AjaxResult.error(401, "非法参数");
            }
        } catch (NumberFormatException e) {
            return AjaxResult.error(401, "非法参数");
        }
        Map<String, String> userInfo = sysUserInformationService.selectRealAuthInfo(userid);
        String identity = userInfo.get("Id_No");
        String phonenumber = userInfo.get("phonenumber");
        String name = userInfo.get("NAME");
        ContractNotify contractNotify = gongmallMapper.findContract(identity);
        if (salaryType.equals("BANK")) {
            bankAccount = contractNotify.getBankAccountNo();
            if (bankAccount == null) {
                return AjaxResult.error("未找到银行账户");
            }
        } else if (salaryType.equals("ALIPAY")) {
            bankAccount = contractNotify.getAlipayAccountNo();
            if (bankAccount == null) {
                return AjaxResult.error("未找到支付宝账户");
            }
        } else {
            return AjaxResult.error("其他异常");
        }
        String order = idWorker.nextId() + "TS";
        BigDecimal a = new BigDecimal(amount).multiply(new BigDecimal("0.94"));
        BigDecimal b = new BigDecimal(amount).multiply(new BigDecimal("0.06"));
        LocalDateTime localDateTime = LocalDateTime.now();
        String time = localDateTime.format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));
        MoneyGongmallTrans moneyGongmallTrans = new MoneyGongmallTrans();
        moneyGongmallTrans.setUserId(userid);
        moneyGongmallTrans.setOutBizNo(order);
        moneyGongmallTrans.setStatus("SUBMITTED");
        moneyGongmallTrans.setAmount(new BigDecimal(amount));
        moneyGongmallTrans.setTransAmount(a);
        moneyGongmallTrans.setSix(b);
        moneyGongmallTrans.setName(name);
        moneyGongmallTrans.setMobile(phonenumber);
        moneyGongmallTrans.setIdentity(identity);
        moneyGongmallTrans.setBankAccount(bankAccount);
        moneyGongmallTrans.setSalaryType(salaryType);
        moneyGongmallTrans.setCommitTime(time);
        if (gongmallService.addTrans(moneyGongmallTrans) == 0) {
            return AjaxResult.error("提现下单异常，请联系客服");
        }
        if (salaryType.equals("BANK")) {
            Map<String, Object> map = new HashMap<>();

            map.put("requestId", order);
            map.put("mobile", phonenumber);
            map.put("name", name);
            map.put("amount", a);
            map.put("identity", identity);
            map.put("bankAccount", bankAccount);
            map.put("withdrawCallbackUrl", GongmallConfig.TRANS_NOTIFY_URL);
            map.put("dateTime", localDateTime.format(DateTimeFormatter.ofPattern("yyyyMMddHHmmss")));
            map.put("salaryType", "BANK");
            String s = GongmallApiUtil.doSinglePayment(map);
            ObjectMapper objectMapper = new ObjectMapper();
            Map<String, Object> result;
            result = (new Gson()).fromJson(s, new TypeToken<Map<String, Object>>() {
            }.getType());
            log.info(s);
            if (true == (boolean) result.get("success")) {
                MoneyGongmallTrans trans = new MoneyGongmallTrans();
                trans.setStatus("UNDERWAY");
                trans.setOutBizNo(order);
                gongmallMapper.updTrans(trans);
                return AjaxResult.success();
            } else {
                MoneyGongmallTrans trans = new MoneyGongmallTrans();
                trans.setStatus("FAILED");
                trans.setOutBizNo(order);
                trans.setEndTime(time);
                trans.setAmount(moneyGongmallTrans.getAmount());
                trans.setUserId(moneyGongmallTrans.getUserId());
                gongmallService.updTrans(trans);
                return AjaxResult.error();
            }
        } else {
            Map<String, Object> map = new HashMap<>();

            map.put("requestId", order);
            map.put("mobile", phonenumber);
            map.put("name", name);
            map.put("amount", a);
            map.put("identity", identity);
            map.put("bankAccount", bankAccount);
            map.put("withdrawCallbackUrl", GongmallConfig.TRANS_NOTIFY_URL);
            map.put("dateTime", localDateTime.format(DateTimeFormatter.ofPattern("yyyyMMddHHmmss")));
            map.put("salaryType", "ALIPAY");
            String s = GongmallApiUtil.doSinglePayment(map);
            ObjectMapper objectMapper = new ObjectMapper();
            Map<String, Object> result;
            result = (new Gson()).fromJson(s, new TypeToken<Map<String, Object>>() {
            }.getType());
            log.info(s);
            if (true == (boolean) result.get("success")) {
                MoneyGongmallTrans trans = new MoneyGongmallTrans();
                trans.setStatus("UNDERWAY");
                trans.setOutBizNo(order);
                gongmallMapper.updTrans(trans);
                return AjaxResult.success();
            } else {
                MoneyGongmallTrans trans = new MoneyGongmallTrans();
                trans.setStatus("FAILED");
                trans.setOutBizNo(order);
                trans.setEndTime(time);
                trans.setAmount(moneyGongmallTrans.getAmount());
                trans.setUserId(moneyGongmallTrans.getUserId());
                gongmallService.updTrans(trans);
                return AjaxResult.error("提现失败");
            }
        }

    }

    @ApiOperation(value = "查询提现详细记录", notes = "一页20条 返回值totalPages总页数 pageNum当前页数" +
            "                \"outBizNo\": \"提现单号\",\n" +
            "                \"status\": \"状态 SUBMITTED已提交UNDERWAY进行中SUCCESS成功FAILED失败\",\n" +
            "                \"amount\": 发起提现金额,\n" +
            "                \"transAmount\": 扣除手续费后实际金额\n" +
            "                \"six\": 手续费,\n" +
            "                \"salaryType\": \"类型 BANK银行 ALIPAY支付宝\",\n" +
            "                \"commitTime\": \"发起提现时间\",\n" +
            "                \"endTime\": \"提现结束时间\"")

    @PostMapping("/findTransferList")
    public AjaxResult findTransferList(@ApiParam(value = "请求页数pageNum，从1开始")
                                       @RequestBody Map<String, Integer> params) {
        Integer pageNum = params.get("pageNum");
        Long userid = SecurityUtils.getUserId();
        return AjaxResult.success(gongmallService.findTransList(userid, pageNum));
    }
}
