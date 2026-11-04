package com.feitu.transfer.controller;

import com.feitu.transfer.entity.ContractNotify;
import com.feitu.transfer.entity.MoneyGongmallTrans;
import com.feitu.transfer.mapper.GongmallMapper;
import com.feitu.transfer.service.GongmallService;
import com.google.gson.Gson;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DuplicateKeyException;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Map;

@Slf4j
@RestController
@RequestMapping("/api/transfer")
public class GongmallNotifyController {
    @Autowired
    private GongmallService gongmallService;
    @Autowired
    private GongmallMapper gongmallMapper;

    /**
     * API电签-电签合同完成回调
     *
     * @param params
     */
    @PostMapping("/contract_notify_url")
    public void contractNotify(@RequestBody Map<String, Object> params) {
        log.info("接收到contractNotify回调"+params.toString());


        // 必选参数
        String contractId =String.valueOf(params.get("contractId")) ;
        String name = String.valueOf(params.get("name"));
        String identity = String.valueOf(params.get("identity")) ;
        String contractFileUrl = String.valueOf(params.get("contractFileUrl"));

        // 可选参数
        String serviceId = params.get("serviceId") != null ? String.valueOf(params.get("serviceId"))  : null;
        String mobile = params.get("mobile") != null ? String.valueOf(params.get("mobile"))  : null;
        String bankAccountNo = params.get("bankAccountNo") != null ? String.valueOf(params.get("bankAccountNo"))  : null;
        String bankName = params.get("bankName") != null ? String.valueOf(params.get("bankName"))  : null;
        String alipayAccountNo = params.get("alipayAccountNo") != null ? String.valueOf(params.get("alipayAccountNo"))  : null;


        ContractNotify contractNotify=new ContractNotify();
        contractNotify.setIdentity(String.valueOf(params.get("identity")));
        contractNotify.setName(String.valueOf(params.get("name")));
        contractNotify.setContractNotify((new Gson().toJson(params)));
        contractNotify.setBankAccountNo(bankAccountNo);
        contractNotify.setAlipayAccountNo(alipayAccountNo);
        contractNotify.setAddTime(LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss")));
        try {
            int i = gongmallMapper.addContractNotify(contractNotify);
            if (i == 1) {
                log.info(params.toString()+"电签合同完成回调处理完成");
            }
        }catch (DuplicateKeyException e){
            log.warn("电签合同完成回调重复");
        }
    }

    /**
     * 回调提现结果
     *
     * @param params 包含提现结果信息的参数
     */
    @PostMapping("/trans_notify_url")
    public void transNotify(@RequestBody Map<String, Object> params) {
        //status    Integer	状态(20:成功 30:失败)
        log.info("接收到transNotify回调"+params.toString());
        try {

            String time = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));
            Object statusObj = params.get("status");
            Integer status = (Integer) params.get("status");
            if (status.equals(20)) {
                MoneyGongmallTrans moneyGongmallTrans = new MoneyGongmallTrans();
                moneyGongmallTrans.setStatus("SUCCESS");
                moneyGongmallTrans.setNotify((new Gson()).toJson(params));
                moneyGongmallTrans.setEndTime(time);
                moneyGongmallTrans.setOutBizNo(String.valueOf(params.get("requestId")));
                int i = gongmallService.editTrans(moneyGongmallTrans);
                if (i == 1) {
                    log.info(params.get("requestId") + "提现转账成功");
                } else if(i==0){
                    log.error(params.get("requestId") + "已处理，重复回调");
                }else {
                    log.error(params.get("requestId") + "处理错误");
                }
            } else {
                MoneyGongmallTrans moneyGongmallTrans = new MoneyGongmallTrans();
                moneyGongmallTrans.setStatus("FAILED");
                moneyGongmallTrans.setNotify((new Gson()).toJson(params));
                moneyGongmallTrans.setEndTime(time);
                moneyGongmallTrans.setOutBizNo(String.valueOf(params.get("requestId")));
                int i = gongmallService.editTrans(moneyGongmallTrans);
                if (i == 1) {
                    log.info(params.get("requestId") + "提现转账失败");
                } else if(i==0){
                    log.error(params.get("requestId") + "已处理，重复回调");
                }else {
                    log.error(params.get("requestId") + "处理错误");
                }
            }
        }catch (RuntimeException e){
            log.warn("回调"+params+"异常"+e.getMessage());
        }

//        // 必选参数
//        String requestId = (String) params.get("requestId");
//        String innerTradeNo = (String) params.get("innerTradeNo");
//        Integer status = (Integer) params.get("status");
//        String name = (String) params.get("name");
//        String mobile = (String) params.get("mobile");
//        BigDecimal amount = new BigDecimal(params.get("amount").toString());
//        BigDecimal currentRealWage = new BigDecimal(params.get("currentRealWage").toString());
//        String identity = (String) params.get("identity");
//        String bankName = (String) params.get("bankName");
//        String bankAccount = (String) params.get("bankAccount");
//        String dateTime = (String) params.get("dateTime");
//        String createTime = (String) params.get("createTime");
//
//        // 可选参数
//        String failReason = params.get("failReason") != null ? (String) params.get("failReason") : null;
//        BigDecimal currentTax = params.containsKey("currentTax") ? new BigDecimal(params.get("currentTax").toString()) : null;
//        BigDecimal currentManageFee = params.containsKey("currentManageFee") ? new BigDecimal(params.get("currentManageFee").toString()) : null;
//        BigDecimal currentAddTax = params.containsKey("currentAddTax") ? new BigDecimal(params.get("currentAddTax").toString()) : null;
//        BigDecimal currentAddValueTax = params.containsKey("currentAddValueTax") ? new BigDecimal(params.get("currentAddValueTax").toString()) : null;
//        String payTime = params.get("payTime") != null ? (String) params.get("payTime") : null;
//        String remark = params.get("remark") != null ? (String) params.get("remark") : null;
//        String extRemark = params.get("extRemark") != null ? (String) params.get("extRemark") : null;
    }

    /**
     * 提现退票通知
     *
     * @param params 包含提现退票信息的参数
     */
    @PostMapping("/refund_notify_url")
    public void refundNotify(@RequestBody Map<String, Object> params) {
        log.info("接收到refundNotify回调");
        log.info(params.toString());
        // 必选参数
        String requestId = (String) params.get("requestId");
        String name = (String) params.get("name");
        BigDecimal amount = new BigDecimal(params.get("amount").toString());
        String identity = (String) params.get("identity");
        String bankName = (String) params.get("bankName");
        String bankAccount = (String) params.get("bankAccount");
        String dateTime = (String) params.get("dateTime");
        String payTime = (String) params.get("payTime");
        String refundTime = (String) params.get("refundTime");

        // 可选参数
        String failReason = params.get("failReason") != null ? (String) params.get("failReason") : null;
        String mobile = params.get("mobile") != null ? (String) params.get("mobile") : null;

        // 在这里添加处理逻辑
    }

    /**
     * 账户充值回调
     *
     * @param params 包含充值结果信息的参数
     */
    @PostMapping("/recharge_notify_url")
    public void rechargeNotify(@RequestBody Map<String, Object> params) {
        log.info("接收到rechargeNotify回调");
        log.info(params.toString());
        // 所有参数都是必选
        String bankAccountNo = (String) params.get("bankAccountNo");
        String bankAccountName = (String) params.get("bankAccountName");
        String bankName = (String) params.get("bankName");
        BigDecimal amount = new BigDecimal(params.get("amount").toString());
        String bankSerialNo = (String) params.get("bankSerialNo");
        String transferTime = (String) params.get("transferTime");

        // 在这里添加处理逻辑
    }
}
