package com.feitu.app.utils.ali;

import com.alibaba.fastjson2.JSONObject;
import com.aliyun.cloudauth20190307.Client;
import com.aliyun.cloudauth20190307.models.DescribeFaceVerifyRequest;
import com.aliyun.cloudauth20190307.models.DescribeFaceVerifyResponse;
import com.aliyun.cloudauth20190307.models.InitFaceVerifyRequest;
import com.aliyun.cloudauth20190307.models.InitFaceVerifyResponse;
import com.aliyun.tea.TeaException;
import com.aliyun.teaopenapi.models.Config;
import com.aliyun.teautil.models.RuntimeOptions;
import com.feitu.app.domain.dto.RealAuthDto;
import com.feitu.common.exception.base.BaseException;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 * \* @author: Predator
 * \* Date: 2023/11/14 11:23
 * \* Description:
 * \ 阿里云实名认证
 */
@Component
@Slf4j
public class ALRealAuthenticationUtils {

    private static Long SCENEID; //要接入的认证场景ID Long
    private static String OUTERORDERNO; //您自定义的业务唯一标识
    private static String SECRETID; //id
    private static String SECRETKEY; //key

    private static String ENDPOINT; //app业务地址

    private static String IMGENDPOINT; //图片业务地址


    @Value(value = "${ali.real.sceneId}")
    public void setRegionId(Long sceneId) {
        ALRealAuthenticationUtils.SCENEID = sceneId;
    }

    @Value(value = "${ali.real.outerOrderNo}")
    public void setRegionId(String outerOrderNo) {
        ALRealAuthenticationUtils.OUTERORDERNO = outerOrderNo;
    }

    @Value(value = "${ali.secretId}")
    public void setSecretId(String secretId) {
        ALRealAuthenticationUtils.SECRETID = secretId;
    }

    @Value(value = "${ali.secretKey}")
    public static void setSecretkey(String secretKey) {
        ALRealAuthenticationUtils.SECRETKEY = secretKey;
    }

    @Value(value = "${ali.real.endpoint}")
    public static void setEndpoint(String Endpoint) {
        ALRealAuthenticationUtils.ENDPOINT = Endpoint;
    }

    @Value(value = "${ali.real.imgEndpoint}")
    public static void setImgEndpoint(String ImgEndpoint) {
        ALRealAuthenticationUtils.IMGENDPOINT = ImgEndpoint;
    }

    /**
     * 使用AK&SK初始化账号Client
     *
     * @param accessKeyId     id
     * @param accessKeySecret secret
     * @param endpoint        网址
     * @return Client
     */
    public static Client createClient(String accessKeyId, String accessKeySecret, String endpoint) throws Exception {
        Config config = new Config()
                // 必填，您的 AccessKey ID
                .setAccessKeyId(accessKeyId)
                // 必填，您的 AccessKey Secret
                .setAccessKeySecret(accessKeySecret);
        // Endpoint 请参考 https://api.aliyun.com/product/Cloudauth
        config.endpoint = endpoint;
        return new Client(config);
    }

    /***
     *	\* @param  description
     *  \* @Date 2023/11/14 13:42
     *  \* @Author Predator
     *  \* @return String CertifyId
     *  \* @Description
     *  \*  App的InitFaceVerify
     *  \*  每次开始认证前，通过本接口获取CertifyId，用来串联认证请求中的各个接口
     *  /* (获取认证唯一标识CertifyId)
     **/
    public static String initFaceVerify(RealAuthDto realAuthDto) {
        Client client = null;
        try {
            client = ALRealAuthenticationUtils.createClient(System.getenv("FEITU_ALI_AUTH_AK"),
                    System.getenv("FEITU_ALI_AUTH_SK"), "cloudauth.aliyuncs.com");
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
        InitFaceVerifyRequest initFaceVerifyRequest = new InitFaceVerifyRequest()
                .setSceneId(1000008800L) //认证场景ID
                .setOuterOrderNo("e0c34a77f5ac40a5aa5e6ed20c35ascd") //自定义商户请求的唯一标识
                .setProductCode("ID_PRO") //固定值 App认证
                .setCertType("IDENTITY_CARD") //证件类型
                //LIVENESS（默认）：眨眼动作活体检测。
                //PHOTINUS_LIVENESS：眨眼动作活体+炫彩活体双重检测。
                //MULTI_ACTION：多动作活体检测。当前为眨眼+任意摇头检测。
                .setMobile("MULTI_ACTION")
                .setCertName(realAuthDto.getCertName()) //姓名
                .setCertNo(realAuthDto.getCertNo()) //证件号码
                .setMetaInfo(realAuthDto.getMetaInfo()); //Metainfo环境参数

        RuntimeOptions runtime = new RuntimeOptions();
        InitFaceVerifyResponse resp = null;
        try {
            resp = client.initFaceVerifyWithOptions(initFaceVerifyRequest, runtime);
            if ("success".equals(resp.body.message)) {
                return resp.body.resultObject.certifyId;
            } else {
                throw new BaseException(resp.body.message);
            }
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
//        return null;
    }

    /***
     *	\* @param  description
     *  \* @Date 2023/11/14 13:43
     *  \* @Author Predator
     *  \* @return boolean ture 认证成功！ false 认证失败
     *  \* @Description
     *  \*  App的 DescribeFaceVerify查
     *  \* 当接入方移动端收到回调之后，其服务端可以调用此接口，来获取相应的认证状态和认证资料
     *  \* (获取认证结果)
     **/
    public static boolean describeFaceVerify(String certifyId) {
        Client client = null;
        try {
            client = ALRealAuthenticationUtils.createClient(System.getenv("FEITU_ALI_AUTH_AK"),
                    System.getenv("FEITU_ALI_AUTH_SK"), "cloudauth.aliyuncs.com");
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
        DescribeFaceVerifyRequest describeFaceVerifyRequest = new DescribeFaceVerifyRequest()
                .setSceneId(1000008800L)
                .setCertifyId(certifyId);
        RuntimeOptions runtime = new RuntimeOptions();

        try {
            // 复制代码运行请自行打印 API 的返回值
            DescribeFaceVerifyResponse describeFaceVerifyResponse =
                    client.describeFaceVerifyWithOptions(describeFaceVerifyRequest, runtime);

            System.out.println("消息体：" + JSONObject.toJSONString(describeFaceVerifyResponse.body));

            if ("T".equals(describeFaceVerifyResponse.body.resultObject.passed)) {
                JSONObject jsonObject = JSONObject.parseObject(describeFaceVerifyResponse.body.resultObject.materialInfo);
                //输出身份证信息
                System.out.println(jsonObject.get("faceAge"));
                //未成年判断
                if (Integer.parseInt(jsonObject.get("faceAge").toString()) < 18) {
                    throw new BaseException("用户未成年！");
                }
                //获取身份证图片
//                JSONObject ocrPictureFront = jsonObject.getJSONObject("ocrPictureFront");
//                String faceUrl = String.valueOf(ocrPictureFront.get("ossIdFaceUrl"));
//                String backUrl = String.valueOf(ocrPictureFront.get("ossIdNationalEmblemUrl"));
                //OCR识别身份证信息
//                FeituRealAuthentication appRecognizeIdCard = ALImgAuthenticationUtils.getAppRecognizeIdCard(faceUrl, backUrl);
//                if(ObjectUtil.isNotEmpty(appRecognizeIdCard)){
//                    return appRecognizeIdCard;
//                }
                return true;
            } else {
                System.out.println("消息体：" + JSONObject.toJSONString(describeFaceVerifyResponse.body));
                System.out.println("认证错误！");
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


    /**
     * 身份证号匹配规则
     *
     * @param real
     * @return
     */
    public static boolean matchRealAuth(String real) {
        String patt = "";
        if (real.length() == 15) { //15位一代身份证
            patt = "^[1-9]\\d{5}\\d{2}((0[1-9])|(10|11|12))(([0-2][1-9])|10|20|30|31)\\d{3}$";
        } else if (real.length() == 18) { //18位二代身份证
            patt = "^[1-9]\\d{5}(18|19|([23]\\d))\\d{2}((0[1-9])|(10|11|12))(([0-2][1-9])|10|20|30|31)\\d{3}[0-9Xx]$";
        } else {
            return false;
        }
        Pattern r = Pattern.compile(patt);
        Matcher matcher = r.matcher(real);
        return matcher.find();
    }

}
