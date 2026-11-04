package com.feitu.money.utils;

import com.alibaba.fastjson2.JSONObject;
import com.alipay.api.AlipayApiException;
import com.alipay.api.AlipayClient;
import com.alipay.api.CertAlipayRequest;
import com.alipay.api.DefaultAlipayClient;
import com.alipay.api.domain.AlipayFundAccountQueryModel;
import com.alipay.api.domain.AlipayFundTransUniTransferModel;
import com.alipay.api.domain.Participant;
import com.alipay.api.request.AlipayFundAccountQueryRequest;
import com.alipay.api.request.AlipayFundTransUniTransferRequest;
import com.alipay.api.request.AlipayTradeQueryRequest;
import com.alipay.api.response.AlipayFundAccountQueryResponse;
import com.alipay.api.response.AlipayFundTransUniTransferResponse;
import com.alipay.api.response.AlipayTradeQueryResponse;
import com.feitu.money.config.AliPayAppConfig;
import com.feitu.money.config.AliPayCrtConfig;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Controller;

import java.io.*;

@Component
@Slf4j
public class AliUtils {
    public String findFund() throws AlipayApiException, IOException {

        CertAlipayRequest alipayConfig = new CertAlipayRequest();
        alipayConfig.setPrivateKey(AliPayCrtConfig.private_key);
        alipayConfig.setServerUrl(AliPayCrtConfig.gatewayUrl);
        alipayConfig.setAppId(AliPayCrtConfig.app_id);
        alipayConfig.setCharset(AliPayCrtConfig.charset);
        alipayConfig.setSignType(AliPayCrtConfig.sign_type);
        alipayConfig.setEncryptor("");
        alipayConfig.setFormat("json");
        InputStream appCertStream = getClass().getClassLoader().getResourceAsStream(AliPayCrtConfig.app_cert_path);
        alipayConfig.setCertContent(readInputStream(appCertStream)); // 使用InputStream读取证书内容


        InputStream alipayCertStream = getClass().getClassLoader().getResourceAsStream(AliPayCrtConfig.alipay_cert_path);

        alipayConfig.setAlipayPublicCertContent(readInputStream(alipayCertStream));


        InputStream alipayRootCertStream = getClass().getClassLoader().getResourceAsStream(AliPayCrtConfig.alipay_root_cert_path);

        alipayConfig.setRootCertContent(readInputStream(alipayRootCertStream));

        AlipayClient alipayClient = new DefaultAlipayClient(alipayConfig);
        //查询
        AlipayFundAccountQueryRequest request = new AlipayFundAccountQueryRequest();
        AlipayFundAccountQueryModel model = new AlipayFundAccountQueryModel();
        model.setAlipayUserId(AliPayCrtConfig.alipay_user_id);
        model.setAccountType("ACCTRANS_ACCOUNT");

        request.setBizModel(model);
        AlipayFundAccountQueryResponse response = alipayClient.certificateExecute(request);
        String result = response.getBody();
//        if (response.isSuccess()) {
//            log.info("调用成功");
//        } else {
//            log.error("调用失败");
//        }
        return result;
    }

    /**
     * 转账
     *
     * @param orderId
     * @param account
     * @param name
     * @param amount
     * @param title
     * @return
     * @throws AlipayApiException
     */
    public AlipayFundTransUniTransferResponse transferAli(String orderId, String account, String name, String amount, String title) throws AlipayApiException {
        CertAlipayRequest alipayConfig = new CertAlipayRequest();
        alipayConfig.setPrivateKey(AliPayCrtConfig.private_key);
        alipayConfig.setServerUrl(AliPayCrtConfig.gatewayUrl);
        alipayConfig.setAppId(AliPayCrtConfig.app_id);
        alipayConfig.setCharset(AliPayCrtConfig.charset);
        alipayConfig.setSignType(AliPayCrtConfig.sign_type);
        alipayConfig.setEncryptor("");
        alipayConfig.setFormat("json");
        InputStream appCertStream = getClass().getClassLoader().getResourceAsStream(AliPayCrtConfig.app_cert_path);
        try {
            alipayConfig.setCertContent(readInputStream(appCertStream));
        } catch (IOException e) {
            throw new RuntimeException(e);
        }

        InputStream alipayCertStream = getClass().getClassLoader().getResourceAsStream(AliPayCrtConfig.alipay_cert_path);
        try {
            alipayConfig.setAlipayPublicCertContent(readInputStream(alipayCertStream));
        } catch (IOException e) {
            throw new RuntimeException(e);
        }

        InputStream alipayRootCertStream = getClass().getClassLoader().getResourceAsStream(AliPayCrtConfig.alipay_root_cert_path);
        try {
            alipayConfig.setRootCertContent(readInputStream(alipayRootCertStream));
        } catch (IOException e) {
            throw new RuntimeException(e);
        }

        AlipayClient alipayClient = new DefaultAlipayClient(alipayConfig);
        AlipayFundTransUniTransferRequest request = new AlipayFundTransUniTransferRequest();
        AlipayFundTransUniTransferModel model = new AlipayFundTransUniTransferModel();
        model.setOutBizNo(orderId); // 设置商户转账唯一订单号
        model.setRemark("测试"); // 设置转账备注
        model.setBusinessParams("{\"payer_show_name_use_alias\":\"true\"}"); // 设置业务参数
        model.setBizScene("DIRECT_TRANSFER"); // 设置业务场景
        // 设置收款方信息
        Participant payeeInfo = new Participant();
        payeeInfo.setIdentity(account); // 设置收款方标识
        payeeInfo.setIdentityType("ALIPAY_LOGON_ID"); // 设置收款方标识类型
        payeeInfo.setName(name); // 设置收款方姓名
        model.setPayeeInfo(payeeInfo);
        model.setTransAmount(amount); // 设置转账金额
        model.setProductCode("TRANS_ACCOUNT_NO_PWD"); // 设置产品码
        model.setOrderTitle(title); // 设置转账标题
        request.setBizModel(model);
        AlipayFundTransUniTransferResponse response = alipayClient.certificateExecute(request);
        return response;
    }

    /**
     * 查单 https://opendocs.alipay.com/open/82ea786a_alipay.trade.query?pathHash=0745ecea&ref=api&scene=23
     *
     * @throws AlipayApiException
     */
    public AlipayTradeQueryResponse queryTopUpOrder(String outTradeNo) throws AlipayApiException {
        AlipayClient alipayClient = new DefaultAlipayClient(
                AliPayAppConfig.gatewayUrl,
                AliPayAppConfig.app_id,
                AliPayAppConfig.private_key,
                "json",
                AliPayAppConfig.charset,
                AliPayAppConfig.alipay_public_key,
                AliPayAppConfig.sign_type);
        AlipayTradeQueryRequest request = new AlipayTradeQueryRequest();
        JSONObject bizcontent = new JSONObject();
        bizcontent.put("out_trade_no", outTradeNo);
//        bizcontent.put("trade_no","");

        request.setBizContent(bizcontent.toString());
//        AlipayTradeQueryResponse response = ;
//        if(response.isSuccess()){
//            System.out.println("调用成功");
//        } else {
//            System.out.println("调用失败");
//        }
        return alipayClient.execute(request);
    }

    private String readInputStream(InputStream inputStream) throws IOException {
        if (inputStream == null) {
            throw new FileNotFoundException("InputStream is null");
        }
        BufferedReader reader = new BufferedReader(new InputStreamReader(inputStream));
        StringBuilder stringBuilder = new StringBuilder();
        String line;
        while ((line = reader.readLine()) != null) {
            stringBuilder.append(line).append("\n");
        }
        return stringBuilder.toString();
    }
}
