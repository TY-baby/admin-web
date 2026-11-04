// 建议自己从官网copy
package com.feitu.common.utils;

import com.aliyuncs.DefaultAcsClient;
import com.aliyuncs.IAcsClient;
import com.aliyuncs.dysmsapi.model.v20170525.SendSmsRequest;
import com.aliyuncs.dysmsapi.model.v20170525.SendSmsResponse;
import com.aliyuncs.exceptions.ClientException;
import com.aliyuncs.profile.DefaultProfile;

/**
 * 短信发送工具类
 */
public class SMSUtils {

    public static void sendMessage(String phoneNumbers,String param) {
        DefaultProfile profile = DefaultProfile.getProfile("cn-hangzhou", System.getenv("FEITU_ALI_SMS_AK"), System.getenv("FEITU_ALI_SMS_SK"));
        IAcsClient client = new DefaultAcsClient(profile);
        SendSmsRequest request = new SendSmsRequest();
        request.setSysRegionId("cn-hangzhou");
        request.setPhoneNumbers(phoneNumbers); //手机号
        request.setSignName("xgang"); //签名
        request.setTemplateCode("SMS_282085066"); //模板code
        request.setTemplateParam("{\"code\":\"" + param + "\"}");
        try {
            SendSmsResponse response = client.getAcsResponse(request);
            System.out.println("短信发送成功");
        } catch (ClientException e) {
            e.printStackTrace();
        }

    }

}
