package live.feitu.feituwechat.utils;

import cn.hutool.core.util.StrUtil;
import cn.hutool.json.JSONObject;
import cn.hutool.json.JSONUtil;
import com.wechat.pay.contrib.apache.httpclient.WechatPayHttpClientBuilder;
import com.wechat.pay.contrib.apache.httpclient.auth.*;
import com.wechat.pay.contrib.apache.httpclient.cert.CertificatesManager;
import com.wechat.pay.contrib.apache.httpclient.exception.HttpCodeException;
import com.wechat.pay.contrib.apache.httpclient.exception.NotFoundException;
import com.wechat.pay.contrib.apache.httpclient.util.PemUtil;


import live.feitu.feituwechat.config.WechatConfig;
import live.feitu.feituwechat.model.TopUpRecord;
import live.feitu.feituwechat.vo.WechatPayJsApiAmountVO;
import live.feitu.feituwechat.vo.WechatPayJsApiOrderVO;
import live.feitu.feituwechat.vo.WechatPayJsApiPreVO;

import live.feitu.feituwechat.vo.WechatPayPayerVO;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.apache.http.client.methods.CloseableHttpResponse;
import org.apache.http.client.methods.HttpGet;
import org.apache.http.client.methods.HttpPost;
import org.apache.http.client.utils.URIBuilder;
import org.apache.http.entity.StringEntity;
import org.apache.http.impl.client.CloseableHttpClient;
import org.apache.http.util.EntityUtils;
import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.stereotype.Component;

import java.io.*;
import java.net.URISyntaxException;
import java.nio.charset.StandardCharsets;
import java.security.*;
import java.util.*;

/**
 * @ClassName WechatPayJsApiCreateSignUtil
 * @Description JSAPI工具类
 */
@Component
@RequiredArgsConstructor(onConstructor = @__(@Autowired))
@Slf4j
public class WechatPayJsApiHttpUtil {

//    private static Logger logger = LoggerFactory.getLogger(WechatPayJsApiHttpUtil.class);
    private final WechatPayJsApiSignUtil wechatPayJsApiSignUtil;

    /**
     * 操作 - 微信JS_API下单
     *
     * @return com.ycg.pay.model.vo.WechatPayJsApiPreVO
     **/
    public WechatPayJsApiPreVO jsApiV3(String openId, String order, String price, String name, TopUpRecord topUpRecord) throws Exception {
        //请求URL
        HttpPost httpPost = new HttpPost(WechatConfig.WECHAT_JSAPI_PAY_URL);
        // 请求body参数
        WechatPayJsApiAmountVO amount = new WechatPayJsApiAmountVO();
        amount.setTotal(Integer.valueOf(price));
        amount.setCurrency("CNY");

        WechatPayPayerVO payer = new WechatPayPayerVO();
        payer.setOpenid(openId);

        WechatPayJsApiOrderVO request = new WechatPayJsApiOrderVO();
        request.setMchid(WechatConfig.MCH_ID);
        request.setOut_trade_no(order);
//        request.setAttach("order_no_20230423");
        request.setAppid(WechatConfig.APP_ID);
        request.setDescription(name);
        request.setNotify_url(WechatConfig.NOTIFY_URL);
        request.setAmount(amount);
        request.setPayer(payer);

        StringEntity entity = new StringEntity(JSONUtil.toJsonStr(request), "utf-8");
        entity.setContentType("application/json");
        httpPost.setEntity(entity);
        httpPost.setHeader(WechatConfig.HTTP_HEADER_ACCEPT, WechatConfig.HTTP_HEADER_ACCEPT_VAL);

        // 构建 - 请求信息
        CloseableHttpClient closeableHttpClient = initCloseableHttpClientV3();
        // 操作 - 完成请求
        CloseableHttpResponse response = closeableHttpClient.execute(httpPost);
        String bodyAsString = EntityUtils.toString(response.getEntity());
        try {
            int statusCode = response.getStatusLine().getStatusCode();
            if (statusCode == 200) {
                log.info("用户"+openId+"预支付prepay_id:" + EntityUtils.toString(response.getEntity()));
            } else if (statusCode == 204) {
                log.warn("success");
                System.out.println("success");
            } else {
                log.error("用户"+openId+"failed,resp code:" + statusCode + ",return body:" + EntityUtils.toString(response.getEntity()));
                throw new IOException("request failed");
            }
        } finally {
            response.close();
            closeableHttpClient.close();
        }
        // 构造 - 响应信息
        WechatPayJsApiPreVO result = convertWechatPayJsApiPreInfo((String) JSONUtil.parseObj(bodyAsString).get("prepay_id"),openId,topUpRecord);
        return result;
    }

    /**
     * 获取 - jsApi加密串及前端换起JSAPI支付界面
     *
     * @param prepayId
     **/
    protected WechatPayJsApiPreVO convertWechatPayJsApiPreInfo(String prepayId,String openid,TopUpRecord topUpRecord) throws Exception {
        // 构建 - 相关参数
        String time = String.valueOf(System.currentTimeMillis() / 1000);
        String nonceStr = UUID.randomUUID().toString().replace("-", "");
        String packageStr = StrUtil.format(WechatConfig.PREPAY_ID, prepayId);
        // 构建 - 签名信息
        ArrayList<String> list = new ArrayList<>();
        list.add(WechatConfig.APP_ID);
        list.add(time);
        list.add(nonceStr);
        list.add(packageStr);

        // 操作 - 签名
        String packageSign = wechatPayJsApiSignUtil.signV3(wechatPayJsApiSignUtil.buildSignMessage(list).getBytes());

        // 构建 - 响应信息
        WechatPayJsApiPreVO result = new WechatPayJsApiPreVO();
        result.setWechatAppId(WechatConfig.APP_ID);
        result.setWechatTimeStamp(time);
        result.setWechatNonceStr(nonceStr);
        result.setWechatPackage(packageStr);
        result.setWechatSignType(WechatConfig.SIGN_TYPE);
        result.setWechatPaySign(packageSign);
        log.info("用户"+openid+"订单信息"+topUpRecord+"预支付信息{}", JSONUtil.toJsonStr(result));
        return result;
    }

    /**
     * 查看 - JSAPI微信支付订单号查询
     *
     * @param transaction_id 微信支付订单号
     **/
    public JSONObject queryJsApiOrderInfoV3(String transaction_id) throws HttpCodeException, GeneralSecurityException, NotFoundException, IOException, URISyntaxException {
        String url = StrUtil.format(WechatConfig.WECHAT_PAY_QUERY_URL, transaction_id, WechatConfig.MCH_ID);
        URIBuilder uriBuilder = new URIBuilder(url);
        HttpGet httpGet = new HttpGet(uriBuilder.build());
        httpGet.addHeader(WechatConfig.HTTP_HEADER_ACCEPT, WechatConfig.HTTP_HEADER_ACCEPT_VAL);

        CloseableHttpClient httpClient = initCloseableHttpClientV3();
        CloseableHttpResponse response = httpClient.execute(httpGet);

        String bodyAsString = EntityUtils.toString(response.getEntity());
        //log.info("bodyAsString:" + bodyAsString);
        return JSONUtil.parseObj(bodyAsString);
    }


    /**
     * 构造 - 通用CloseableHttpClient（定时更新平台证书功能）
     *
     **/
    protected CloseableHttpClient initCloseableHttpClientV3() throws IOException, HttpCodeException, GeneralSecurityException, NotFoundException {
        // 获取 - 秘钥证书信息
        InputStream keyInputStream = WechatPayJsApiHttpUtil.class.getClassLoader().getResourceAsStream("apiclient_key.pem");
        PrivateKey merchantPrivateKey = PemUtil.loadPrivateKey(keyInputStream);
        // 获取 - 证书管理器实例
        CertificatesManager certificatesManager = CertificatesManager.getInstance();

        // 操作 - 向证书管理器增加需要自动更新平台证书的商户信息
        certificatesManager.putMerchant(WechatConfig.MCH_ID, new WechatPay2Credentials(WechatConfig.MCH_ID,
                new PrivateKeySigner(WechatConfig.SERIAL_NO, merchantPrivateKey)), WechatConfig.API_V3_KEY.getBytes(StandardCharsets.UTF_8));
        // ... 若有多个商户号，可继续调用putMerchant添加商户信息
        // 操作 - 从证书管理器中获取verifier
        Verifier verifier = certificatesManager.getVerifier(WechatConfig.MCH_ID);
        WechatPayHttpClientBuilder builder = WechatPayHttpClientBuilder.create()
                .withMerchant(WechatConfig.MCH_ID, WechatConfig.SERIAL_NO, merchantPrivateKey)
                .withValidator(new WechatPay2Validator(verifier));

        // 构造通过WechatPayHttpClientBuilder构造的HttpClient，会自动的处理签名和验签，并进行证书自动更新
        return builder.build();
    }
}