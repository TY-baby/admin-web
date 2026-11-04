package com.feitu.treasurebox.service.impl;

import com.feitu.common.core.domain.model.LoginUser;
import com.feitu.common.utils.SecurityUtils;
import com.feitu.common.utils.zego.message.MessageBody;
import com.feitu.common.utils.zego.message.OfflinePush;
import com.feitu.common.utils.zego.message.RequestParamVO;
import com.feitu.system.domain.SysNotice;
import com.feitu.system.mapper.FeituSysUserAppMapper;
import com.feitu.treasurebox.domain.*;
import com.feitu.treasurebox.service.ISystemMessage;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.security.MessageDigest;
import java.security.SecureRandom;
import java.util.List;

@Service
public class SystemMessageImpl implements ISystemMessage {

    @Value("${zego-token.appId}")
    private  long appId;
    @Autowired
    private FeituSysUserAppMapper feituSysUserAppMapper;

    public String bytesToHex(byte[] bytes) {
        StringBuffer md5str = new StringBuffer();
        //把数组每一字节换成16进制连成md5字符串
        int digital;
        for (int i = 0; i < bytes.length; i++) {
            digital = bytes[i];
            if (digital < 0) {
                digital += 256;
            }
            if (digital < 16) {
                md5str.append("0");
            }
            md5str.append(Integer.toHexString(digital));
        }
        return md5str.toString();
    }
    // Signature=md5(AppId + SignatureNonce + ServerSecret + Timestamp)
    public String GenerateSignature(long appId, String signatureNonce, String serverSecret, long timestamp){
        String str = String.valueOf(appId) + signatureNonce + serverSecret + String.valueOf(timestamp);
        String signature = "";
        try{
            //创建一个提供信息摘要算法的对象，初始化为md5算法对象
            MessageDigest md = MessageDigest.getInstance("MD5");
            //计算后获得字节数组
            byte[] bytes = md.digest(str.getBytes("utf-8"));
            //把数组每一字节换成16进制连成md5字符串
            signature = bytesToHex(bytes);
        }catch (Exception e) {
            e.printStackTrace();
        }
        return signature;
    }

    /**
     * 公共请求参数封装
     * @return
     */
    @Override
    public MessageVO getMessageVO(){
        byte[] bytes = new byte[8];
        //使用SecureRandom获取高强度安全随机数生成器
        SecureRandom sr = new SecureRandom();
        sr.nextBytes(bytes);
        String signatureNonce = bytesToHex(bytes);
        MessageVO messageVO = new MessageVO();
        messageVO.setAppId(this.appId);
        Long timestamp = System.currentTimeMillis() / 1000L;
        messageVO.setTimestamp(timestamp);
        String serverSecret = "c130dd92bd43905f6ebea31d01b1a9af";
        String Signature = GenerateSignature(this.appId, signatureNonce, serverSecret, timestamp);
        messageVO.setSignature(Signature);
        messageVO.setSignatureVersion("2.0");
        messageVO.setSignatureNonce(signatureNonce);
        List<Long> userIds = feituSysUserAppMapper.listId();
        Long[] ids = userIds.toArray(new Long[0]);
        messageVO.setUserId(ids);
        return messageVO;
    }

    @Override
    public RequestParamVO getRequestParamVO(SysNotice sysNotice){
        RequestParamVO requestParamVO = new RequestParamVO();
        LoginUser loginUser = SecurityUtils.getLoginUser();
        Long userId = loginUser.getUserId();
        requestParamVO.setFromUserId(String.valueOf(userId));
        requestParamVO.setMessageType(1l);
        MessageBody messageBody = new MessageBody();
        messageBody.setMessage(sysNotice.getNoticeContent());
        requestParamVO.setMessageBody(messageBody);
        requestParamVO.setSubMsgType(0l);
        requestParamVO.setPushType(1l);
        return requestParamVO;
    }

    @Override
    public SendPeerMessageVO getSendPeerMessageVO(SysNotice sysNotice) {
        SendPeerMessageVO sendPeerMessageVO = new SendPeerMessageVO();
        LoginUser loginUser = SecurityUtils.getLoginUser();
        Long userId = loginUser.getUserId();
        sendPeerMessageVO.setFromUserId(String.valueOf(userId));
        sendPeerMessageVO.setFromUserId(String.valueOf(userId));
        sendPeerMessageVO.setMessageType(1l);
        MessageBody messageBody = new MessageBody();
        OfflinePush offlinePush = new OfflinePush();
        messageBody.setMessage(sysNotice.getNoticeContent());
        messageBody.setExtendedData(sysNotice.getNoticeTitle());
        offlinePush.setEnable(0);
        offlinePush.setTitle(sysNotice.getNoticeTitle());
        offlinePush.setContent(sysNotice.getNoticeContent());
        offlinePush.setPayload(sysNotice.getNoticeTitle());
        messageBody.setOfflinePush(offlinePush);
//        messageBody.setHasReceipt(0l);
        sendPeerMessageVO.setMessageBody(messageBody);
        sendPeerMessageVO.setSubMsgType(0l);
        sendPeerMessageVO.setPriority(3l);
        sendPeerMessageVO.setSenderUnaware(0l);
        return sendPeerMessageVO;
    }

//    public static void main(String[] args) {
//        //生成16进制随机字符串(16位)
//        byte[] bytes = new byte[8];
//
//        //使用SecureRandom获取高强度安全随机数生成器
//        SecureRandom sr = new SecureRandom();
//
//        sr.nextBytes(bytes);
//        String signatureNonce = bytesToHex(bytes);
//        System.out.println(signatureNonce);
//        long appId = 2018407450;       //使用你的appId和serverSecret，数字后要添加大写L或小写l表示long类型
//        String serverSecret = "c130dd92bd43905f6ebea31d01b1a9af";
//        long timestamp = System.currentTimeMillis() / 1000L;
//        System.out.println(timestamp);
//        System.out.println(GenerateSignature(appId,signatureNonce,serverSecret,timestamp));
//    }

}
