package live.feitu.feituwechat.utils;


import cn.hutool.core.util.StrUtil;
import cn.hutool.http.ContentType;
import cn.hutool.json.JSONObject;
import cn.hutool.json.JSONUtil;
import com.wechat.pay.contrib.apache.httpclient.util.AesUtil;


import live.feitu.feituwechat.config.WechatConfig;
import lombok.extern.slf4j.Slf4j;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.BufferedReader;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.LinkedHashMap;
import java.util.Map;

/**
 * @ClassName WechatPayJsApiNotifyUtil
 * @Description 回调通知
 */
@Component
@Slf4j
public class WechatPayJsApiNotifyUtil {

//    private static Logger logger = LoggerFactory.getLogger(WechatPayJsApiNotifyUtil.class);


    /**
     * 操作 - 微信支付回调状态处理逻辑
     * @param request 请求入参
     * @param response 请求响应
     **/
    public String notifyV3(HttpServletRequest request, HttpServletResponse response) throws Exception {

        // 构建 - 微信支付回调通知body数据
        String body = getVerifyNotifyBody(request);

        // 需要通过证书序列号查找对应的证书，verifyNotify 中有验证证书的序列号
        String plainText = verifyNotify(body, WechatConfig.API_V3_KEY);

        // 构建 - 微信支付回调通知map数据
        Map<String, String> map = new LinkedHashMap<>();
        if (StrUtil.isNotEmpty(plainText)) {
            response.setStatus(200);
            map.put("code", "SUCCESS");
            map.put("message", "SUCCESS");
        } else {
            response.setStatus(500);
            map.put("code", "ERROR");
            map.put("message", "签名错误");
            log.info(body);
            log.warn("微信支付回调成功，处理失败 " + map);
            return null;
        }

        // 构建 - 响应信息
        response.setHeader("Content-type", ContentType.JSON.toString());
        response.getOutputStream().write(JSONUtil.toJsonStr(map).getBytes(StandardCharsets.UTF_8));
        response.flushBuffer();

        return plainText;
    }

    /**
     * 获取 - 微信支付回调通知请求头body内容
     * @param request HttpServletRequest
     **/
    public static String getVerifyNotifyBody(HttpServletRequest request) {
        BufferedReader br = null;
        try {
            StringBuilder result = new StringBuilder();
            br = request.getReader();
            for (String line; (line = br.readLine()) != null; ) {
                if (result.length() > 0) {
                    result.append("\n");
                }
                result.append(line);
            }
            return result.toString();
        } catch (IOException e) {
            throw new RuntimeException(e);
        } finally {
            if (br != null) {
                try {
                    br.close();
                } catch (IOException e) {
                    e.printStackTrace();
                }
            }
        }
    }

    /**
     * v3 支付异步通知验证签名
     *
     * @param body 异步通知密文
     * @param key  api 密钥
     * @return 异步通知明文
     * @throws Exception 异常信息
     */
    public static String verifyNotify(String body, String key) throws Exception {
        // 获取 - 请求body相关加密信息
        JSONObject resultObject = JSONUtil.parseObj(body);
        //回调通知常量
        JSONObject resource = resultObject.getJSONObject("resource");
        String cipherText = resource.getStr("ciphertext");
        String nonceStr = resource.getStr("nonce");
        String associatedData = resource.getStr("associated_data");

        // 构造 - 解密工具类
        AesUtil aesUtil = new AesUtil(key.getBytes(StandardCharsets.UTF_8));

        // 操作 - 密文解密
        String result = aesUtil.decryptToString(associatedData.getBytes(StandardCharsets.UTF_8), nonceStr.getBytes(StandardCharsets.UTF_8), cipherText);
//        logger.info("微信支付成功，解密回调信息 - result : {}",result);
        return result;
    }
}