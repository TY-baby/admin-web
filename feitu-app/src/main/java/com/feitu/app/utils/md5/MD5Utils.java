package com.feitu.app.utils.md5;

import cn.hutool.crypto.symmetric.SymmetricAlgorithm;
import cn.hutool.crypto.symmetric.SymmetricCrypto;

/**
 * \* @author: Predator
 * \* Date: 2024/1/3 11:02
 * \* Description:
 * \ 用户对象
 */
public class MD5Utils {

    //AES加密内容
    private static final SymmetricCrypto AES = new SymmetricCrypto(SymmetricAlgorithm.AES, "FeiTu&XinHuoHuYu".getBytes());

    /**
     * @param data 加密内容
     * @return java.lang.String
     * @Date 2024/1/3 11:03
     * @Author Predator
     * @Description 加密
     **/
    public static String encryption(String data){
        return AES.encryptBase64(data);
    }

    /**
     * @param data 解密内容
     * @return java.lang.String
     * @Date 2024/1/3 11:04
     * @Author Predator
     * @Description 解密
     **/
    public static String decrypt(String data){
        return AES.decryptStr(data);
    }
}
