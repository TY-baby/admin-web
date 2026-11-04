package com.feitu.common.utils.jigou.rtc;

import cn.hutool.core.lang.UUID;
import cn.hutool.core.text.CharSequenceUtil;
import cn.hutool.core.util.ObjectUtil;
import com.feitu.common.constant.Constants;
import com.feitu.common.exception.base.BaseException;
import com.feitu.common.utils.MD5Util;
import com.feitu.common.utils.jigou.rtc.dto.param.roommessages.RoomMessage;
import com.feitu.common.utils.jigou.rtc.dto.result.roommessages.RoomResult;
import com.github.houbb.sensitive.word.bs.SensitiveWordBs;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.client.WebClient;
import org.springframework.web.util.UriBuilder;
import reactor.core.publisher.Mono;

import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;

/**
 * \* @Author: Predator
 * \* @Date: 2024/2/27 18:44
 * \* @Description:
 * \
 */
@Component
@Slf4j
public class RtcWebClientUtils {

    private static String appId;

    private static String serverSecret;

    private static String appSign;

    @Value("${zego-token.appId}")
    public void setAppId(String appId) {
        RtcWebClientUtils.appId = appId;
    }

    @Value("${zego-token.serverSecret}")
    public void setServerSecret(String serverSecret) {
        RtcWebClientUtils.serverSecret = serverSecret;
    }

    @Value("${zego-token.appSign}")
    public void setAppSign(String appSign) {
        RtcWebClientUtils.appSign = appSign;
    }

    //房间用户发送消息
    public static final String SEND_BARRAGE_MESSAGE = "SendBarrageMessage";

    static WebClient webClient = WebClient
            .builder()
            .baseUrl("https://rtc-api.zego.im/").build();

    //审核词库审核
    @Autowired
    private SensitiveWordBs sensitiveWordBs;

    /**
     * @param uriBuilder web请求固定路径参数
     * @param action     web请求action表单参数
     * @return org.springframework.web.util.UriBuilder
     * @Date 2024/1/5 10:24
     * @Author Predator
     * @Description 构建固定参数的UriBuilder对象参数
     **/
    private static UriBuilder createUriBuilder(UriBuilder uriBuilder, String action) {
        //随机字符串
        String signatureNonce = UUID.randomUUID().toString();
        //时间戳
        long timestamp = System.currentTimeMillis() / 1000;

        return uriBuilder.queryParam("Action", action)
                .queryParam("AppId", appId)
                //计算签名公式
                .queryParam("Signature", MD5Util.getMD5Hash(appId + signatureNonce + serverSecret + timestamp))
                .queryParam("SignatureNonce", signatureNonce)
                .queryParam("Timestamp", timestamp)
                .queryParam("SignatureVersion", "2.0");
    }

    /**
     * @param message 房间消息体
     * @return com.feitu.common.utils.zim.dto.result.UserResult
     * @Date 2024/2/27 17:07
     * @Author Predator
     * @Description 用户发送房间消息
     **/
    private static RoomResult getSendMessages(RoomMessage message) {
        log.info("向机构发送房间消息参数--" + message);
        Mono<RoomResult> resultMono = webClient
                .get()
                .uri(uriBuilder -> {
                    try {
                        return createUriBuilder(uriBuilder, SEND_BARRAGE_MESSAGE)
                                .queryParam("RoomId", message.getRoomId())
                                .queryParam("UserId", message.getUserId())
                                .queryParam("UserName", message.getNickName())
                                .queryParam("MessageCategory", message.getMessageCategory())
                                .queryParam("MessageContent", URLEncoder.encode(message.getMessageContent(), Constants.UTF8))
                                .build();
                    } catch (UnsupportedEncodingException e) {
                        throw new RuntimeException(e);
                    }
                })
                .retrieve()
                .bodyToMono(RoomResult.class);

        log.info("向机构发送房间消息参数：(返回结果对象)--" + resultMono.block());
        return resultMono.block();
    }

    /**
     * @param message 发送消息体
     * @return boolean
     * @Date 2024/2/27 17:35
     * @Author Predator
     * @Description 用户在房间发送消息
     **/
    public boolean sendRoomMessages(RoomMessage message) {

        String text;
        //为空判断
        if (ObjectUtil.isEmpty(message) ||
                !CharSequenceUtil.isAllNotEmpty(message.getRoomId(),
                        message.getUserId(),
                        text = message.getMessageContent())) {
            return false;
        }

        //长度限制
        if (text.length() > 1024) {
            throw new BaseException("发送消息太长！");
        }

        //发送审核后内容
        message.setMessageContent(sensitiveWordBs.replace(text));

        //发送请求
        RoomResult sendMessages = getSendMessages(message);

        return sendMessages.getCode() == 0 &&
                "success".equals(sendMessages.getMessage());
    }


}
