package live.feitu.feituwechat.controller;

import cn.hutool.json.JSONObject;
import com.baomidou.mybatisplus.extension.api.R;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.wechat.pay.contrib.apache.httpclient.exception.HttpCodeException;
import com.wechat.pay.contrib.apache.httpclient.exception.NotFoundException;
import live.feitu.feituwechat.config.TopUpConfig;
import live.feitu.feituwechat.config.WechatConfig;
import live.feitu.feituwechat.config.WechatRabbitConfig;
import live.feitu.feituwechat.model.TopUpRecord;
import live.feitu.feituwechat.model.UserInfo;
import live.feitu.feituwechat.service.TopUpService;
import live.feitu.feituwechat.utils.AntiDupeUtil;
import live.feitu.feituwechat.utils.FindUserUtil;
import live.feitu.feituwechat.utils.SnowflakeIdWorker;
import live.feitu.feituwechat.utils.WechatPayJsApiHttpUtil;

import live.feitu.feituwechat.utils.WechatPayJsApiNotifyUtil;

import live.feitu.feituwechat.vo.WechatPayJsApiPreVO;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.amqp.core.AmqpTemplate;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.client.RestTemplate;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.io.IOException;
import java.math.BigDecimal;
import java.net.URISyntaxException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.security.*;
import java.security.spec.InvalidKeySpecException;
import java.security.spec.PKCS8EncodedKeySpec;
import java.text.SimpleDateFormat;
import java.util.*;

@RestController
@RequestMapping("/api/wechat")
@CrossOrigin(origins = "*")
@Slf4j
public class WechatPayController {
    static SnowflakeIdWorker idWorker = new SnowflakeIdWorker(0, 0);

    @Autowired
    private WechatPayJsApiHttpUtil wechatPayJsApiHttpUtil;
    @Autowired
    private WechatPayJsApiNotifyUtil wechatPayJsApiNotifyUtil;
    @Autowired
    private TopUpService topUpService;
    @Autowired
    private FindUserUtil findUserUtil;
    @Autowired
    private AmqpTemplate rabbitTemplate;
    @Autowired
    private AntiDupeUtil antiDupeUtil;

    /**
     * jsapi下单
     *
     * @param params
     * @param httpSession
     * @return
     * @throws Exception
     */
    @PostMapping("/pay")
    public Map<String, Object> pay(
            @RequestBody Map<String, String> params
            , HttpSession httpSession
    ) throws Exception {
        String openid = null;
        openid = httpSession.getAttribute("openid").toString();
        Map<String, Object> result = new HashMap<>();
        result.put("code", "400");
        result.put("msg", "failed");

        if (null == openid) {
            return result;
        }
        if (antiDupeUtil.antiDupe("wechatPay", openid, 3) == false) {
            return result;
        }

        Map<String, Object> user = findUserUtil.find(params.get("user"));
        if (user.get("msg").equals("failed")) {
            return user;
        }

        Map<String, String> topUp = topUpService.findTopUpConfig().get(params.get("TopUpId"));
        if (null == topUp) {
            return user;
        }
        log.info("用户" + openid + "准备为" + params.get("user") + "充值" + topUp);
        String order ="W" + idWorker.nextId() + "TP";
        UserInfo userInfo = (UserInfo) user.get("user");
        Long userid = userInfo.getUserId();
        TopUpRecord topUpRecord = new TopUpRecord();
        topUpRecord.setUserId(userid);
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
        Date currentTime = new Date();
        String formattedTime = sdf.format(currentTime);

        topUpRecord.setRechargeDiamond(Long.valueOf(topUp.get("diamond")));
        topUpRecord.setRechargeTime(formattedTime);
        topUpRecord.setOutTradeNo(order);
        topUpRecord.setTopUpAmount(Long.parseLong(topUp.get("amount")));
        topUpRecord.setType("3");   //类型 1支付宝H5 2支付宝APP 3微信公众号
        topUpRecord.setDelFlag(0L);
        topUpRecord.setState(0L);
        if (topUpService.addTopUpOrder(topUpRecord) == 0) {
            log.error("订单数据存储异常" + topUpRecord);
            return null;
        }

        WechatPayJsApiPreVO obj = wechatPayJsApiHttpUtil.jsApiV3(openid, order, topUp.get("price"), topUp.get("name"), topUpRecord);
        Map<String, Object> map = WechatPayJsApiPreVO.convertObjectToMap(obj);
        return map;
    }

//    @GetMapping("/queryJsApiOrderInfo")
//    public String queryJsApiOrderInfo(
//            @RequestParam("transactionId") String transactionId) throws URISyntaxException,
//            GeneralSecurityException,
//            IOException,
//            NotFoundException,
//            HttpCodeException {
//        return wechatPayJsApiHttpUtil.queryJsApiOrderInfoV3(transactionId).toString();
//    }

    /**
     * 查询用户
     *
     * @param session
     * @param params
     * @return
     */
    @PostMapping("/findUser")
    public Map<String, Object> findUser(
            HttpSession session,
            @RequestBody Map<String, String> params) {
//        String openid = null;
//        try {
//            openid = session.getAttribute("openid").toString();
//        } catch (NullPointerException e) {
//            Map<String, Object> result = new HashMap<>();
//            result.put("code", 400);
//            result.put("msg", "failed");
//            return result;
//        }
        String s = params.get("user");
//        log.info("用户" + openid + "查询" + s);
        Map<String, Object> user = findUserUtil.find(s);
        return user;
    }

    /**
     * 充值套餐
     *
     * @return
     */
    @PostMapping("/TopUpList")
    public Map<String, Object> TopUpList(
            HttpSession session
    ) {
//        String openid = null;
//        try {
//            openid = session.getAttribute("openid").toString();
//        } catch (NullPointerException e) {
//            Map<String, Object> result = new HashMap<>();
//            result.put("code", 400);
//            result.put("msg", "failed");
//            return result;
//        }
        Map<String, Object> map = new HashMap<>();
        map.put("code", 200);
        map.put("err_tips", "success");
        map.put("data", topUpService.findTopUpConfig());


        return map;
    }

    /**
     * 回调
     *
     * @param request
     * @param response
     */
    @PostMapping("/notify")
    public void wechatPayResult(HttpServletRequest request, HttpServletResponse response) {
        String result = null;
        try {
            result = wechatPayJsApiNotifyUtil.notifyV3(request, response);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
        Gson gson = new Gson();
        Map<String, Object> map = gson.fromJson(result, new TypeToken<Map<String, Object>>() {
        }.getType());
        if (map.get("trade_state").equals("SUCCESS")) {
            try {
                String orderId = (String) map.get("out_trade_no");
                log.info("充值单号" + orderId + "微信支付回调信息" + result);
                //通过插入数据库判断是否重复回调
                if (topUpService.addNotify(orderId, result) == 1) {
                    //数据库插入成功，发送到mq等待进一步处理
                    rabbitTemplate.convertAndSend(WechatRabbitConfig.EXCHANGE_NAME, WechatRabbitConfig.ROUTING_KEY, result);
                    log.info("充值单号" + orderId + "回调已发送到队列");
                } else {
                    log.warn("充值单号" + orderId + "重复回调");
                }
            } catch (Exception e) {
                log.error("微信支付回调信息发送到MQ异常，待处理:" + result + "错误:" + e.getMessage());
            }
        } else {
            log.warn("失败回调" + result);
        }
    }


//    /**
//     * 查询用户
//     *
//     * @param session
//     * @param params
//     * @return
//     */
//    @PostMapping("/findUserBrowser")
//    public Map<String, Object> findUserBrowser(
//            HttpSession session,
//            @RequestBody Map<String, String> params) {
////        String openid = null;
////        try {
////            openid = session.getAttribute("openid").toString();
////        } catch (NullPointerException e) {
////            Map<String, Object> result = new HashMap<>();
////            result.put("code", 400);
////            result.put("msg", "failed");
////            return result;
////        }
//        String s = params.get("user");
////        log.info("用户" + openid + "查询" + s);
//        Map<String, Object> user = findUserUtil.find(s);
//        return user;
//    }
//
//    /**
//     * 充值套餐
//     *
//     * @return
//     */
//    @PostMapping("/TopUpListBrowser")
//    public Map<String, Object> TopUpListBrowser(
//            HttpSession session
//    ) {
////        String openid = null;
////        try {
////            openid = session.getAttribute("openid").toString();
////        } catch (NullPointerException e) {
////            Map<String, Object> result = new HashMap<>();
////            result.put("code", 400);
////            result.put("msg", "failed");
////            return result;
////        }
//        Map<String, Object> map = new HashMap<>();
//        map.put("code", 200);
//        map.put("err_tips", "success");
//        map.put("data", topUpService.findTopUpConfig());
//
//
//        return map;
//    }
}
