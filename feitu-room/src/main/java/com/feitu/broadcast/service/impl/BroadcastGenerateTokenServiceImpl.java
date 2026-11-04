package com.feitu.broadcast.service.impl;

import com.feitu.broadcast.service.IBroadcastGenerateTokenService;
import com.feitu.broadcast.zego.serverassistant.utils.TokenServerAssistant;
import com.feitu.common.exception.base.BaseException;
import com.feitu.common.utils.SecurityUtils;

import org.json.simple.JSONObject;
import org.json.simple.parser.JSONParser;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import javax.crypto.Cipher;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.Base64;

/**
 * ZEGO  token生成
 *
 * @author LJ
 * @date 2023-10-14
 */
@Service
public class BroadcastGenerateTokenServiceImpl implements IBroadcastGenerateTokenService {
    @Value("${zego-token.appId}")
    private  long appId;
    @Value("${zego-token.serverSecret}")
    private String serverSecret;
    @Value("${zego-token.effectiveTimeInSeconds}")
    private int effectiveTimeInSeconds;
    /**
     *获取基础Token
     *@author LJ
     *@date 2023/10/26
     */
    @Override
    public String getBaseToken() {
//        long appId = 698289530;    // 请替换为你的 appId，从即构控制台获取
//        String serverSecret ="638d11124d6521bcc395a4934939cf77";  // 请替换为你的 serverSecret，从即构控制台获取，
        String userId = String.valueOf(SecurityUtils.getUserId());    // 请替换为用户的 userID，同一 appId 下全网唯一
//        int effectiveTimeInSeconds = 30;   // 有效时间，单位：秒
        // // 基础鉴权 token，payload字段可传空
        String payload = "{\"payload\":\"\"}";  // 填入自定义的payload值，如示例payload字段。 非必输，不传则赋值null。
         TokenServerAssistant.VERBOSE = true;    // 调试时，置为 true, 可在控制台输出更多信息；正式运行时，最好置为 false
        TokenServerAssistant.TokenInfo token = TokenServerAssistant.generateToken04(appId,  userId, serverSecret, effectiveTimeInSeconds, payload);
        if (token.data.equals(""))throw new BaseException(token.error.message);
        return token.data;
    }
    /**
     *获取权限Token
     *@author LJ
     *@date 2023/10/26
     */
    public String getAuthorityToken(String roomId){
        long appId = this.appId;    // 请替换为你的 appId，从即构控制台获取
        String serverSecret =this.serverSecret;  // 请替换为你的 serverSecret，从即构控制台获取，
        String userId = String.valueOf(SecurityUtils.getUserId());    // 请替换为用户的 userID，同一 appId 下全网唯一
        int effectiveTimeInSeconds = this.effectiveTimeInSeconds;   // 有效时间，单位：秒
        JSONObject payloadData = new JSONObject();
        payloadData.put("room_id", roomId); // 房间id，限制用户只能登录特定房间，必输。
        JSONObject privilege = new JSONObject();
        //登录房间权限 TokenServerAssistant.PrivilegeEnable 代表允许，TokenServerAssistant.PrivilegeDisable 代表不允许
        //此处代表允许登录房间
        privilege.put(TokenServerAssistant.PrivilegeKeyLogin, TokenServerAssistant.PrivilegeEnable);
        //是否允许推流 TokenServerAssistant.PrivilegeEnable 代表允许，TokenServerAssistant.PrivilegeDisable 代表不允许
        //此处代表不允许推流
        privilege.put(TokenServerAssistant.PrivilegeKeyPublish, TokenServerAssistant.PrivilegeDisable);
        payloadData.put("privilege", privilege); // 必输，登录房间、推流两个权限位必须赋值其中一个或两个。
        payloadData.put("stream_id_list", null); // 流列表，非必输
        String payload = payloadData.toJSONString();
        TokenServerAssistant.VERBOSE = false;    // 调试时，置为 true, 可在控制台输出更多信息；正式运行时，最好置为 false
        TokenServerAssistant.TokenInfo token = TokenServerAssistant.generateToken04(appId,  userId, serverSecret, effectiveTimeInSeconds, payload);
        if (token.data.equals(""))throw new BaseException(token.error.message);
        return token.data;

    }

//todo 分解token暂时无用
    public void getToken(TokenServerAssistant.TokenInfo token) {
        if (token.error == null || token.error.code == TokenServerAssistant.ErrorCode.SUCCESS) {
            System.out.println("\r\ndecrypt the token ...");
            decryptToken(token.data, serverSecret);
        }
    }

    static private void decryptToken(String token, String secretKey) {
        String noVersionToken = token.substring(2);

        byte[] tokenBytes = Base64.getDecoder().decode(noVersionToken.getBytes());
        ByteBuffer buffer = ByteBuffer.wrap(tokenBytes);
        buffer.order(ByteOrder.BIG_ENDIAN);
        long expiredTime = buffer.getLong();
        System.out.println("expiredTime: " + expiredTime);
        int IVLength = buffer.getShort();
        byte[] ivBytes = new byte[IVLength];
        buffer.get(ivBytes);
        int contentLength = buffer.getShort();
        byte[] contentBytes = new byte[contentLength];
        buffer.get(contentBytes);

        try {
            SecretKeySpec key = new SecretKeySpec(secretKey.getBytes(), "AES");
            IvParameterSpec iv = new IvParameterSpec(ivBytes);

            Cipher cipher = Cipher.getInstance("AES/CBC/PKCS5Padding");
            cipher.init(Cipher.DECRYPT_MODE, key, iv);

            byte[] rawBytes = cipher.doFinal(contentBytes);
            JSONParser parser = new JSONParser();
            JSONObject json = (JSONObject)parser.parse(new String(rawBytes));
            System.out.println(json);
        } catch (Exception e) {
            System.out.println("decrypt failed: " + e);
        }
    }

}
