package com.feitu.money.controller;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.feitu.common.core.domain.AjaxResult;
import com.feitu.common.utils.SecurityUtils;
import com.feitu.common.utils.uuid.SnowflakeIdWorker;
import com.feitu.money.model.MoneyRechargeRecord;
import com.feitu.money.model.MoneyTransferRecordAlipay;
import com.feitu.money.model.TopUpRecord;
import com.feitu.money.model.TransferRecordsAlipay;
import com.feitu.money.service.OrderService;
import com.feitu.money.service.TopUpService;
import com.feitu.money.service.UserMoneyService;
import io.swagger.annotations.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Api(value = "我的钱包接口", tags = "我的钱包接口")
@RestController
@RequestMapping("/user/money")
public class UserMoneyController {
    @Autowired
    private UserMoneyService userMoneyService;
    SnowflakeIdWorker idWorker = new SnowflakeIdWorker(0, 0);
    @Autowired
    private TopUpService topUpService;

    /**
     * @param money 兑换收益金额
     * @return com.feitu.common.core.domain.AjaxResult
     * @Date 2024/2/29 10:32
     * @Author Predator
     * @Description 将收益兑换为兔币
     **/
    @GetMapping("/exchange")
    public AjaxResult exchangeIncome(String money) {
        return userMoneyService.exchangeIncome(money) ?
                AjaxResult.success("兑换成功!") : AjaxResult.error("兑换失败！");
    }

    /**
     * 我的钱包查询钻石
     *
     * @return
     */
    @ApiOperation("用户兔币数")
    @PostMapping("/userDiamondQuery")
    public ResponseEntity<String> userDiamondQuery() {
        String userid = String.valueOf(SecurityUtils.getUserId());

        String diamond = userMoneyService.userDiamondQuery(Long.valueOf(userid));
        if (diamond == null) {
            return ResponseEntity.status(400).body("{\"code\":400,\"msg\":\"failed\"}");
        }
        return ResponseEntity.ok("{\"code\":200,\"msg\":\"success\",\"diamond\":\"" + diamond + "\"}");
    }

    /**
     * 我的钱包主播收益
     *
     * @return
     */
    @ApiOperation("主播收益 received可提现 lock_received不可提现")
    @PostMapping("/receivedNum")
    public AjaxResult receivedNum() {
        String userid = String.valueOf(SecurityUtils.getUserId());

        String received = userMoneyService.receivedNum(Long.valueOf(userid));
        String lock = userMoneyService.lockReceivedNum(Long.valueOf(userid));
        if (received == null) {
            return AjaxResult.error();
        }
        String total = String.valueOf(new BigDecimal(received).add(new BigDecimal(lock)));
        String receivedAmount = String.valueOf(new BigDecimal(received).multiply(new BigDecimal("0.1")));
        Map<String, String> map = new HashMap<>();
        map.put("lock_received", lock);
        map.put("received", received);
        map.put("total", total);
        map.put("receivedAmount", receivedAmount);
        return AjaxResult.success(map);
    }

    /**
     * 充值记录
     *
     * @return
     */
    @ApiImplicitParams(@ApiImplicitParam(name = "startRow", value = "从0开始一页20每页加20"))
    @ApiOperation("充值记录 返回值示例{\n" +
            "            \"userId\": 1,\n" +
            "            \"rechargeTime\": \"2023-11-19 20:01:28\",\n" +
            "            \"endTime\": \"2023-11-22 14:35:10\",\n" +
            "            \"topUpAmount\": 1,\n" +
            "            \"rechargeDiamond\": 29980,\n" +
            "            \"outTradeNo\": \"1726193969706041344TP\",\n" +
            "            \"tradeNo\": \"4200001998202311192469706586\",\n" +
            "            \"type\": \"3\",\n" +
            "            \"state\": 1\n" +
            "        }" +
            "rechargeTime充值时间 endTime完成时间 topUpAmount价格 rechargeDiamond充值兔币 outTradeNo充值单号 tradeNo支付单号 type类型1支付宝H5 2支付宝APP 3微信公众号 state充值状态 0进行中 1成功 2失败")
    @PostMapping("/userTopUpQuery")
    public ResponseEntity<String> userTopUpQuery(@RequestBody Map<String, Object> params) {
        String userid = String.valueOf(SecurityUtils.getUserId());

        List<MoneyRechargeRecord> list = userMoneyService.userTopUpQuery(Long.valueOf(userid), 1L, (Integer) params.get("startRow"), 20);

        if (list == null || list.isEmpty()) {
            Map<String, Object> map = new HashMap<>();
            map.put("code", 200);
            map.put("msg", "操作成功");
            map.put("data", null);
            map.put("totalNum", 0);

            ObjectMapper objectMapper = new ObjectMapper();
            String json;
            try {
                json = objectMapper.writeValueAsString(map);
            } catch (JsonProcessingException e) {
                throw new RuntimeException(e);
            }

            return ResponseEntity.ok(json);
        }

        Map<String, Object> map = new HashMap<>();
        map.put("code", 200);
        map.put("msg", "success");
        map.put("data", list);
        map.put("totalNum", userMoneyService.topupTotal(Long.valueOf(userid)));

        ObjectMapper objectMapper = new ObjectMapper();
        String json;
        try {
            json = objectMapper.writeValueAsString(map);
        } catch (JsonProcessingException e) {
            throw new RuntimeException(e);
        }

        return ResponseEntity.ok(json);
    }

    /**
     * 提现记录
     *
     * @return
     */
    @ApiOperation("提现记录 返回示例{\n" +
            "            \"userId\": 1,\n" +
            "            \"outBizNo\": \"1730112077575487488TS\",\n" +
            "            \"payFundOrderId\": \"20231130020070011500840007717715\",\n" +
            "            \"status\": \"SUCCESS\",\n" +
            "            \"transAmount\": \"0.1\",\n" +
            "            \"account\": \"17608387167\",\n" +
            "            \"name\": \"夏鹏程\",\n" +
            "            \"transDate\": \"2023-11-30 14:31:44\"\n" +
            "            \"type\": 0\n" +
            "        }\n" +
            "outBizNo提现平台订单号 payFundOrderId提现平台订单号 status提现状态(SUBMITTED已提交UNDERWAY进行中SUCCESS成功FAILED失败REJECTED拒绝 transAmount提现金额 account提现账户 name账户名 transDate到账时间 type类型0支付宝 1微信 2银行卡)")
    @ApiImplicitParams(@ApiImplicitParam(name = "startRow", value = "从0开始一页20每页加20"))
    @PostMapping("/userTransferList")
    public ResponseEntity<String> userTransferList(@RequestBody Map<String, Object> params) {
        String userid = String.valueOf(SecurityUtils.getUserId());

        List<MoneyTransferRecordAlipay> list = userMoneyService.userTransferList(Long.valueOf(userid), (Integer) params.get("startRow"), 20);
//        if (list == null || list.isEmpty()) {
//            return ResponseEntity.status(400).body("{\"code\":400,\"msg\":\"failed\"}");
//        }

        Map<String, Object> map = new HashMap<>();
        map.put("code", 200);
        map.put("msg", "success");
        map.put("data", list);
        map.put("totalNum", userMoneyService.transferTotal(Long.valueOf(userid)));
        ObjectMapper objectMapper = new ObjectMapper();
        String json;
        try {
            json = objectMapper.writeValueAsString(map);
        } catch (JsonProcessingException e) {
            throw new RuntimeException(e);
        }

        return ResponseEntity.ok(json);
    }

    /**
     * 充值套餐
     *
     * @return
     */
    @ApiOperation("充值套餐")
    @PostMapping("/TopUpList")
    public ResponseEntity<String> TopUpList() {
        String userid = String.valueOf(SecurityUtils.getUserId());

        if (null == userid) {
            return ResponseEntity.status(400).body("{\"code\":400,\"msg\":\"failed\"}");
        }
        Map<String, Object> map = new HashMap<>();
        map.put("code", 200);
        map.put("msg", "success");
        map.put("data", topUpService.findTopUpConfig());
        ObjectMapper objectMapper = new ObjectMapper();
        String json;
        try {
            json = objectMapper.writeValueAsString(map);
        } catch (JsonProcessingException e) {
            throw new RuntimeException(e);
        }

        return ResponseEntity.ok(json);
    }

    //收益转钻石
//    @RequestMapping("/exchangeDiamond")
//    public AjaxResult exchange(@RequestParam String amount){
//        Long userid=SecurityUtils.getUserId();
//
//        return AjaxResult.success();
//    }
    @ApiOperation("查询酷币")
    @PostMapping("/findCoin")
    public AjaxResult findCoin() {
        Long userid = SecurityUtils.getUserId();
        Map<String, Object> map = new HashMap<>();
        map.put("userid", userid);
        map.put("coin", userMoneyService.findCoin(userid));
        return AjaxResult.success("查询成功", map);
    }

    @ApiImplicitParams(@ApiImplicitParam(name = "amount", value = "转换数量"))
    @ApiOperation("兔币转酷币")
    @PostMapping("/exchangeCoin")
    public AjaxResult exchangeCoin(@RequestBody Map<String, String> params) {
        Long userid = SecurityUtils.getUserId();
        int i = 0;
        try {
            i = userMoneyService.coinExchangeRecord(userid, new BigDecimal(params.get("amount")), DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss").format(LocalDateTime.now()), idWorker.nextId());
        } catch (RuntimeException e) {
            return AjaxResult.error(e.getMessage());
        }
        if (i == -1) {
            return AjaxResult.error("余额不足");
        }
        if (i != 1) {
            return AjaxResult.error();
        }
        return AjaxResult.success();
    }

    @Autowired
    private OrderService orderService;

    @PostMapping("/ttt")
    public String qqq() {
//        System.out.println(userMoneyService.findCoin(SecurityUtils.getUserId()));
//        orderService.editCoin(1L,BigDecimal.valueOf(605),1L,444L,DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss").format(LocalDateTime.now()));
//      orderService.userCoinToAnchor(1L,BigDecimal.valueOf(5000),1L,11L,231L,BigDecimal.valueOf(40),DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss").format(LocalDateTime.now()),534L);
        //  orderService.userToAnchor(1L,new BigDecimal(100),995484L,2L,111L,new BigDecimal(80) ,DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss").format(LocalDateTime.now()),123L,0L);
        //  orderService.minusDiamond(1L, BigDecimal.valueOf(200),"test","123456","",DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss").format(LocalDateTime.now()),0L);
        return "success";
    }

    /**
     * 提交提现申请
     *
     * @return
     */
    @PostMapping("/UserTransferCommit")
    @ApiOperation("支付宝提现 请求json参数：alipayAccount alipayName amount 提现金额必须为大于等于100的整数。\n" +
            "成功示例{\"code\":200,\"msg\":\"success\",\"status\":\"SUBMITTED\"}\n" +
            "失败示例{\"code\":400,\"msg\":\"Failed\"}")
    public ResponseEntity<String> UserTransferCommit(@RequestBody Map<String, String> params) {
        String userid = String.valueOf(SecurityUtils.getUserId());
        String amount = params.get("amount");
        String alipayAccount = params.get("alipayAccount");
        String alipayName = params.get("alipayName");
        Integer transferAmount;
        try {
            transferAmount = Integer.parseInt(amount);
            if (transferAmount < 1) {
                return ResponseEntity.status(400).body("{\"code\":400,\"msg\":\"Invalid amount.Amount should be greater than or equal to 100.\"}");
            }
        } catch (NumberFormatException e) {
            return ResponseEntity.status(400).body("{\"code\":400,\"msg\":\"Invalid amount format.Amount should be an integer.\"}");
        }


        TransferRecordsAlipay transferRecordsAlipay = new TransferRecordsAlipay();

        transferRecordsAlipay.setUserid(Long.valueOf(userid));
        transferRecordsAlipay.setOutBizNo(idWorker.nextId() + "TS");
        transferRecordsAlipay.setStatus("SUBMITTED");
        String a = String.valueOf(BigDecimal.valueOf(Long.parseLong(amount)).multiply(new BigDecimal("0.94")));
        String b = String.valueOf(BigDecimal.valueOf(Long.parseLong(amount)).multiply(new BigDecimal("0.06")));
        transferRecordsAlipay.setTransAmount(a);
        transferRecordsAlipay.setAmount(amount);
        transferRecordsAlipay.setSix(b);
        transferRecordsAlipay.setIdentityType("ALIPAY_LOGON_ID");
        transferRecordsAlipay.setAccount(alipayAccount);
        transferRecordsAlipay.setName(alipayName);
        transferRecordsAlipay.setType(0);
        if (topUpService.addTransferAli(transferRecordsAlipay) == 1) {
            return ResponseEntity.ok("{\"code\":200,\"msg\":\"success\",\"status\":\"SUBMITTED\"}");
        }
        return ResponseEntity.status(400).body("{\"code\":400,\"msg\":\"Failed\"}");
    }


    @ApiOperation(value = "查询收益详细记录", notes = "一页20条 返回值totalPages总页数 pageNum当前页数 userId送礼用户id anchorId收礼主播id familyId主播所属公会 liveRoomId收礼发生房间 amount影响收益 time发生时间 orderId收益记录id")
    @ApiResponses(value = {
            @ApiResponse(code = 200, message = "操作成功", examples = @Example(value = {
                    @ExampleProperty(mediaType = "application/json", value = "{\"msg\":\"操作成功\",\"code\":200,\"data\":{\"totalPages\":8,\"list\":[{\"userId\":829238,\"anchorId\":999999,\"familyId\":241648,\"liveRoomId\":464093,\"amount\":0.05,\"time\":\"2023-12-18 16:52:49\",\"orderId\":218521570870693888,\"type\":0},...],\"pageNum\":1}}")
            }))
    })
    @PostMapping("/AnchorReceivedList")
    public AjaxResult anchorReceivedList(
            @ApiParam(value = "请求页数，从1开始")
            @RequestBody Map<String, Object> params) {
        Integer pageNum = (Integer) params.get("pageNum");
        Long userid = SecurityUtils.getUserId();
        return AjaxResult.success(userMoneyService.findAnchorReceivedList(userid, pageNum));
    }

    @ApiOperation(value = "查询消费记录", notes = "一页20条 返回值totalPages总页数 pageNum当前页数 consumeDiamond消费兔币数 name项目名 orderId业务订单id time发生时间")
    @PostMapping("/consumeList")
    public AjaxResult consumeList(
            @ApiParam(value = "请求页数，从1开始")
            @RequestBody Map<String, Integer> params) {
        Integer pageNum = params.get("pageNum");
        Long userid = SecurityUtils.getUserId();
        return AjaxResult.success(userMoneyService.findUserConsumeList(userid, pageNum));
    }

    @ApiOperation(value = "查询12元首充状态", notes = "false未使用 true已使用")
    @PostMapping("/findFirst12Status")
    public AjaxResult findFirst12Status() {
        Long userid = SecurityUtils.getUserId();
        return AjaxResult.success(topUpService.findFirst12Status(userid) == 1);
    }

    @ApiOperation(value = "查询充值")
    @PostMapping("/findTopUpResult/{order}")
    public AjaxResult findTopUpResult(@PathVariable String order) {
        TopUpRecord topUpRecord = topUpService.findTopUpResult(order);
        Map<String, Object> map = new HashMap<>();
        if (topUpRecord.getState() == 1) {
            map.put("status", true);
            map.put("recharge", topUpRecord.getRechargeDiamond());
        } else {
            map.put("status", false);
        }
        return AjaxResult.success(map);
    }
}
