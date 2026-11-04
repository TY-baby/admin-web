package live.feitu.feituwechat.utils;

import com.wechat.pay.contrib.apache.httpclient.auth.PrivateKeySigner;
import com.wechat.pay.contrib.apache.httpclient.util.PemUtil;


import live.feitu.feituwechat.config.WechatConfig;
import org.springframework.stereotype.Component;

import java.io.ByteArrayOutputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.security.*;
import java.util.ArrayList;

/**
 * @ClassName WechatPayJsApiSignUtil
 * @Description TODO
 * @Version 1.0
 */
@Component
public class WechatPayJsApiSignUtil {


    /**
     * 操作 - 数据加密
     *
     * @param message 消息信息
     * @return java.lang.String
     **/
    public String signV3(byte[] message) throws IOException {
        // 构建 - 签名工具类
        PrivateKeySigner privateKeySigner = new PrivateKeySigner(WechatConfig.SERIAL_NO, getPrivateKey());
        return privateKeySigner.sign(message).getSign();
    }

    /**
     * 获取私钥。
     * 这是个静态方法，可以直接用类名调用
     *
     * @return 私钥对象
     * <p>
     * 完全不需要修改，注意此方法也是去掉了头部和尾部，注意文件路径名
     */
    public static PrivateKey getPrivateKey() throws IOException {
        // 使用类加载器从资源中读取文件
        InputStream is = WechatPayJsApiSignUtil.class.getClassLoader().getResourceAsStream("apiclient_key.pem");
        if (is == null) {
            throw new FileNotFoundException("apiclient_key.pem not found in resources");
        }

        ByteArrayOutputStream buffer = new ByteArrayOutputStream();
        int nRead;
        byte[] data = new byte[1024];
        while ((nRead = is.read(data, 0, data.length)) != -1) {
            buffer.write(data, 0, nRead);
        }

        String content = new String(buffer.toByteArray(), StandardCharsets.UTF_8);
        return PemUtil.loadPrivateKey(content);
    }

    /**
     * 转换 - 加密数据
     *
     * @param signMessage
     * @return java.lang.String
     **/
    public static String buildSignMessage(ArrayList<String> signMessage) {
        if (signMessage == null || signMessage.size() <= 0) {
            return null;
        }
        StringBuilder sbf = new StringBuilder();
        for (String str : signMessage) {
            sbf.append(str).append("\n");
        }
        return sbf.toString();
    }
}