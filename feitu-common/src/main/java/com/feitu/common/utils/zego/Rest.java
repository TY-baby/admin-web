package com.feitu.common.utils.zego;

import cn.hutool.core.lang.UUID;
import com.alibaba.fastjson2.JSON;
import com.alibaba.fastjson2.JSONObject;
import com.feitu.common.enums.ActionEnum;
import com.feitu.common.enums.ZegoErrorEnum;
import com.feitu.common.enums.ZegoProductEnum;
import com.feitu.common.exception.base.TransactionalExcepion;
import com.feitu.common.utils.MD5Util;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.*;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

import java.util.HashMap;
import java.util.Map;

import static com.feitu.common.constant.NumberConstant.STRING_138;
import static com.feitu.common.constant.NumberConstant.ZERO_STRING;

@Component
@Slf4j
public class Rest {
    @Autowired
    private RestTemplate restTemplate;
    @Value("${zego-token.appId}")
    private int appId;
    @Value("${zego-token.serverSecret}")
    private String serverSecret;
    @Value("${zego-token.appSign}")
    private String appSign;

    /**
     * get请求
     * @param zegoProductEnum 服务名
     * @param actionEnum 接口参数
     * @param param 访问参数
     * @return
     */
    public JSONObject requestGet(ZegoProductEnum zegoProductEnum, ActionEnum actionEnum, String param) {
        String signatureNonce = UUID.randomUUID().toString();
        StringBuffer url = new StringBuffer();
        url.append("https://"+ zegoProductEnum.getMsg()+"-api.zego.im/?Action="+actionEnum.getMsg());
        url.append(param);
        url.append("&AppId=" + appId);
        url.append("&SignatureNonce=" + signatureNonce);
        long unixTimestamp = System.currentTimeMillis() / 1000L;
        url.append("&Timestamp="+unixTimestamp);
        // Signature = md5(AppId + SignatureNonce + ServerSecret + Timestamp)
        String md5Hash = MD5Util.getMD5Hash(appId +signatureNonce+ serverSecret+unixTimestamp);
        url.append("&Signature=" + md5Hash);
        url.append("&SignatureVersion=2.0");


        HttpHeaders headers = new HttpHeaders();
        headers.set("Content-Type", MediaType.APPLICATION_JSON_VALUE);
        headers.set("Authorization", "Bearer your_token");
        HttpEntity<Object> requestEntity = new HttpEntity<>(headers);
        ResponseEntity<String> exchange = restTemplate.exchange(url.toString(), HttpMethod.GET, requestEntity, String.class);
        log.info("即构get请求返回数据：{}",exchange.toString());
        String body = exchange.getBody();
        JSONObject jsonObject = JSON.parseObject(body);
        String code = jsonObject.getString("Code");
        String name = ZegoErrorEnum.getName(code, zegoProductEnum.getMsg());
        jsonObject.put("msg",name);
        log.info("body：{}",jsonObject.toString());
        return jsonObject;
    }

    public  String requestPost(ZegoProductEnum zegoProductEnum, ActionEnum actionEnum, Map<String, Object> map ) {
        String signatureNonce = UUID.randomUUID().toString();
        StringBuffer url = new StringBuffer();
        url.append("https://"+ zegoProductEnum.getMsg()+"-api.zego.im/?Action="+actionEnum.getMsg());
        url.append("&AppId=" + appId);
        url.append("&SignatureNonce=" + signatureNonce);
        long unixTimestamp = System.currentTimeMillis() / 1000L;
        url.append("&Timestamp="+unixTimestamp);
        // Signature = md5(AppId + SignatureNonce + ServerSecret + Timestamp)
        String md5Hash = MD5Util.getMD5Hash(appId +signatureNonce+ serverSecret+unixTimestamp);
        url.append("&Signature=" + md5Hash);
        url.append("&SignatureVersion=2.0");
//        String url = String.format ("https://%s-api.zego.im/?Action=%s",zegoProductEnum.getMsg(),interfaceKey);
        HttpHeaders headers = new HttpHeaders();
        headers.set("Content-Type", MediaType.APPLICATION_JSON_VALUE);
        headers.set("Authorization", "Bearer your_token");
        Map<String, Object> params = new HashMap<>();
//        params.put("AppId",ConversionTypeUtiles.intTo32BitBinary(appId));
//        String signatureNonce = UUID.randomUUID().toString();
//        params.put("SignatureNonce", signatureNonce);
//        // Signature = md5(AppId + SignatureNonce + ServerSecret + Timestamp)
//        long unixTimestamp = System.currentTimeMillis() / 1000L;
//        String md5Hash = MD5Util.getMD5Hash(appId +signatureNonce+ serverSecret+unixTimestamp);
//        params.put("Signature", md5Hash);
//        params.put("SignatureVersion", "2.0");
        for (String key : map.keySet()) {
            params.put(key, map.get(key));
        }
        JSONObject jsonObject = new JSONObject(params);
        HttpEntity<Object> requestEntity = new HttpEntity<>(jsonObject,headers);
        String result = restTemplate.postForObject(url.toString(), requestEntity, String.class);
        log.info("body："+jsonObject.toString());
        log.info("即构post请求返回数据：{}",result);
        JSONObject json= JSON.parseObject(result);
        String code = json.getString("Code");
        jsonObject.put("msg", ZegoErrorEnum.getName(code,zegoProductEnum.getMsg()));
        if (!ZERO_STRING.equals(code))
            log.info(jsonObject.toString());
//            throw new TransactionalExcepion(jsonObject.toString());
        return code;

    }


}
