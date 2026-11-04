package com.feitu.transfer.utils;

import com.feitu.transfer.config.GongmallConfig;

import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Arrays;
import java.util.Map;

public class SignUtil {
    public static String calculateSign(Map<String, Object> params) {
        String[] keys = params.keySet().toArray(new String[0]);
        Arrays.sort(keys);

        StringBuilder toSign = new StringBuilder();
        for (String key : keys) {
            String value = String.valueOf(params.get(key));
            if (value != null && !value.isEmpty()) {
                toSign.append(key).append("=").append(value).append("&");
            }
        }

        toSign.append("appSecret=").append(GongmallConfig.APP_SECRET);

        return MD5(toSign.toString()).toUpperCase();
    }

    private static String MD5(String source) {
        try {
            MessageDigest md = MessageDigest.getInstance("MD5");
            byte[] bytes = md.digest(source.getBytes());
            StringBuilder sb = new StringBuilder();
            for (byte b : bytes) {
                String hex = Integer.toHexString(0xff & b);
                if (hex.length() == 1) sb.append('0');
                sb.append(hex);
            }
            return sb.toString();
        } catch (NoSuchAlgorithmException e) {
            throw new RuntimeException(e);
        }
    }
}
