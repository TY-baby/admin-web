package com.feitu.money.consumer;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;

import com.feitu.money.config.AliRabbitConfig;
import com.feitu.money.config.WechatRabbitConfig;
import com.feitu.money.model.CompanyLog;
import com.feitu.money.model.TopUpRecord;
import com.feitu.money.service.TopUpService;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import lombok.extern.slf4j.Slf4j;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Map;

@Component
@Slf4j
public class NotifyConsumer {
    @Autowired
    private TopUpService topUpService;

    @RabbitListener(queues = AliRabbitConfig.QUEUE_NAME_1)
    public void handleMessage1(String message) {
        ObjectMapper objectMapper = new ObjectMapper();
        Map<String, String> params;
        try {
            params = objectMapper.readValue(message, new TypeReference<Map<String, String>>() {});
        } catch (JsonProcessingException e) {
            throw new RuntimeException("Failed to decode message from RabbitMQ", e);
        }

        //String tradeStatus = params.get("trade_status");

        TopUpRecord topUpRecord = new TopUpRecord();
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
        Date currentTime = new Date();
        String formattedTime = sdf.format(currentTime);
        topUpRecord.setEndTime(formattedTime);
        topUpRecord.setTradeNo(params.get("trade_no"));
        topUpRecord.setState(1L);

        String jsonParams = null;
        try {
            jsonParams = objectMapper.writeValueAsString(params);
        } catch (JsonProcessingException e) {
            throw new RuntimeException(e);
        }
        topUpRecord.setNotify(jsonParams);

        topUpRecord.setOutTradeNo(params.get("out_trade_no"));
        CompanyLog companyLog = new CompanyLog();
        companyLog.setAccount(params.get("seller_email"));
        companyLog.setNotifyId(params.get("notify_id"));
        companyLog.setAmount(params.get("receipt_amount"));
        companyLog.setAccountType("alipay");
        companyLog.setResourceKind("TopUp");
        companyLog.setTradeNo(params.get("trade_no"));
        companyLog.setNotify(jsonParams);
//        System.out.println(AliRabbitConfig.QUEUE_NAME_1);
        topUpService.companyBalanceUpdate(params.get("receipt_amount"), 1L, companyLog);
    }

    @RabbitListener(queues = AliRabbitConfig.QUEUE_NAME_2)
    public void handleMessage2(String message) {
        ObjectMapper objectMapper = new ObjectMapper();
        Map<String, String> params;
        try {
            params = objectMapper.readValue(message, new TypeReference<Map<String, String>>() {});
        } catch (JsonProcessingException e) {
            throw new RuntimeException("Failed to decode message from RabbitMQ", e);
        }

        //String tradeStatus = params.get("trade_status");

        TopUpRecord topUpRecord = new TopUpRecord();
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
        Date currentTime = new Date();
        String formattedTime = sdf.format(currentTime);
        topUpRecord.setEndTime(formattedTime);
        topUpRecord.setTradeNo(params.get("trade_no"));
        topUpRecord.setState(1L);

        String jsonParams = null;
        try {
            jsonParams = objectMapper.writeValueAsString(params);
        } catch (JsonProcessingException e) {
            throw new RuntimeException(e);
        }
        topUpRecord.setNotify(jsonParams);

        topUpRecord.setOutTradeNo(params.get("out_trade_no"));
        TopUpRecord topUpRecord1 = topUpService.orderByOutTrade(params.get("out_trade_no"));

        CompanyLog companyLog = new CompanyLog();
        companyLog.setAccount(params.get("seller_email"));
        companyLog.setNotifyId(params.get("notify_id"));
        companyLog.setAmount(params.get("receipt_amount"));
        companyLog.setAccountType("alipay");
        companyLog.setResourceKind("TopUp");
        companyLog.setTradeNo(params.get("trade_no"));
        companyLog.setNotify(jsonParams);
//        System.out.println(AliRabbitConfig.QUEUE_NAME_2);
        topUpService.updateTopUpOrder(topUpRecord, topUpRecord1.getRechargeDiamond(), topUpRecord1.getUserId());
    }

    @RabbitListener(queues = AliRabbitConfig.QUEUE_NAME_3)
    public void handleMessage3(String message) {
        ObjectMapper objectMapper = new ObjectMapper();
        Map<String, String> params;
        try {
            params = objectMapper.readValue(message, new TypeReference<Map<String, String>>() {});
        } catch (JsonProcessingException e) {
            throw new RuntimeException("Failed to decode message from RabbitMQ", e);
        }

//        String tradeStatus = params.get("trade_status");

        TopUpRecord topUpRecord = new TopUpRecord();
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
        Date currentTime = new Date();
        String formattedTime = sdf.format(currentTime);
        topUpRecord.setEndTime(formattedTime);
        topUpRecord.setTradeNo(params.get("trade_no"));
        topUpRecord.setState(1L);

        String jsonParams = null;
        try {
            jsonParams = objectMapper.writeValueAsString(params);
        } catch (JsonProcessingException e) {
            throw new RuntimeException(e);
        }
        topUpRecord.setNotify(jsonParams);

//        topUpRecord.setOutTradeNo(params.get("out_trade_no"));

//        CompanyLog companyLog = new CompanyLog();
//        companyLog.setAccount(params.get("seller_email"));
//        companyLog.setNotifyId(params.get("notify_id"));
//        companyLog.setAmount(params.get("receipt_amount"));
//        companyLog.setAccountType("alipay");
//        companyLog.setResourceKind("TopUp");
//        companyLog.setTradeNo(params.get("trade_no"));
//        companyLog.setNotify(jsonParams);

//        System.out.println(AliRabbitConfig.QUEUE_NAME_3);
//
//        System.out.println(params.get("receipt_amount"));
        topUpService.updateIndex(params.get("receipt_amount"));
    }

    /**
     * Wechat
     *
     *
     *
     *
     *
     *
     * @param message
     */
    @RabbitListener(queues = WechatRabbitConfig.QUEUE_NAME_1)
    public void handleMessage4(String message) {
        ObjectMapper objectMapper = new ObjectMapper();
        Map<String, Object> params;
        Gson gson1 = new Gson();
        params = gson1.fromJson(message, new TypeToken<Map<String, Object>>(){}.getType());

        //String tradeStatus = params.get("trade_status");

        TopUpRecord topUpRecord = new TopUpRecord();
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
        Date currentTime = new Date();
        String formattedTime = sdf.format(currentTime);
        topUpRecord.setEndTime(formattedTime);
        topUpRecord.setTradeNo(params.get("transaction_id").toString());
        topUpRecord.setState(1L);

        String jsonParams = null;
        try {
            jsonParams = objectMapper.writeValueAsString(params);
        } catch (JsonProcessingException e) {
            throw new RuntimeException(e);
        }
        topUpRecord.setNotify(jsonParams);

        topUpRecord.setOutTradeNo(params.get("out_trade_no").toString());
        CompanyLog companyLog = new CompanyLog();
        companyLog.setAccount(params.get("mchid").toString());
        companyLog.setNotifyId("");

        Gson gson = new Gson();
        Map<String, Object> amount = gson.fromJson(params.get("amount").toString(), new TypeToken<Map<String, Object>>(){}.getType());
        String receipt=BigDecimal.valueOf((Double) amount.get("payer_total")).multiply(BigDecimal.valueOf(0.01)).toString();

        companyLog.setAmount(receipt);
        companyLog.setAccountType("wechat");
        companyLog.setResourceKind("TopUp");
        companyLog.setTradeNo(params.get("transaction_id").toString());
        companyLog.setNotify(jsonParams);
        System.out.println(WechatRabbitConfig.QUEUE_NAME_1);

        topUpService.companyBalanceUpdate(receipt, 4L, companyLog);

    }

    @RabbitListener(queues = WechatRabbitConfig.QUEUE_NAME_2)
    public void handleMessage5(String message) {
        ObjectMapper objectMapper = new ObjectMapper();

        Map<String, Object> params;
        Gson gson1 = new Gson();
        params = gson1.fromJson(message, new TypeToken<Map<String, Object>>(){}.getType());

        //String tradeStatus = params.get("trade_status");

        TopUpRecord topUpRecord = new TopUpRecord();
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
        Date currentTime = new Date();
        String formattedTime = sdf.format(currentTime);
        topUpRecord.setEndTime(formattedTime);
        topUpRecord.setTradeNo(params.get("transaction_id").toString());
        topUpRecord.setState(1L);

        String jsonParams = null;
        try {
            jsonParams = objectMapper.writeValueAsString(params);
        } catch (JsonProcessingException e) {
            throw new RuntimeException(e);
        }
        topUpRecord.setNotify(jsonParams);

        topUpRecord.setOutTradeNo(params.get("out_trade_no").toString());
        TopUpRecord topUpRecord1 = topUpService.orderByOutTrade(params.get("out_trade_no").toString());

        CompanyLog companyLog = new CompanyLog();
        companyLog.setAccount(params.get("mchid").toString());
        companyLog.setNotifyId("");

        Gson gson = new Gson();
        Map<String, Object> amount = gson.fromJson(params.get("amount").toString(), new TypeToken<Map<String, Object>>(){}.getType());
        String receipt=BigDecimal.valueOf((Double) amount.get("payer_total")).multiply(BigDecimal.valueOf(0.01)).toString();

        companyLog.setAmount(receipt);
        companyLog.setAccountType("wechat");
        companyLog.setResourceKind("TopUp");
        companyLog.setTradeNo(params.get("transaction_id").toString());
        companyLog.setNotify(jsonParams);
        System.out.println(WechatRabbitConfig.QUEUE_NAME_2);
        topUpService.updateTopUpOrder(topUpRecord, topUpRecord1.getRechargeDiamond(), topUpRecord1.getUserId());

    }

    @RabbitListener(queues = WechatRabbitConfig.QUEUE_NAME_3)
    public void handleMessage6(String message) {
        ObjectMapper objectMapper = new ObjectMapper();
        Map<String, Object> params;
        Gson gson1 = new Gson();
        params = gson1.fromJson(message, new TypeToken<Map<String, Object>>(){}.getType());

//        String tradeStatus = params.get("trade_status");

        TopUpRecord topUpRecord = new TopUpRecord();
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
        Date currentTime = new Date();
        String formattedTime = sdf.format(currentTime);
        topUpRecord.setEndTime(formattedTime);
        topUpRecord.setTradeNo(params.get("transaction_id").toString());
        topUpRecord.setState(1L);

        String jsonParams = null;
        try {
            jsonParams = objectMapper.writeValueAsString(params);
        } catch (JsonProcessingException e) {
            throw new RuntimeException(e);
        }
        topUpRecord.setNotify(jsonParams);

//        topUpRecord.setOutTradeNo(params.get("out_trade_no"));

//        CompanyLog companyLog = new CompanyLog();
//        companyLog.setAccount(params.get("seller_email"));
//        companyLog.setNotifyId(params.get("notify_id"));
//        companyLog.setAmount(params.get("receipt_amount"));
//        companyLog.setAccountType("alipay");
//        companyLog.setResourceKind("TopUp");
//        companyLog.setTradeNo(params.get("trade_no"));
//        companyLog.setNotify(jsonParams);
        Gson gson = new Gson();
        Map<String, Object> amount = gson.fromJson(params.get("amount").toString(), new TypeToken<Map<String, Object>>(){}.getType());
        String receipt=BigDecimal.valueOf((Double) amount.get("payer_total")).multiply(BigDecimal.valueOf(0.01)).toString();

        topUpService.updateIndex(receipt);

    }
}
