package com.feitu.money.controller;

import com.alibaba.fastjson.JSONObject;
import com.alipay.api.AlipayApiException;
import com.alipay.api.AlipayClient;
import com.alipay.api.DefaultAlipayClient;
import com.alipay.api.request.AlipayTradeWapPayRequest;
import com.alipay.api.response.AlipayTradeWapPayResponse;
import com.feitu.common.core.controller.BaseController;
import com.feitu.common.utils.AntiDupeUtil;
import com.feitu.common.utils.uuid.SnowflakeIdWorker;
import com.feitu.money.config.AliPayAppConfig;
import com.feitu.money.model.TopUpRecord;
import com.feitu.money.model.UserInfo;
import com.feitu.money.service.TopUpService;
import com.feitu.money.utils.AliUtils;
import com.feitu.money.utils.FindUserUtil;
import com.feitu.money.vo.AlipayBean;
import lombok.extern.slf4j.Slf4j;
import org.springframework.amqp.core.AmqpTemplate;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.web.bind.annotation.*;

import java.text.SimpleDateFormat;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Date;
import java.util.Map;

//@Api(value = "支付宝支付",tags = "支付宝支付")

@RestController
@Slf4j
@RequestMapping("/payment")
public class AlipayController extends BaseController {
    SnowflakeIdWorker idWorker = new SnowflakeIdWorker(0, 0);
    @Autowired
    private AmqpTemplate rabbitTemplate;
    @Autowired
    private TopUpService topUpService;
    @Autowired
    private RedisTemplate<String, String> redisTemplate;
    @Autowired
    private AntiDupeUtil antiDupeUtil;
    @Autowired
    private FindUserUtil findUserUtil;
    @Autowired
    private AliUtils aliUtils;
    /**
     * 支付宝支付 https://opendocs.alipay.com/open/02ivbs?scene=21&pathHash=0a6313c7
     *
     * @return
     */

//    @ApiOperation("支付宝接口")
//    @ApiImplicitParams({@ApiImplicitParam(name ="topupid",value ="TopUp_1 12元120钻 TopUp_2 30元300钻 TopUp_3 68元680钻 TopUp_4 98元980钻 TopUp_5 198元1980钻 TopUp_6 298元2980钻 TopUp_7 598元5980钻 TopUp_8 998元9980钻 TopUp_9 2998元29980钻"),@ApiImplicitParam(name ="token",value ="token")})

    @GetMapping("/pay/{user}/{TopUpId}")
    @ResponseBody
    public String aliPayTest(@PathVariable String user,@PathVariable String TopUpId) {
        AlipayClient alipayClient = new DefaultAlipayClient(
                AliPayAppConfig.gatewayUrl,
                AliPayAppConfig.app_id,
                AliPayAppConfig.private_key,
                "json",
                AliPayAppConfig.charset,
                AliPayAppConfig.alipay_public_key,
                AliPayAppConfig.sign_type
        );


//        if (antiDupeUtil.antiDupe("wechatPay", openid, 3) == false) {
//            return result;
//        }

        Map<String, Object> userResult = findUserUtil.find(user);
        if (userResult.get("msg").equals("failed")) {
            return null;
        }
        Map<String, String> map = topUpService.findTopUpConfig().get(TopUpId);
        if (null == map) {
            log.error("充值套餐id异常！请求用户："+ user +"请求值："+TopUpId);
            return null;
        }
        String order ="AH" + idWorker.nextId() + "TP";
        UserInfo userInfo = (UserInfo) userResult.get("user");
        AlipayTradeWapPayRequest request = new AlipayTradeWapPayRequest();
        request.setNotifyUrl(AliPayAppConfig.notify_url);
        request.setReturnUrl(AliPayAppConfig.return_url);
        AlipayBean alipayBean = new AlipayBean();

        log.info(order);
        alipayBean.setOut_trade_no(order);        //商户订单号
        alipayBean.setTotal_amount(map.get("price"));           //金额
        alipayBean.setSubject(map.get("name"));                 //订单标题
        JSONObject bizContent = new JSONObject();
        bizContent.put("out_trade_no", alipayBean.getOut_trade_no());   //商户订单号
        bizContent.put("total_amount", alipayBean.getTotal_amount());   //金额
        bizContent.put("subject", alipayBean.getSubject());           //订单标题
        bizContent.put("product_code", alipayBean.getSubject());              //销售产品码
        bizContent.put("time_expire", LocalDateTime.now().plusMinutes(30).format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"))); //订单超时时间

        TopUpRecord topUpRecord = new TopUpRecord();
        topUpRecord.setUserId(userInfo.getUserId());
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
        Date currentTime = new Date();
        String formattedTime = sdf.format(currentTime);

        topUpRecord.setRechargeDiamond(Long.valueOf(map.get("diamond")));
        topUpRecord.setRechargeTime(formattedTime);
        topUpRecord.setOutTradeNo(order);
        topUpRecord.setTopUpAmount(Long.valueOf(map.get("amount")));
        topUpRecord.setType("1");   //类型 1支付宝H5 2支付宝APP
        topUpRecord.setDelFlag(0L);
        topUpRecord.setState(0L);
        if(topUpService.addTopUpOrder(topUpRecord)==0){
            log.error("订单数据存储异常"+topUpRecord);
            return null;
        }

        request.setBizContent(bizContent.toString());
        log.info(bizContent.toString());
        AlipayTradeWapPayResponse response = null;
        try {
            response = alipayClient.pageExecute(request);
        } catch (AlipayApiException e) {
            throw new RuntimeException(e);
        }

        if (response.isSuccess()) {
            log.info("支付宝调用成功");
            System.out.println(response.getBody());
            return response.getBody();
        } else {
            log.error("支付宝调用失败");
            return "Failed to make payment";
        }
    }
//    @PostMapping("/pay")
//    @ResponseBody
//    public String aliPay(@RequestBody Map<String,Object> params) {
//        String topupid = (String) params.get("topupid");
//        AlipayClient alipayClient = new DefaultAlipayClient(
//                AliPayWebConfig.gatewayUrl,
//                AliPayWebConfig.app_id,
//                AliPayWebConfig.merchant_private_key,
//                "json",
//                AliPayWebConfig.charset,
//                AliPayWebConfig.alipay_public_key,
//                AliPayWebConfig.sign_type
//        );
//
//        Map<String, String> map = TopUpConfig.ALL_TOPUPS.get(topupid);
//        if (null == map) {
//            log.error("充值套餐id异常！请求用户："+SecurityUtils.getUserId()+"请求值："+topupid);
//            return "充值套餐id异常";
////            throw new IllegalArgumentException("Invalid topupid: " + topupid);
//        }
//        String userid = String.valueOf(SecurityUtils.getUserId());
//        String order = idWorker.nextId() + "TP";
//
//        AlipayTradeWapPayRequest request = new AlipayTradeWapPayRequest();
//        request.setNotifyUrl(AliPayWebConfig.notify_url);
//        request.setReturnUrl(AliPayWebConfig.return_url);
//        AlipayBean alipayBean = new AlipayBean();
//
//        log.info(order);
//        alipayBean.setOut_trade_no(order);        //商户订单号
//        alipayBean.setTotal_amount(map.get("price"));           //金额
//        alipayBean.setSubject(map.get("name"));                 //订单标题
//        JSONObject bizContent = new JSONObject();
//        bizContent.put("out_trade_no", alipayBean.getOut_trade_no());   //商户订单号
//        bizContent.put("total_amount", alipayBean.getTotal_amount());   //金额
//        bizContent.put("subject", alipayBean.getSubject());           //订单标题
//        bizContent.put("product_code", alipayBean.getSubject());              //销售产品码
//        bizContent.put("time_expire", LocalDateTime.now().plusMinutes(30).format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"))); //订单超时时间
//
//        TopUpRecord topUpRecord = new TopUpRecord();
//        topUpRecord.setUserId(Long.parseLong(userid));
//        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
//        Date currentTime = new Date();
//        String formattedTime = sdf.format(currentTime);
//
//        topUpRecord.setRechargeDiamond(Long.valueOf(map.get("diamond")));
//        topUpRecord.setRechargeTime(formattedTime);
//        topUpRecord.setOutTradeNo(order);
//        topUpRecord.setTopUpAmount(2998L);
//        topUpRecord.setType("1");   //类型 1支付宝 2微信
//        topUpRecord.setDelFlag(0L);
//        topUpRecord.setState(0L);
//        topUpService.addTopUpOrder(topUpRecord);
//
//        request.setBizContent(bizContent.toString());
//        log.info(bizContent.toString());
//        AlipayTradeWapPayResponse response = null;
//        try {
//            response = alipayClient.pageExecute(request);
//        } catch (AlipayApiException e) {
//            throw new RuntimeException(e);
//        }
//
//        if (response.isSuccess()) {
//            log.info("支付宝调用成功");
//            return response.getBody();
//        } else {
//            log.error("支付宝调用失败");
//            return "Failed to make payment";
//        }
//    }
//    /**
//     * 支付宝服务器异步通知
//     */
//    @SneakyThrows
//    @PostMapping("/notify_url")
//    @ResponseBody
//    public String notifyUrl(HttpServletRequest request) {
//        log.info("收到支付宝回调请求");
//        Map<String, String> params = new HashMap<>();
//        Map<String, String[]> requestParams = request.getParameterMap();
//        for (String name : requestParams.keySet()) {
//            String[] values = requestParams.get(name);
//            String valueStr = String.join(",", values);
//            params.put(name, valueStr);
//        }
//        try {
//            boolean signVerified = AlipaySignature.rsaCheckV1(
//                    params,
//                    AliPayWebConfig.alipay_public_key,
//                    AliPayWebConfig.charset,
//                    AliPayWebConfig.sign_type
//            );
//            if (!signVerified) {
//                log.error("支付宝回调签名验证失败");
//                return "failure";
//            }
//        } catch (AlipayApiException e) {
//            log.error("支付宝回调签名验证失败", e);
//            return "failure";
//        }
//        log.info("支付宝回调签名验证成功");
//        String tradeStatus = params.get("trade_status");
//
//        if ("TRADE_FINISHED".equals(tradeStatus) || "TRADE_SUCCESS".equals(tradeStatus)) {
//            log.info("处理成功逻辑");
//            ObjectMapper objectMapper = new ObjectMapper();
//            String jsonParams = objectMapper.writeValueAsString(params);
//            rabbitTemplate.convertAndSend(RabbitConfig.EXCHANGE_NAME, RabbitConfig.ROUTING_KEY, jsonParams);
//            log.info("消息已发送到队列");
//        } else {
//            log.error("支付宝回调交易状态错误, tradeStatus={}", tradeStatus);
//            return "failure";
//        }
//        return "success";
//    }
//
//    /**
//     * 支付成功后的页面跳转
//     */
//    @GetMapping("/return_url")
//    public ResponseEntity<String> returnUrl() {
//        log.info("支付成功，跳转到支付成功页面");
//
//        String html = "<!DOCTYPE html>" +
//                "<html>" +
//                "<head>" +
//                "<meta charset=\"UTF-8\">" +
//                "<meta name=\"viewport\" content=\"width=device-width, initial-scale=1, maximum-scale=1, user-scalable=no\">" +
//                "<title>支付成功</title>" +
//                "<style>" +
//                "    body { font-family: 'Arial', sans-serif; text-align: center; padding-top: 40vh; }" +
//                "    h3 { color: #4CAF50; }" +
//                "    .return-btn {" +
//                "        display: inline-block;" +
//                "        padding: 10px 20px;" +
//                "        background-color: #108ee9;" +
//                "        color: white;" +
//                "        border-radius: 5px;" +
//                "        border: none;" +
//                "        cursor: pointer;" +
//                "        margin-top: 20px;" +
//                "    }" +
//                "    .return-btn:focus {" +
//                "        outline: none;" +
//                "    }" +
//                "</style>" +
//                "</head>" +
//                "<body>" +
//                "<h3>支付成功！</h3>" +
//                "<button class=\"return-btn\" onclick='historyBack()'>返回</button>" +
//                "<script>" +
//                "function historyBack() {" +
//                "    window.history.go(-2);" +
//                "}" +
//                "</script>" +
//                "</body>" +
//                "</html>";
//
//        return ResponseEntity.ok().contentType(MediaType.TEXT_HTML).body(html);
//    }


    /**
     * 转账 https://opendocs.alipay.com/open/309/106236?pathHash=97724ae4
     *
     * @param outBizNo
     * @param status
     * @param note
     * @return
     */
//    @SneakyThrows
//    @PostMapping("/doTransfer")
//    public ResponseEntity<String> doTransfer(
//            @RequestParam String outBizNo,
//            @RequestParam(required = false) String status,
//            @RequestParam(required = false) String note) {
//        //TODO 公司手续费
//        String operid = String.valueOf(SecurityUtils.getUserId());
//        String oper = SecurityUtils.getUsername();
////        String operid = "1";
////        String oper = "admin";
//        TransferRecordsAlipay record = new TransferRecordsAlipay();
//        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
//        Date currentDate = new Date();
//        String formattedDate = sdf.format(currentDate);
//        record.setOutBizNo(outBizNo);
//        record.setOper(oper);
//        record.setOperid(Long.valueOf(operid));
//        record.setEditTime(formattedDate);
//        //拒绝提现
//        if ("REJECTED".equals(status)) {
//            record.setStatus(status);
//            if (topUpService.editTransfer(record) == 1) {
//                return ResponseEntity.ok("{\"code\":200,\"err_tips\":\"success\",\"status\":\"REJECTED\"}");
//            } else {
//                return ResponseEntity.status(400).body("{\"code\":400,\"err_tips\":\"FAILED\"}");
//            }
//        }
//        //进行中
//        if ("UNDERWAY".equals(status)==false){
//            return ResponseEntity.status(400).body("{\"code\":400,\"err_tips\":\"FAILED\"}");
//        }
//        record.setStatus(status);
//        if (topUpService.underwayTransfer(record) == 0) {
//            return ResponseEntity.status(400).body("{\"code\":400,\"err_tips\":\"REPEAT OR FAILED\"}");
//        }
//
//
//        TransferRecordsAlipay transferRecordsAlipay = topUpService.underwayQuery(outBizNo);
//
//
//        AlipayFundTransUniTransferResponse response = aliUtils.transferAli(outBizNo,transferRecordsAlipay.getAccount(),transferRecordsAlipay.getName(),transferRecordsAlipay.getTransAmount(),note);
//
//
//        if (response.isSuccess()) {
//            log.info("转账成功");
//
//            transferRecordsAlipay.setPayFundOrderId(response.getPayFundOrderId());
//            transferRecordsAlipay.setOrderId(response.getOrderId());
//            transferRecordsAlipay.setStatus(response.getStatus());
//            transferRecordsAlipay.setTransDate(response.getTransDate());
//            transferRecordsAlipay.setResponseBody(response.getBody());
//            transferRecordsAlipay.setOper(oper);
//            transferRecordsAlipay.setOperid(Long.valueOf(operid));
//            transferRecordsAlipay.setEditTime(formattedDate);
//
//            topUpService.doTransfer(transferRecordsAlipay);     //公司记录表加记录
////            topUpService.companyTransferBalanceUpdate(transferRecordsAlipay.getTransAmount(), 1L);      //公司
//
//            return ResponseEntity.ok("{\"code\":200,\"err_tips\":\"success\",\"status\":\"SUCCESS\"}");
//        } else {
//            log.error("转账失败，原因：" + response.getSubMsg());
//            transferRecordsAlipay.setStatus("FAILED");
//            transferRecordsAlipay.setResponseBody(response.getBody());
//            topUpService.editTransfer(transferRecordsAlipay);
//            return ResponseEntity.status(400).body("{\"code\":400,\"err_tips\":\"" + response.getSubMsg() + "\"}");
//        }
//    }

    /**
     * 提交提现申请
     *
     * @return
     */
//    @PostMapping("/UserTransferCommit")
//    public ResponseEntity<String> UserTransferCommit(@RequestBody Map<String, String> params) {
//        String userid = String.valueOf(SecurityUtils.getUserId());
//        String amount = params.get("amount");
//        String alipayAccount = params.get("alipayAccount");
//        String alipayName = params.get("alipayName");
//        Integer transferAmount;
//        try {
//            transferAmount = Integer.parseInt(amount);
//            if (transferAmount < 1) {
//                return ResponseEntity.status(400).body("{\"code\":400,\"err_tips\":\"Invalid amount.Amount should be greater than or equal to 100.\"}");
//            }
//        } catch (NumberFormatException e) {
//            return ResponseEntity.status(400).body("{\"code\":400,\"err_tips\":\"Invalid amount format.Amount should be an integer.\"}");
//        }
//
//
//        TransferRecordsAlipay transferRecordsAlipay = new TransferRecordsAlipay();
//
//        transferRecordsAlipay.setUserid(Long.valueOf(userid));
//        transferRecordsAlipay.setOutBizNo(idWorker.nextId() + "TS");
//        transferRecordsAlipay.setStatus("SUBMITTED");
//        transferRecordsAlipay.setTransAmount(amount);
//        transferRecordsAlipay.setIdentityType("ALIPAY_LOGON_ID");
//        transferRecordsAlipay.setAccount(alipayAccount);
//        transferRecordsAlipay.setName(alipayName);
//        if (topUpService.addTransferAli(transferRecordsAlipay) == 1) {
//            return ResponseEntity.ok("{\"code\":200,\"err_tips\":\"success\",\"status\":\"SUBMITTED\"}");
//        }
//        return ResponseEntity.status(400).body("{\"code\":400,\"err_tips\":\"Failed\"}");
//    }

}
