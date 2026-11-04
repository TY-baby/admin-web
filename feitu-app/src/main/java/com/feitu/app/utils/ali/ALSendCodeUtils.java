package com.feitu.app.utils.ali;

import com.aliyun.auth.credentials.Credential;
import com.aliyun.auth.credentials.provider.StaticCredentialProvider;
import com.aliyun.sdk.service.dysmsapi20170525.AsyncClient;
import com.aliyun.sdk.service.dysmsapi20170525.models.SendSmsRequest;
import com.aliyun.sdk.service.dysmsapi20170525.models.SendSmsResponse;
import com.feitu.common.exception.base.BaseException;
import com.google.gson.Gson;
import darabonba.core.client.ClientOverrideConfiguration;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutionException;

/***
 *  \* @Date 2023/11/9 18:49
 *  \* @Author Predator
 *  \* @Description 
 *  \* 阿里云发送短信工具类
 **/
@Slf4j
@Component
public class ALSendCodeUtils {

    //id和key
    private static String SECRET_ID;
    private static String SECRET_KEY;

    //区域id
    private static String REGION_ID;
    //地区网址
    private static String ENDPOINT_OVERRIDE_URL;
    //短信魔板
    private static String TEMPLATE_CODE;
    //短信签名头
    private static String SIGN_NAME;

    @Value(value = "${ali.send.region}")
    public void setRegionId(String regionId) {
        ALSendCodeUtils.REGION_ID = regionId;
    }

    @Value(value = "${ali.send.endpointOverrideUrl}")
    public void setEndpointOverrideUrl(String endpointOverrideUrl) {
        ALSendCodeUtils.ENDPOINT_OVERRIDE_URL = endpointOverrideUrl;
    }

    @Value(value = "${ali.send.templateCode}")
    public void setTemplateCode(String templateCode) {
        ALSendCodeUtils.TEMPLATE_CODE = templateCode;
    }

    @Value(value = "${ali.send.signName}")
    public void setSignName(String signName) {
        ALSendCodeUtils.SIGN_NAME = signName;
    }

    @Value(value = "${ali.secretId}")
    public void setSecretId(String secretId) {
        ALSendCodeUtils.SECRET_ID = secretId;
    }

    @Value(value = "${ali.secretKey}")
    public void setSecretKey(String secretKey) {
        ALSendCodeUtils.SECRET_KEY = secretKey;
    }

    /***
     *	\* @param number 号码
     *	\* @param code 验证码
     *  \* @Date 2023/11/10 10:57
     *  \* @Author Predator
     *  \* @Description
     *  \*  （异步）阿里发送短信
     **/
    public static void sendCodeAli(String number, String code) {


        // 配置凭据身份验证信息，包括ak、secret、token
        StaticCredentialProvider provider = StaticCredentialProvider.create(Credential.builder()
                .accessKeyId(SECRET_ID)
                .accessKeySecret(SECRET_KEY)
                //.securityToken(System.getenv("ALIBABA_CLOUD_SECURITY_TOKEN")) // 使用 STS token
                .build());

        // 配置客户端
        AsyncClient client = AsyncClient.builder()
                .region(REGION_ID) // 区域ID
                .credentialsProvider(provider)
                //.serviceConfiguration(Configuration.create()) // 服务级别配置
                // 客户端级配置重写，可以设置Endpoint、Http请求参数等。
                .overrideConfiguration(
                        ClientOverrideConfiguration.create()
                                // Endpoint 请参考 https://api.aliyun.com/product/Dysmsapi
                                .setEndpointOverride(ENDPOINT_OVERRIDE_URL)
                        //.setConnectTimeout(Duration.ofSeconds(30))
                )
                .build();

        // API请求的参数设置
        SendSmsRequest sendSmsRequest = SendSmsRequest.builder()
                .signName(SIGN_NAME)
                .templateCode(TEMPLATE_CODE)
                .phoneNumbers(number)
                .templateParam("{\"code\":\"" + code + "\"}")
                // 请求级配置重写，可以设置Http请求参数等。
                // .requestConfiguration(RequestConfiguration.create().setHttpHeaders(new HttpHeaders()))
                .build();

        // 异步获取API请求的返回值
        CompletableFuture<SendSmsResponse> response = client.sendSms(sendSmsRequest);

        SendSmsResponse resp = null;
        try {
            resp = response.get();
            log.info(new Gson().toJson(resp));
            if (!"OK".equals(resp.getBody().getCode())) {
                throw new BaseException(resp.getBody().getMessage());
            }
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        } catch (ExecutionException e) {
            throw new RuntimeException(e);
        }

        // 最后，关闭客户端
        client.close();
    }

}
