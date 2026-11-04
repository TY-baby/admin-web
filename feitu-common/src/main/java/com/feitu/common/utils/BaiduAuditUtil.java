package com.feitu.common.utils;

// 将字符串转为json对象,是有很多工具包的,但是fastjson是目前算是最好用的


import com.alibaba.fastjson2.JSON;
import com.alibaba.fastjson2.JSONArray;
import com.alibaba.fastjson2.JSONObject;
import org.apache.commons.lang3.StringUtils;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLEncoder;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * 获取token类
 */
public class BaiduAuditUtil {

    /**
     * 获取权限token
     *
     * @return 返回示例：
     * {
     * "access_token": "24.460da4889caad24cccdb1fea17221975.2592000.1491995545.282335-1234567",
     * "expires_in": 2592000
     * }
     */
    public static String getAuth() {
        // 官网获取的 API Key 更新为你注册的
        String clientId = "tM8ekhkzBY8ehwKzFXnOfMSB";
        // 官网获取的 Secret Key 更新为你注册的
        String clientSecret = "rk1pCOvUSdIbc3iPoYjsyvWk4dMb6f2v";
        return getAuth(clientId, clientSecret);
    }

    /**
     * 获取API访问token
     * 该token有一定的有效期，需要自行管理，当失效时需重新获取.
     *
     * @param ak - 百度云官网获取的 API Key
     * @param sk - 百度云官网获取的 Secret Key
     * @return assess_token 示例：
     * "24.460da4889caad24cccdb1fea17221975.2592000.1491995545.282335-1234567"
     */
    public static String getAuth(String ak, String sk) {
        // 获取token地址
        String authHost = "https://aip.baidubce.com/oauth/2.0/token?";
        String getAccessTokenUrl = authHost
                // 1. grant_type为固定参数
                + "grant_type=client_credentials"
                // 2. 官网获取的 API Key
                + "&client_id=" + ak
                // 3. 官网获取的 Secret Key
                + "&client_secret=" + sk;
        try {
            URL realUrl = new URL(getAccessTokenUrl);
            // 打开和URL之间的连接
            HttpURLConnection connection = (HttpURLConnection) realUrl.openConnection();
            connection.setRequestMethod("GET");
            connection.connect();
            // 获取所有响应头字段
            Map<String, List<String>> map = connection.getHeaderFields();
            // 遍历所有的响应头字段
            for (String key : map.keySet()) {
                System.err.println(key + "--->" + map.get(key));
            }
            // 定义 BufferedReader输入流来读取URL的响应
            BufferedReader in = new BufferedReader(new InputStreamReader(connection.getInputStream()));
            String result = "";
            String line;
            while ((line = in.readLine()) != null) {
                result += line;
            }
            /**
             * 返回结果示例
             */
            System.err.println("result:" + result);
            JSONObject jsonObject = JSONObject.parseObject(result);
            String access_token = jsonObject.getString("access_token");
            return access_token;
        } catch (Exception e) {
            System.err.printf("获取token失败！");
            e.printStackTrace(System.err);
        }
        return null;
    }


    /**
     * 文本审核
     *
     * @param param 是要进行审核的文本
     * @return
     */
    public static Map<String, Object> textCensor(String param) {
        // 请求url
//        String url = "https://aip.baidubce.com/rest/2.0/solution/v1/text_censor/v2/user_defined";
//        try {
//            // 注意这里仅为了简化编码每一次请求都去获取access_token，线上环境access_token有过期时间， 客户端可自行缓存，过期后重新获取。
//            String accessToken = getAuth();
//            //处理参数格式
//            param = "text=" + param;
//            String result = HttpUtil.post(url, accessToken, param);
//            // 将字符串转为JSON对象,获取里面的参数
//            JSONObject jsonObject = JSONObject.parseObject(result);
//            String conclusion = jsonObject.getString("conclusion");
//            Map<String, Object> map = new HashMap<>();
//            if ("合规".equals(conclusion)) {
//                map.put("success", true);
//                map.put("message", "合规");
//                return map;
//            } else {
//                String dataStr = jsonObject.getString("data");
////                JSONArray jsonArray = JSONObjct.parseArray(dataStr);
//                JSONArray jsonArray = JSON.parseArray(dataStr);
//                // msg是不合规的原因
//                String errorMsg = jsonArray.getJSONObject(0).getString("msg");
//                map.put("success", false);
//                map.put("message", errorMsg);
//                return map;
//            }
//        } catch (Exception e) {
//            e.printStackTrace();
//        }
//        return null;
        Map<String, Object> objectObjectHashMap = new HashMap<>();
        objectObjectHashMap.put("success",true);
        return objectObjectHashMap;
    }

    /**
     * @param imageUrl 需要审核的图片路径地址
     * @return
     */
    public static Map<String, Object> imgCensor(String imageUrl) {
        // 请求url
//        String url = "https://aip.baidubce.com/rest/2.0/solution/v1/img_censor/v2/user_defined";
//        try {
//            //图片地址进行编码
//            String imgParam = URLEncoder.encode(imageUrl, "UTF-8");
//            //设置参数
//            String param = "imgUrl=" + imgParam;
//            // 注意这里仅为了简化编码每一次请求都去获取access_token，线上环境access_token有过期时间， 客户端可自行缓存，过期后重新获取。
//            String accessToken = getAuth();
//            String result = HttpUtil.post(url, accessToken, param);
//            JSONObject jsonObject = JSONObject.parseObject(result);
//            String conclusion = jsonObject.getString("conclusion");
//            Map<String, Object> map = new HashMap<>();
//            if ("合规".equals(conclusion)) {
//                map.put("success", true);
//                map.put("message", "合规");
//                return map;
//            } else {
//                String dataStr = jsonObject.getString("data");
//                JSONArray jsonArray = JSON.parseArray(dataStr);
//                String errorMsg = jsonArray.getJSONObject(0).getString("msg");
//                map.put("success", false);
//                map.put("message", errorMsg);
//                return map;
//            }
//        } catch (Exception e) {
//            e.printStackTrace();
//        }
//        return null;
        Map<String, Object> objectObjectHashMap = new HashMap<>();
        objectObjectHashMap.put("success",true);
        return objectObjectHashMap;
    }
    /**
     * @param audioUrl 需要审核的音频路径地址
     * @return
     */
    public static Map<String, Object> audioCensor(String audioUrl) {
        // 请求url
//        String url = "https://aip.baidubce.com/rest/2.0/solution/v1/voice_censor/v2/user_defined";
//        try {
//            //图片地址进行编码
//            String audioParam = URLEncoder.encode(audioUrl, "UTF-8");
//            //设置参数
//            String param = "audioUrl=" + audioParam;
//            // 注意这里仅为了简化编码每一次请求都去获取access_token，线上环境access_token有过期时间， 客户端可自行缓存，过期后重新获取。
//            String accessToken = getAuth();
//            String result = HttpUtil.post(url, accessToken, param);
//            JSONObject jsonObject = JSONObject.parseObject(result);
//            String conclusion = jsonObject.getString("conclusion");
//            Map<String, Object> map = new HashMap<>();
//            if ("合规".equals(conclusion)) {
//                map.put("success", true);
//                map.put("message", "合规");
//                return map;
//            } else {
//                String dataStr = jsonObject.getString("data");
//                JSONArray jsonArray = JSON.parseArray(dataStr);
//                String errorMsg = jsonArray.getJSONObject(0).getString("msg");
//                map.put("success", false);
//                map.put("message", errorMsg);
//                return map;
//            }
//        } catch (Exception e) {
//            e.printStackTrace();
//        }
//        return null;
        Map<String, Object> objectObjectHashMap = new HashMap<>();
        objectObjectHashMap.put("success",true);
        return objectObjectHashMap;
    }
    /**
     * 对文本和图片做审核
     * 分析? 如果3个要审核的文本里面,有一个审核不通过,那本地审核就不能通过
     *
     * @param texts
     * @param imgUrls
     * @return map -> success true:通过  false:不通过  message:拿到失败原因
     */
    public static Map<String, Object> censor(List<String> texts, List<String> imgUrls) {
//        String errorMsg = "";
//        // 判断text集合是否为空,不为空才对文本做审核
//        if (texts != null && texts.size() > 0) {
//            for (String text : texts) {
//                if (StringUtils.isNotBlank(text)) {
//                    Map<String, Object> censor = textCensor(text);
//                    Boolean success = (Boolean) censor.get("success");
//                    // success为false,说明审核没有通过
//                    if (!success) {
//                        errorMsg += "信息：" + text + " " + censor.get("message");
//                    }
//                }
//            }
//        }
//
//        if (imgUrls != null && imgUrls.size() > 0) {
//            for (String imgUrl : imgUrls) {
//                if (StringUtils.isNotBlank(imgUrl)) {
//                    Map<String, Object> censor = imgCensor(imgUrl);
//                    Boolean success = (Boolean) censor.get("success");
//                    // success为false,说明审核没有通过
//                    if (!success) {
//                        errorMsg += imgUrl + "-> " + censor.get("message");
//                    }
//                }
//            }
//        }
//        Map<String, Object> map = new HashMap<>();
//        // 判断errorMsg是否为空,如果为空说明当前内容全部合规,否则就存在不合规的内容
//        if (StringUtils.isNotBlank(errorMsg)) {
//            map.put("success", false);
//            map.put("message", errorMsg);
//        } else {
//            map.put("success", true);
//            map.put("message", "");
//        }
//        return map;
        Map<String, Object> map = new HashMap<>();
        map.put("success",true);
        return map;
    }

    public static void main(String[] args) {
        String str = "";
        System.out.println(BaiduAuditUtil.textCensor(str));
    }
}
