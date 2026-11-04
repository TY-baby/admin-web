package com.feitu.app.utils.userinformation;

import com.feitu.app.app.domain.FeituRealAuthentication;
import com.feitu.app.utils.md5.MD5Utils;
import com.feitu.common.exception.base.BaseException;
import com.feitu.common.utils.StringUtils;
import org.springframework.util.ObjectUtils;

/**
 * \* @author: Predator
 * \* Date: 2023/12/11 10:32
 * \* Description:
 * \ 身份证加密
 */
public class EncryptionOfIDCardUtils {

    /***
     *	\* @param feituRealAuthentication 身份证对象
     *	\* @return com.feitu.app.app.domain.FeituRealAuthentication
     *  \* @Date 2023/12/11 11:03
     *  \* @Author Predator
     *  \* @Description
     *  \* 加密
     **/
    public static FeituRealAuthentication encryption(FeituRealAuthentication feituRealAuthentication) {
        if (ObjectUtils.isEmpty(feituRealAuthentication) ||
                StringUtils.isEmpty(feituRealAuthentication.getIdNo()) ){
//                StringUtils.isEmpty(feituRealAuthentication.getFaceUrl()) ||
//                StringUtils.isEmpty(feituRealAuthentication.getBackUrl()) ||
//                StringUtils.isEmpty(feituRealAuthentication.getFaceDataSource()) ||
//                StringUtils.isEmpty(feituRealAuthentication.getBackDataSource()) ) {
            throw new BaseException("网络延迟,认证失败！");
        }
        feituRealAuthentication.setIdNo(MD5Utils.encryption(feituRealAuthentication.getIdNo()));
//        feituRealAuthentication.setFaceUrl(AES.encryptBase64(feituRealAuthentication.getFaceUrl()));
//        feituRealAuthentication.setBackUrl(AES.encryptBase64(feituRealAuthentication.getBackUrl()));
//        feituRealAuthentication.setFaceDataSource(AES.encryptBase64(feituRealAuthentication.getFaceDataSource()));
//        feituRealAuthentication.setBackDataSource(AES.encryptBase64(feituRealAuthentication.getBackDataSource()));
        return feituRealAuthentication;
    }

    /***
     *	\* @param feituRealAuthentication 解密对象
     *	\* @return com.feitu.app.app.domain.FeituRealAuthentication
     *  \* @Date 2023/12/11 11:03
     *  \* @Author Predator
     *  \* @Description
     *  \* 解密
     **/
    public static FeituRealAuthentication decrypt(FeituRealAuthentication feituRealAuthentication) {
        if (ObjectUtils.isEmpty(feituRealAuthentication) ||
                StringUtils.isEmpty(feituRealAuthentication.getIdNo()) ){
//                StringUtils.isEmpty(feituRealAuthentication.getFaceUrl()) ||
//                StringUtils.isEmpty(feituRealAuthentication.getBackUrl()) ||
//                StringUtils.isEmpty(feituRealAuthentication.getFaceDataSource()) ||
//                StringUtils.isEmpty(feituRealAuthentication.getBackDataSource()) ) {
            throw new BaseException("网络延迟,认证失败！");
        }
        feituRealAuthentication.setIdNo(MD5Utils.decrypt(feituRealAuthentication.getIdNo()));
//        feituRealAuthentication.setFaceUrl(AES.decryptStr(feituRealAuthentication.getFaceUrl()));
//        feituRealAuthentication.setBackUrl(AES.decryptStr(feituRealAuthentication.getBackUrl()));
//        feituRealAuthentication.setFaceDataSource(AES.decryptStr(feituRealAuthentication.getFaceDataSource()));
//        feituRealAuthentication.setBackDataSource(AES.decryptStr(feituRealAuthentication.getBackDataSource()));
        return feituRealAuthentication;
    }


}
