package com.feitu.money.controller;

import com.alibaba.fastjson2.JSONObject;
import com.alipay.api.AlipayApiException;
import com.alipay.api.AlipayClient;
import com.alipay.api.DefaultAlipayClient;
import com.alipay.api.internal.util.AlipaySignature;
import com.alipay.api.request.AlipayTradeAppPayRequest;
import com.alipay.api.response.AlipayTradeAppPayResponse;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.feitu.common.core.domain.AjaxResult;
import com.feitu.common.utils.AntiDupeUtil;
import com.feitu.common.utils.SecurityUtils;
import com.feitu.common.utils.uuid.SnowflakeIdWorker;
import com.feitu.money.config.AliPayAppConfig;
import com.feitu.money.config.AliRabbitConfig;
import com.feitu.money.model.TopUpRecord;
import com.feitu.money.service.TopUpService;
import com.feitu.system.service.SysUserInformationService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiImplicitParam;
import io.swagger.annotations.ApiImplicitParams;
import io.swagger.annotations.ApiOperation;
import lombok.SneakyThrows;
import lombok.extern.slf4j.Slf4j;
import org.springframework.amqp.core.AmqpTemplate;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpServletRequest;
import java.text.SimpleDateFormat;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;

@Api(value = "支付宝app支付",tags = "支付宝app支付")
@RestController
@Slf4j
@RequestMapping("/api/AliPayApp")
public class AliPayAppController {

    SnowflakeIdWorker idWorker = new SnowflakeIdWorker(0, 0);
    @Autowired
    private AmqpTemplate rabbitTemplate;
    @Autowired
    private TopUpService topUpService;

    @Autowired
    private SysUserInformationService sysUserInformationService;
@Autowired
private AntiDupeUtil antiDupeUtil;
    /**
     * 支付宝app下单接口 https://opendocs.alipay.com/open/cd12c885_alipay.trade.app.pay?pathHash=c0e35284&ref=api&scene=20
     * @param params
     * @return
     */
    @ApiOperation("支付宝接口")
    @ApiImplicitParams({@ApiImplicitParam(name ="TopUpId",value ="TopUp_id")})
    @SneakyThrows
    @PostMapping("/pay")
    public AjaxResult createPayment(@RequestBody Map<String,Object> params) {
        String userid = String.valueOf(SecurityUtils.getUserId());

//        int i=SecurityUtils.getLoginUser().getSysUserApp().getSysUserInformation().getRealAuthenticationStatus();
//        if(i==0){
//            log.warn(sysUserInformationService.selectRealAuth(Long.valueOf(userid))+"未实名无法充值");
//            return AjaxResult.error("未实名");
//        }
        if(null==userid){
            return AjaxResult.error(400,"未获取到用户id");
        }

        if(antiDupeUtil.antiDupe("createPayment",userid,2)==false){
            log.warn(sysUserInformationService.selectRealAuth(Long.valueOf(userid))+"提交过快");
            return AjaxResult.error(401,"提交过快");
        }

//        Map<String, String> map = TopUpConfig.ALL_TOPUPS.get(params.get("TopUpId"));
        Map<String, String> map = topUpService.findTopUpConfig().get(params.get("TopUpId"));
        if (null == map) {
            log.error("充值套餐id异常！请求用户："+ userid +"请求值："+params.get("TopUpId"));
            return AjaxResult.error("充值套餐id不正确");
        }
        // 创建API对应的request
        AlipayClient alipayClient = new DefaultAlipayClient(
                AliPayAppConfig.gatewayUrl,
                AliPayAppConfig.app_id,
                AliPayAppConfig.private_key,
                "json",
                AliPayAppConfig.charset,
                AliPayAppConfig.alipay_public_key,
                AliPayAppConfig.sign_type);
        AlipayTradeAppPayRequest request = new AlipayTradeAppPayRequest();
        request.setNotifyUrl(AliPayAppConfig.notify_url);
        JSONObject bizContent = new JSONObject();

        String order ="A"+ idWorker.nextId() + "TP";
        log.info(order);
        bizContent.put("out_trade_no", order);
        bizContent.put("total_amount", map.get("price"));
        bizContent.put("subject", map.get("name"));
        bizContent.put("product_code", map.get("name"));
        bizContent.put("time_expire", LocalDateTime.now().plusMinutes(30).format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"))); //订单超时时间

        TopUpRecord topUpRecord = new TopUpRecord();
        topUpRecord.setUserId(Long.parseLong(userid));
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
        Date currentTime = new Date();
        String formattedTime = sdf.format(currentTime);

        topUpRecord.setRechargeDiamond(Long.valueOf(map.get("diamond")));
        topUpRecord.setRechargeTime(formattedTime);
        topUpRecord.setOutTradeNo(order);
        topUpRecord.setTopUpAmount(Long.valueOf(map.get("amount")));
        topUpRecord.setType("2");   //类型 1支付宝H5 2支付宝APP
        topUpRecord.setDelFlag(0L);
        topUpRecord.setState(0L);
        if(topUpService.addTopUpOrder(topUpRecord)==0){
            log.error("订单数据存储异常"+topUpRecord);
            return AjaxResult.error(400,"订单数据存储异常");
        }
        request.setBizContent(bizContent.toString());
        AlipayTradeAppPayResponse response = alipayClient.sdkExecute(request);
        if(response.isSuccess()){
            log.info("充值订单"+order+"支付宝app调用成功");
            Map<String,Object> result=new HashMap<>();
            result.put("AlipayTradeAppPayResponse",response.getBody());
            result.put("order",order);
            return AjaxResult.success(result);
        } else {
            log.error("充值订单"+order+"支付宝app调用失败");
            return AjaxResult.error(400,"支付宝app调用失败");
        }
    }
    /**
     * 支付宝服务器异步通知
     */
    @PostMapping("/notify_url")
    @ResponseBody
    public String notifyUrl(HttpServletRequest request) {

        Map<String, String> params = new HashMap<>();
        Map<String, String[]> requestParams = request.getParameterMap();
        for (String name : requestParams.keySet()) {
            String[] values = requestParams.get(name);
            String valueStr = String.join(",", values);
            params.put(name, valueStr);
        }
        try {
            boolean signVerified = AlipaySignature.rsaCheckV1(
                    params,
                    AliPayAppConfig.alipay_public_key,
                    AliPayAppConfig.charset,
                    AliPayAppConfig.sign_type
            );
            if (!signVerified) {
                log.error("支付宝回调签名验证失败"+params);
                return "failure";
            }
        } catch (AlipayApiException e) {
            log.error("支付宝回调签名验证失败", e);
            return "failure";
        }
        String tradeStatus = params.get("trade_status");
        String orderId=params.get("out_trade_no");
        if ("TRADE_FINISHED".equals(tradeStatus) || "TRADE_SUCCESS".equals(tradeStatus)) {
            ObjectMapper objectMapper = new ObjectMapper();
            String jsonParams = null;
            try {
                jsonParams = objectMapper.writeValueAsString(params);
            } catch (JsonProcessingException e) {
                throw new RuntimeException(e);
            }
            try{
                log.info("充值单号" + orderId + "支付宝支付回调信息" + jsonParams);
                //通过插入数据库判断是否重复回调
                if (topUpService.addNotify(orderId, jsonParams) == 1) {
                    //数据库插入成功，发送到mq等待进一步处理
                    rabbitTemplate.convertAndSend(AliRabbitConfig.EXCHANGE_NAME, AliRabbitConfig.ROUTING_KEY, jsonParams);
                    log.info("充值单号" + orderId + "回调已发送到队列");
                } else {
                    log.warn("充值单号" +orderId+"重复回调");
                }
            }catch (Exception e){
                log.error("支付宝回调信息发送到MQ异常，待处理:" + jsonParams+"错误:"+e.getMessage());
            }
        } else {
            log.error("支付宝回调交易状态错误, tradeStatus={}"+ tradeStatus+"回调信息"+params);
            return "failure";
        }
        return "success";
    }
}
