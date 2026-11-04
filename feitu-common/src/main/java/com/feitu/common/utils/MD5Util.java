package com.feitu.common.utils;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

/**
 *
 *@author LJ
 *@date 2023/12/13
 */
public class MD5Util {
    public static String getMD5Hash(String input) {
        try {
            // 创建一个MessageDigest实例并初始化为MD5算法
            MessageDigest md = MessageDigest.getInstance("MD5");

            // 添加要进行哈希的数据
            md.update(input.getBytes(StandardCharsets.UTF_8));

            // 获取哈希值并转换为16进制表示的字符串
            byte[] digest = md.digest();
            StringBuilder sb = new StringBuilder();
            for (byte b : digest) {
                sb.append(String.format("%02x", b));
            }
            return sb.toString();
        } catch (NoSuchAlgorithmException e) {
            throw new RuntimeException("无法找到MD5算法", e);
        }
    }
}
