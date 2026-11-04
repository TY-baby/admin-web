package com.feitu.common.utils.jigou.zim;

import cn.hutool.core.lang.UUID;
import cn.hutool.core.util.ObjectUtil;
import com.alibaba.fastjson2.JSONObject;
import com.feitu.common.exception.base.BaseException;
import com.feitu.common.utils.MD5Util;
import com.feitu.common.utils.jigou.zim.dto.param.modifyuserinfo.ModifyUserInfo;
import com.feitu.common.utils.jigou.zim.dto.param.queryuseronlinestate.UserInfo;
import com.feitu.common.utils.jigou.zim.dto.result.UserResult;
import com.feitu.common.utils.jigou.zim.dto.result.queryuseronlinestate.ResultStatus;
import com.feitu.common.utils.jigou.zim.dto.result.userregister.ResultInfo;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Component;
import org.springframework.util.ObjectUtils;
import org.springframework.web.reactive.function.BodyInserters;
import org.springframework.web.reactive.function.client.WebClient;
import org.springframework.web.util.UriBuilder;
import reactor.core.publisher.Mono;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/**
 * \* @author: Predator
 * \* Date: 2023/12/14 13:10
 * \* Description:
 * \ zim即构请求
 */
@Component
@Slf4j
public class ZimWebClientUtils {

    private static String appId;

    private static String serverSecret;

    private static String appSign;

    @Value("${zego-token.appId}")
    public void setAppId(String appId) {
        ZimWebClientUtils.appId = appId;
    }

    @Value("${zego-token.serverSecret}")
    public void setServerSecret(String serverSecret) {
        ZimWebClientUtils.serverSecret = serverSecret;
    }

    @Value("${zego-token.appSign}")
    public void setAppSign(String appSign) {
        ZimWebClientUtils.appSign = appSign;
    }

    //用户注册
    public static final String USER_REGISTER = "UserRegister";
    //用户在线状态
    public static final String QUERY_USER_ONLINE_STATE = "QueryUserOnlineState";
    //修改个人信息
    public static final String MODIFY_USERINFO = "ModifyUserInfo";

    //全员推送
    public static final String Send_Message_To_All_Users = "SendMessageToAllUsers";

    static WebClient webClient = WebClient.builder()
            .baseUrl("https://zim-api.zego.im/")
            .build();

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
     * @param jsonUserInfo hashMap的json数据
     * @return com.feitu.app.utils.zim.dto.result.UserRegisterResult
     * @Date 2023/12/14 20:59
     * @Author Predator
     * @Description 注册即构平台
     **/
    private static UserResult postRegister(HashMap<String, Object> jsonUserInfo) {
        log.info("向机构注册用户体 --" + jsonUserInfo.toString());
        Mono<UserResult> resultMono = webClient
                .post() // post 请求
                .uri(uriBuilder -> createUriBuilder(uriBuilder, USER_REGISTER).build()) //表单参数
                .body(BodyInserters.fromValue(jsonUserInfo)) //json请求体
                .retrieve() // 获取响应体
                .bodyToMono(UserResult.class);//响应数据类型转换
        log.info("向机构注册用户：(返回结果对象)--" + resultMono.block());
        return resultMono.block();
    }


    /**
     * @param userId id集合
     * @Date 2023/12/14 21:00
     * @Author Predator
     * @Description 根据id获取用户在线状态
     **/
    private static UserResult getOnline(List<Long> userId) {
        log.info("查询在线用户体 --" + userId);
        Mono<UserResult> resultMono = webClient
                .get() // GET 请求
                .uri(uriBuilder -> createUriBuilder(uriBuilder, QUERY_USER_ONLINE_STATE)
                        .queryParam("UserId[]", userId) //添加额外参数
                        .build())  // 请求路径
                .retrieve() // 获取响应体
                .bodyToMono(UserResult.class); //响应数据类型转换
        log.info("向机构获取用户在线状态：(返回结果对象)--" + resultMono.block());
        return resultMono.block();
    }

    /**
     * @param modifyUserInfo id集合
     * @Date 2023/12/14 21:00
     * @Author Predator
     * @Description 根据id获取修改用户信息
     **/
    private static UserResult postModifyUserInfo(HashMap<String, Object> modifyUserInfo) {
        log.info("向机构修改用户体--" + modifyUserInfo);
        Mono<UserResult> resultMono = webClient
                .post()
                .uri(uriBuilder -> createUriBuilder(uriBuilder, MODIFY_USERINFO).build())
                .body(BodyInserters.fromValue(modifyUserInfo))
                .retrieve()
                .bodyToMono(UserResult.class);

        log.info("向机构请求修改用户信息：(返回结果对象)--" + resultMono.block());
        return resultMono.block();
    }

    /***
     *	\* @param userInfo 用户信息
     *  \* @Date 2023/12/14 13:51
     *  \* @Author Predator
     *  \* @Description
     *  \*  注册一个用户到即构
     **/
    public static boolean registerOne(UserInfo userInfo) {
        ArrayList<UserInfo> userInfos = new ArrayList<>();
        userInfos.add(userInfo);
        return registerList(userInfos);
    }

    /***
     *	\* @param listInfos 用户信息集合
     *  \* @Date 2023/12/14 13:52
     *  \* @Author Predator
     *  \* @Description
     *  \* 注册一批用户到即构
     **/
    public static boolean registerList(List<UserInfo> listInfos) {
        //注册插入上线
        if (listInfos.size() > 100) {
            return false;
        }
        HashMap<String, Object> hashMap = new HashMap<>();
        hashMap.put("UserInfo", listInfos);
        UserResult result = postRegister(hashMap);
        //判断请求
        if (ObjectUtil.isNotEmpty(result.getErrorList())) {
            List<ResultInfo> errorList = result.getErrorList();
            StringBuilder errorString = new StringBuilder();

            for (ResultInfo resultInfo : errorList) {
                errorString.append("[\t用户:").append(resultInfo.getUserId())
                        .append("->错误:").append(resultInfo.getSubMessage()).append("\t]\n");
            }

            //存在用户注册失败处理
            log.info("即构错误：" + errorString);

        } else if (result.getCode() == 0) {
            return true;
        }

        return false;
    }

    /**
     * \* @param userId 用户id数组
     * \* @return boolean
     * \* @Date 2023/12/14 21:12
     * \* @Author Predator
     * \* @Description
     * \*  查询一组数据是否在线
     **/
    public static List<ResultStatus> getOnlineByIds(List<Long> userId) {
        //查询用户最大数
        if (ObjectUtils.isEmpty(userId) || userId.size() > 100) {
            throw new BaseException("没有用户或查询在线用户达上限！");
        }
        UserResult userResult = getOnline(userId);
        //判断请求
        if (userResult.getCode() != 0) {
            throw new BaseException(userResult.getMessage());
        }
        return userResult.getResult();
    }

    /**
     * \* @param listInfo 修改用户数据
     * \* @return boolean
     * \* @Date 2023/12/14 21:12
     * \* @Author Predator
     * \* @Description 修改一条数据信息
     **/
    public static boolean modifyInfoOne(ModifyUserInfo info) {
        ArrayList<ModifyUserInfo> listModifyInfo = new ArrayList<>();
        listModifyInfo.add(info);
        return modifyInfos(listModifyInfo);
    }


    /**
     * \* @param listInfo 修改用户数据
     * \* @return boolean
     * \* @Date 2023/12/14 21:12
     * \* @Author Predator
     * \* @Description 修改一组数据信息
     **/
    public static boolean modifyInfos(List<ModifyUserInfo> listModifyInfo) {
        HashMap<String, Object> hashMap = new HashMap<>();
        hashMap.put("UserInfo", listModifyInfo);
        UserResult result = postModifyUserInfo(hashMap);
        //判断请求
        List<ResultInfo> errorList = null;
        if (result.getCode() == 0
                && ObjectUtil.isNotEmpty(errorList = result.getErrorList())) {

            StringBuilder errorString = new StringBuilder();

            for (ResultInfo resultInfo : errorList) {
                errorString.append("[\t修改用户:").append(resultInfo.getUserId())
                        .append("->错误:").append(resultInfo.getSubMessage()).append("\t]\n");
            }

            log.info("修改失败错误信息：" + errorString);
        } else {
            log.info("即构修改错误码：" + result.getCode());
        }

        return true;
    }

    /**
     * FromUserId	String	是	发送方的用户 ID，需为已注册用户
     * MessageType	Number	是	消息类型，全员推送的适用类型请参考 MessageBody 说明。
     * MessageBody	Object	是	消息内容，具体参数格式请参考 MessageBody 说明。
     * SubMsgType	Number	否（但当 MessageType 为自定义消息时，必选）	具体的自定义类型。值由您定义，取值范围为 [0,200]。
     * PushType	    Number	否	推送类别：
     * 0：对在线用户进行在线推送。
     * 1：对在线用户进行在线推送，对离线用户进行离线推送。
     * 2：对所有上报了 ZPNsPushId 的用户进行离线推送。
     * @param
     * @return
     */
    public UserResult sendMessageToAllUsers(Object messageBody) {
        String SignatureNonce = UUID.randomUUID().toString();
        long Timestamp = System.currentTimeMillis() / 1000;
        String Signature = MD5Util.getMD5Hash(appId + SignatureNonce + serverSecret + Timestamp);
        Mono<String> resultMono = webClient.post().uri(uriBuilder -> {
                    UriBuilder uri = uriBuilder.queryParam("Action", Send_Message_To_All_Users)
                            .queryParam("AppId", appId)
                            .queryParam("Signature", Signature)
                            .queryParam("SignatureNonce", SignatureNonce)
                            .queryParam("Timestamp", Timestamp)
                            .queryParam("SignatureVersion", "2.0");
                    return uri.build();
                })
                .contentType(MediaType.APPLICATION_STREAM_JSON)
                .bodyValue(messageBody)
                .retrieve() // 获取响应体
                .bodyToMono(String.class) //响应数据类型转换
                .doOnError(Exception.class, err -> {  //处理异常
                    System.out.println(LocalDateTime.now() + "---发生错误：" + err.getMessage());
                });
        return JSONObject.parseObject(resultMono.block(), UserResult.class);
    }

    /**
     * FromUserId	    String	是	发送方的用户 ID。
     * ToUserId	        Array of String	是	接收方的用户 ID 列表，最大支持 100 个用户 ID。
     * MessageType	    Number	是	消息类型，单聊会话的适用类型请参考 MessageBody 说明。
     * Priority	        Number	是	消息优先级，取值如下：
     * 1：低。
     * 2：中。
     * 3：高。
     * MessageBody	    Object	是	消息内容，具体参数格式请参考 MessageBody 说明。
     * SubMsgType	    Number	否（但当 MessageType 为自定义消息时，必选）	具体的自定义类型。值由您定义，取值范围为 [0,200]。
     * SearchedContent	String	否	自定义消息的检索字段。当 MessageType 为自定义消息时，才可填写此字段，长度上限默认为 64 字节。此字段作用于客户端，除非填写了此字段，否则无法通过客户端搜索到关联的自定义消息。
     * SenderUnaware	Number	否	通过本服务端接口发送消息，请求参数中的 FromUserId（发送方用户 ID）所对应的客户端也能感知此次发送，即本参数为 0（默认）。如果需要发送者无感知，本参数填 1。
     *
     * @param fromUserId
     * @param messageType
     * @param messageBody
     * @return
     */

    public UserResult sendPeerMessage(String fromUserId, List<String> toUserId, Integer messageType, Integer priority, Object messageBody) {
        String SignatureNonce = UUID.randomUUID().toString();
        long Timestamp = System.currentTimeMillis() / 1000;
        String Signature = MD5Util.getMD5Hash(appId + SignatureNonce + serverSecret + Timestamp);
        Mono<String> resultMono = webClient
                .post() // POST 请求
                .uri(uriBuilder -> {
                    UriBuilder uri = uriBuilder.queryParam("Action", Send_Message_To_All_Users)
                            .queryParam("FromUserId", fromUserId)
                            .queryParam("ToUserId", toUserId)
                            .queryParam("MessageType", messageType)
                            .queryParam("Priority", priority)
                            .queryParam("MessageBody", messageBody)
                            .queryParam("AppId", appId)
                            .queryParam("Signature", Signature)
                            .queryParam("SignatureNonce", SignatureNonce)
                            .queryParam("Timestamp", Timestamp)
                            .queryParam("SignatureVersion", "2.0");
                    return uri.build();
                })  // 请求路径
                .retrieve() // 获取响应体
                .bodyToMono(String.class); //响应数据类型转换
        return JSONObject.parseObject(resultMono.block(), UserResult.class);
    }


}
