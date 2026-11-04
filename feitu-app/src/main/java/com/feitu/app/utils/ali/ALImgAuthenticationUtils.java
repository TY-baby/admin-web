package com.feitu.app.utils.ali;

import cn.hutool.core.date.DateTime;
import cn.hutool.core.date.DateUtil;
import com.alibaba.fastjson2.JSONObject;
import com.aliyun.cloudauth20200618.models.ElementSmartVerifyRequest;
import com.aliyun.cloudauth20200618.models.ElementSmartVerifyResponse;
import com.aliyun.ocr_api20210707.Client;
import com.aliyun.ocr_api20210707.models.*;
import com.aliyun.tea.TeaException;
import com.aliyun.teaopenapi.models.Config;
import com.aliyun.teautil.models.RuntimeOptions;
import com.feitu.app.app.domain.FeituRealAuthentication;
import com.feitu.app.app.domain.dto.FeituRealAuthImgDto;
import com.feitu.app.utils.ADateUtils;
import com.feitu.broadcast.domain.BroadcastGuild;
import com.feitu.common.exception.base.BaseException;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.util.ObjectUtils;

import java.text.SimpleDateFormat;
import java.util.Date;

/**
 * \* @author: Predator
 * \* Date: 2023/11/14 17:08
 * \* Description:
 * \ 后端注册识别工具类
 */
@Component
@Slf4j
public class ALImgAuthenticationUtils {

    private static String SECRETID; //id
    private static String SECRETKEY; //key
    private static String IMGENDPOINT; //图片业务地址

    @Value(value = "${ali.secretId}")
    public void setSecretId(String secretId) {
        ALImgAuthenticationUtils.SECRETID = secretId;
    }

    @Value(value = "${ali.secretKey}")
    public void setSecretkey(String secretKey) {
        ALImgAuthenticationUtils.SECRETKEY = secretKey;
    }


    @Value(value = "${ali.real.imgEndpoint}")
    public void setImgEndpoint(String ImgEndpoint) {
        ALImgAuthenticationUtils.IMGENDPOINT = ImgEndpoint;
    }

    public static Client createClient(String accessKeyId, String accessKeySecret, String ImgEndpoint) {
        Config config = new Config()
                // 必填，您的 AccessKey ID
                .setAccessKeyId(accessKeyId)
                // 必填，您的 AccessKey Secret
                .setAccessKeySecret(accessKeySecret);
        // Endpoint 请参考 https://api.aliyun.com/product/ocr-api
        config.endpoint = ImgEndpoint;
        try {
            return new Client(config);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    /***
     *	\* @param front 正面图片
     *	\* @param back 反面图片
     *	\* @return FeituRealAuthentication 返回包装好的认证对象
     *  \* @Date 2023/11/14 20:16
     *  \* @Author Predator
     *  \* @Description
     *  \*  App身份证认证信息
     **/
    public static FeituRealAuthentication getAppRecognizeIdCard(String frontUrl, String backUrl) {
        Client client = null;
        try {
            client = ALImgAuthenticationUtils.createClient(SECRETID, SECRETKEY, IMGENDPOINT);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
        RecognizeIdcardRequest frontRecognizeIdcardRequest = new RecognizeIdcardRequest()
                .setUrl(frontUrl).setOutputQualityInfo(true);

        RecognizeIdcardRequest backRecognizeIdcardRequest = new RecognizeIdcardRequest()
                .setUrl(backUrl).setOutputQualityInfo(true);

        RuntimeOptions runtime = new RuntimeOptions();

        try {
            // 复制代码运行请自行打印 API 的返回值
            RecognizeIdcardResponse frontRecognizeIdcardResponse = client.recognizeIdcardWithOptions(frontRecognizeIdcardRequest, runtime);
            RecognizeIdcardResponse backRecognizeIdcardResponse = client.recognizeIdcardWithOptions(backRecognizeIdcardRequest, runtime);

            String front = frontRecognizeIdcardResponse.body.data;
            String back = backRecognizeIdcardResponse.body.data;

            if (!ObjectUtils.isEmpty(frontRecognizeIdcardResponse.getBody().code)
                    || !ObjectUtils.isEmpty(backRecognizeIdcardResponse.getBody().code)) {
                throw new BaseException("图片识别失败！");
            }

            //返回结果 格式化json数据，
            JSONObject frontData = JSONObject.parseObject(JSONObject.parseObject(JSONObject.parseObject(JSONObject.parseObject(
                    front).getString("data")).getString("face")).getString("data"));

            //解析用户出生日期
            SimpleDateFormat data = new SimpleDateFormat("yyyy年MM月dd日");
            Date birthDate = data.parse(String.valueOf(frontData.get("birthDate")));

            //用户识别是否成年
            ADateUtils.authAdult(birthDate);

            //数据格式化
            FeituRealAuthentication feituRealAuthentication = new FeituRealAuthentication();

            //添加数据识别 源数据
            feituRealAuthentication.setFaceDataSource(front);
            feituRealAuthentication.setBackDataSource(back);

            //设置姓名，身份证号码，出生日期
            feituRealAuthentication.setName(String.valueOf(frontData.get("name")));
            feituRealAuthentication.setIdNo(String.valueOf(frontData.get("idNumber")));
            feituRealAuthentication.setBirthDate(birthDate);

            //格式化返回结果 格式化json数据
            String[] validPeriods = JSONObject.parseObject(JSONObject.parseObject(JSONObject.parseObject(JSONObject.parseObject(
                            back).getString("data")).getString("back")).getString("data"))
                    .getString("validPeriod").split("-");

            //设置认证有效期
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy.MM.dd");
            feituRealAuthentication.setAuthCreateTime(simpleDateFormat.parse(validPeriods[0]));
            //TODO:对于身份证有效期 失效无处理
            feituRealAuthentication.setAuthExpireTime(simpleDateFormat.parse(validPeriods[1]));

            //判断身份证已经过期
            if (new Date().after(feituRealAuthentication.getAuthExpireTime())) {
                throw new BaseException("身份证已过期！请重新认证");
            }

            //身份证图片地址保存
            feituRealAuthentication.setFaceUrl(frontUrl);
            feituRealAuthentication.setBackUrl(backUrl);

            return feituRealAuthentication;
        } catch (TeaException error) {
            // 如有需要，请打印 error
            throw new BaseException(error.message);
        } catch (Exception _error) {
            TeaException error = new TeaException(_error.getMessage(), _error);
            // 如有需要，请打印 error
            throw new BaseException(error.message);
        }
    }


    public static FeituRealAuthentication realAuth(FeituRealAuthImgDto feituRealAuthImgDto) throws Exception {
        com.aliyun.cloudauth20200618.Client client = null;
        try {
            com.aliyun.tearpc.models.Config config = new com.aliyun.tearpc.models.Config()
                    // 必填，您的 AccessKey ID
                    .setAccessKeyId(System.getenv("FEITU_ALI_AUTH_AK"))
                    .setRegionId("cn-hangzhou")
                    // 必填，您的 AccessKey Secret
                    .setAccessKeySecret(System.getenv("FEITU_ALI_AUTH_SK"));
            // Endpoint 请参考 https://api.aliyun.com/product/Cloudauth
            config.endpoint = "cloudauth.aliyuncs.com";
            client = new com.aliyun.cloudauth20200618.Client(config);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }

        // 通过以下代码创建RuntimeObject实例并设置运行参数。
        RuntimeOptions runtime = new RuntimeOptions();
        // 设置调用超时时间（单位ms）。
        runtime.readTimeout = 10000;
        // 设置连接超时时间（单位ms）。
        runtime.connectTimeout = 10000;

        // 通过以下代码创建API请求并设置参数。
        ElementSmartVerifyRequest request = new ElementSmartVerifyRequest();
        //认证场景ID。
        request.setSceneId((long) 4464001);
        // 设置商户请求的唯一标识。商户服务端自定义的业务请求唯一标识，用于后续定位排查问题使用，由32位字母、数字组合而成。
        request.setOuterOrderNo("e3c04a77f5ac45s5aw8e6ed20c35a5d0");
        // 模式。 身份证照片识别且认证模式。
        //OCR_ID：身份证照片识别模式。
        //OCR_VERIFY_ID_NAME：身份证照片识别且认证模式。
        //VERIFY_ID_NAME：认证模式。
        request.setMode("OCR_VERIFY_ID_NAME");
        // 固定值 身份证
        request.setCertType("IDENTITY_CARD");
        //数量
        request.setCertName(feituRealAuthImgDto.getName());
        request.setCertNo(feituRealAuthImgDto.getIdNo());
        //正面
        request.setCertUrl(feituRealAuthImgDto.getFront());
        // 身份证国徽面URL。
        request.setCertNationalEmblemUrl(feituRealAuthImgDto.getBack());

        // 通过以下代码发起请求并处理应答和异常。
        ElementSmartVerifyResponse response = client.elementSmartVerify(request, runtime);
        if ("200".equals(response.getCode())) {
            if ("T".equalsIgnoreCase(response.getResultObject().getPassed())) {//T 成功 F 失败
                FeituRealAuthentication feituRealAuthentication = new FeituRealAuthentication();
                JSONObject jsonObject = JSONObject.parseObject(response.getResultObject().getMaterialInfo());
                JSONObject result = JSONObject.parseObject(jsonObject.get("ocrIdCardInfo").toString());
                DateTime birthDate = DateUtil.parse(String.valueOf(result.get("birthDate")), "yyyyMMdd");
                //用户识别是否成年
                ADateUtils.authAdult(birthDate);
                DateTime startDate = DateUtil.parse(String.valueOf(result.get("startDate")), "yyyyMMdd");
                DateTime endDate = DateUtil.parse(String.valueOf(result.get("endDate")), "yyyyMMdd");

                //组合返回信息
                feituRealAuthentication.setName(result.get("certName").toString());
                feituRealAuthentication.setIdNo(result.get("certNo").toString());
                //源数据
                feituRealAuthentication.setBackDataSource(result.toString());
                feituRealAuthentication.setBirthDate(birthDate);
                feituRealAuthentication.setAuthCreateTime(startDate);
                feituRealAuthentication.setAuthExpireTime(endDate);
                feituRealAuthentication.setFaceUrl(feituRealAuthImgDto.getFront());
                feituRealAuthentication.setBackUrl(feituRealAuthImgDto.getBack());

                return feituRealAuthentication;
            } else {
                return null;
            }
        } else if("412".equals(response.getCode())){
            log.info("阿里云认证欠费");
            return null;
        }else if ("428".equals(response.getCode())) {
            log.info("错误识别码：428  提示：" + response.getMessage());
            return null;
        } else {
            log.info("错误识别码：" + response.getCode());
            throw new BaseException("身份证认证失败请重新上传！");
        }
    }


    /***
     *	\* @param certName 姓名
     *	\* @param certNo 身份证号码
     *	\* @param front 正面图片
     *	\* @param back 反面图片
     *	\* @return boolean
     *  \* @Date 2023/11/14 20:16
     *  \* @Author Predator
     *  \* @Description
     *  \*  后台身份证认证信息
     **/
    public static boolean getRecognizeIdCard(String certName, String certNo, String frontUrl, String backUrl) {
        Client client = null;
        try {
            client = ALImgAuthenticationUtils.createClient(SECRETID, SECRETKEY, IMGENDPOINT);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
        RecognizeIdcardRequest frontRecognizeIdcardRequest = new RecognizeIdcardRequest()
                .setUrl(frontUrl).setOutputQualityInfo(true);

        RecognizeIdcardRequest backRecognizeIdcardRequest = new RecognizeIdcardRequest()
                .setUrl(backUrl).setOutputQualityInfo(true);

        RuntimeOptions runtime = new RuntimeOptions();

        try {
            // 复制代码运行请自行打印 API 的返回值
            RecognizeIdcardResponse frontRecognizeIdcardResponse = client.recognizeIdcardWithOptions(frontRecognizeIdcardRequest, runtime);
            RecognizeIdcardResponse backRecognizeIdcardResponse = client.recognizeIdcardWithOptions(backRecognizeIdcardRequest, runtime);

            String front = frontRecognizeIdcardResponse.body.data;
            String back = backRecognizeIdcardResponse.body.data;

            if (!ObjectUtils.isEmpty(frontRecognizeIdcardResponse.getBody().code)
                    || !ObjectUtils.isEmpty(backRecognizeIdcardResponse.getBody().code)) {
                throw new BaseException("图片识别失败！");
            }

            //格式化json数据，
            JSONObject frontData = JSONObject.parseObject(JSONObject.parseObject(JSONObject.parseObject(JSONObject.parseObject(
                    front).getString("data")).getString("face")).getString("data"));

            //身份匹配
            if (certName.equals(frontData.get("name")) //姓名判断
                    && certNo.equals(frontData.get("idNumber"))) { //身份证判断
                return true;
            }

        } catch (TeaException error) {
            // 如有需要，请打印 error
            throw new BaseException(error.message);
        } catch (Exception _error) {
            TeaException error = new TeaException(_error.getMessage(), _error);
            // 如有需要，请打印 error
            throw new BaseException(error.message);
        }

        return false;
    }


    /***
     *	\* @param name 姓名
     *	\* @param creditCode 统一社会信用代码
     *	\* @param businessUrl 营业执照图片
     *	\* @return boolean
     *  \* @Date 2023/11/14 20:46
     *  \* @Author Predator
     *  \* @Description
     *  \* 审核营业执照
     **/
    public static boolean businessLicense(String name, String creditCode, String businessUrl) {
        Client client = null;
        try {
            client = ALImgAuthenticationUtils.createClient(SECRETID, SECRETKEY, IMGENDPOINT);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }

        RecognizeBusinessLicenseRequest recognizeBusinessLicenseRequest = new RecognizeBusinessLicenseRequest()
                .setUrl(businessUrl);
        RuntimeOptions runtime = new RuntimeOptions();
        try {
            // 复制代码运行请自行打印 API 的返回值
            RecognizeBusinessLicenseResponse recognizeBusinessLicenseResponse = client.recognizeBusinessLicenseWithOptions(recognizeBusinessLicenseRequest, runtime);
            if (!ObjectUtils.isEmpty(recognizeBusinessLicenseResponse.getBody().code)) {
                throw new BaseException("图片识别失败！");
            }

            //认证法人姓名和信用代码 格式化
            JSONObject ResultData = JSONObject.parseObject(JSONObject.parseObject(
                    recognizeBusinessLicenseResponse.getBody().data).getString("data"));

            if (name.equals(ResultData.get("legalPerson")) //法人判断
                    && creditCode.equals(ResultData.get("creditCode"))) { //信用码判断
                return true;
            }

        } catch (TeaException error) {
            // 如有需要，请打印 error
            throw new BaseException(error.message);
        } catch (Exception _error) {
            TeaException error = new TeaException(_error.getMessage(), _error);
            // 如有需要，请打印 error
            throw new BaseException(error.message);
        }

        return false;
    }

    /***
     *	\* @param companyAccount 公司账户名
     *	\* @param companyBank 公司开户银行
     *	\* @param companyNumber 公司开户账号
     *	\* @param accountPermit 开户许可证图片地址
     *	\* @return boolean
     *  \* @Date 2023/11/15 9:39
     *  \* @Author Predator
     *  \* @Description
     *  \* 开户行识别
     **/
    public static boolean AccountBankIdentification(String companyAccount, String companyBank, String companyNumber, String accountPermit) {
        Client client = null;
        try {
            client = ALImgAuthenticationUtils.createClient(SECRETID, SECRETKEY, IMGENDPOINT);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }

        RecognizeBankAccountLicenseRequest recognizeBankAccountLicenseRequest = new RecognizeBankAccountLicenseRequest()
                .setUrl(accountPermit);
        RuntimeOptions runtime = new RuntimeOptions();
        try {
            // 复制代码运行请自行打印 API 的返回值
            RecognizeBankAccountLicenseResponse recognizeBankAccountLicenseResponse = client.recognizeBankAccountLicenseWithOptions(recognizeBankAccountLicenseRequest, runtime);
            if (!ObjectUtils.isEmpty(recognizeBankAccountLicenseResponse.getBody().code)) {
                throw new BaseException("图片识别失败！");
            }

            //格式化返回数据
            JSONObject ResultData = JSONObject.parseObject(JSONObject.parseObject(
                    recognizeBankAccountLicenseResponse.getBody().data).getString("data"));

            if (companyAccount.equals(ResultData.get("customerName")) //公司名
                    && companyBank.equals(ResultData.get("depositaryBank")) //开户银行
                    && companyNumber.equals(ResultData.get("bankAccount"))) { //开户账号
                return true;
            }
        } catch (TeaException error) {
            // 如有需要，请打印 error
            com.aliyun.teautil.Common.assertAsString(error.message);
        } catch (Exception _error) {
            TeaException error = new TeaException(_error.getMessage(), _error);
            // 如有需要，请打印 error
            com.aliyun.teautil.Common.assertAsString(error.message);
        }
        return false;
    }


    /***
     *	\* @param broadcastGuild 公会审核对象
     *	\* @return boolean
     *  \* @Date 2023/11/15 9:55
     *  \* @Author Predator
     *  \* @Description
     *  \*  后台数据审核
     **/
    public static boolean GuildReview(BroadcastGuild broadcastGuild) throws Exception {
        //TODO: 后台审核
        FeituRealAuthImgDto feituRealAuthImgDto = new FeituRealAuthImgDto();
        feituRealAuthImgDto.setName(broadcastGuild.getLegalName());
        feituRealAuthImgDto.setIdNo(broadcastGuild.getLegalCard());
        feituRealAuthImgDto.setFront(broadcastGuild.getLegalCardFront());
        feituRealAuthImgDto.setBack(broadcastGuild.getLegalCardBack());

        //身份证审核
//        if (!getRecognizeIdCard(broadcastGuild.getLegalName(), broadcastGuild.getLegalCard(),
//                broadcastGuild.getLegalCardFront(), broadcastGuild.getLegalCardBack())) {
//            throw new BaseException("法人身份证不匹配!");
//        }
        //身份证审核
        if (ObjectUtils.isEmpty(realAuth(feituRealAuthImgDto))) {
            throw new BaseException("法人身份证不匹配!");
        }


        //营业执照审核
        if (!businessLicense(broadcastGuild.getLegalName(), broadcastGuild.getGuildUscc(),
                broadcastGuild.getGuildLicense())) {
            throw new BaseException("营业执照信息不匹配!");
        }

        //开户行审核
        if (!AccountBankIdentification(broadcastGuild.getCompanyAccount(), broadcastGuild.getCompanyBank(),
                broadcastGuild.getCompanyNumber(), broadcastGuild.getAccountPermit())) {
            throw new BaseException("开户许可证不匹配!");
        }

        return true;
    }

}
