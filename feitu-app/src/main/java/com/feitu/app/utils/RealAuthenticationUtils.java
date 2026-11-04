//package com.feitu.app.utils;
//
//import com.alibaba.fastjson2.JSONObject;
//import com.feitu.common.exception.base.BaseException;
//import lombok.extern.slf4j.Slf4j;
//import okhttp3.*;
//import org.springframework.beans.factory.annotation.Value;
//import org.springframework.stereotype.Component;
//
//import java.io.IOException;
//
///**
// * \* @author: Predator
// * \* Date: 2023/11/10 15:58
// * \* Description:
// * \ 实名认证工具类
// */
//@Slf4j
//@Component
//public class RealAuthenticationUtils {
//
//    private static String apiKey;
//    private static String secretKey;
//
//    static final OkHttpClient HTTP_CLIENT = new OkHttpClient().newBuilder().build();
//
//    /***
//     *  \* @Date 2023/11/10 16:05
//     *  \* @Author Predator
//     *  \* @Description
//     *  \*  获取token
//     **/
//    public static String getToken() {
//        MediaType mediaType = MediaType.parse("application/json");
//        RequestBody body = RequestBody.create(mediaType, "");
//        Request request = new Request.Builder()
//                .url("https://aip.baidubce.com/oauth/2.0/token?client_id=" + apiKey
//                        + "&client_secret=" + secretKey + "&grant_type=client_credentials")
//                .method("POST", body)
//                .addHeader("Content-Type", "application/json")
//                .addHeader("Accept", "application/json")
//                .build();
//        Response response = null;
//        try {
//            response = HTTP_CLIENT.newCall(request).execute();
//            if (response.body() != null) {
//
////                结果：{
////                    "refresh_token": "25.fa198707318065ea0223d392eddca7c2.315360000.2014964732.282335-42734519",
////                        "expires_in": 2592000,
////                        "session_key": "9mzdWui+AlFpatusWLQO7Q+TZwm1rSET3CIF/url1b9oidqkfHZo8T4nocNmFvoMiZ5D7PqHPv4I/eKJXc6XoSeuia96ng==",
////                        "access_token": "24.a4c47802ab7c9cebe277ba322c54089b.2592000.1702196732.282335-42734519",
////                        "scope": "public brain_all_scope vis-faceverify_faceverify_h5-face-liveness vis-faceverify_FACE_V3 vis-faceverify_idl_face_merge vis-faceverify_FACE_EFFECT vis-faceverify_face_feature_sdk brain_face_scene_scope wise_adapt lebo_resource_base lightservice_public hetu_basic lightcms_map_poi kaidian_kaidian ApsMisTest_Test权限 vis-classify_flower lpq_开放 cop_helloScope ApsMis_fangdi_permission smartapp_snsapi_base smartapp_mapp_dev_manage iop_autocar oauth_tp_app smartapp_smart_game_openapi oauth_sessionkey smartapp_swanid_verify smartapp_opensource_openapi smartapp_opensource_recapi fake_face_detect_开放Scope vis-ocr_虚拟人物助理 idl-video_虚拟人物助理 smartapp_component smartapp_search_plugin avatar_video_test b2b_tp_openapi b2b_tp_openapi_online smartapp_gov_aladin_to_xcx",
////                        "session_secret": "247e30966056a9736bb78d620b22e02f"
////                }
//
//                JSONObject jsonObject = JSONObject.parseObject(response.body().string());
//                return jsonObject.getString("access_token");
//            }
//
//        } catch (IOException e) {
//            throw new BaseException(e.getMessage());
//        }
//
//        return null;
//    }
//
//
//    /***
//     *	\* @param name 姓名
//     *	\* @param IdNo 身份证
//     *	\* @param base64 图片
//     *	\* @return boolean
//     *  \* @Date 2023/11/10 16:42
//     *  \* @Author Predator
//     *  \* @Description
//     *  \*  发送认证接口
//     **/
//    public static boolean authentication(String name, String IdNo, String base64) {
//        MediaType mediaType = MediaType.parse("application/json");
//        RequestBody body = RequestBody.create(mediaType, "{\"image_type\":\"" + base64
//                + "\",\"id_card_number\":\"" + IdNo + "\",\"name\":\"" + name
//                + "\",\"spoofing_control\":\"NONE\",\"quality_control\":\"NONE\"}");
//        Request request = new Request.Builder()
//                //TODO:token未获取
//                .url("https://aip.baidubce.com/rest/2.0/face/v4/mingjing/verify?access_token=")
//                .method("POST", body)
//                .addHeader("Content-Type", "application/json")
//                .addHeader("Accept", "application/json")
//                .build();
//        Response response = null;
//        try {
//            response = HTTP_CLIENT.newCall(request).execute();
//            System.out.println(response.body().string());
//            JSONObject jsonObject = JSONObject.parseObject(response.body().string());
//            //结果操作
//        } catch (IOException e) {
//            throw new BaseException(e.getMessage());
//        }
//
//        return false;
//    }
//
//    /***
//     *	\* @param  url 营业执照地址
//     *  \* @Date 2023/11/11 17:03
//     *  \* @Author Predator
//     *  \* @Description
//     *  \* 营业执照识别
//     **/
//    public static void businessLicense(String url){
//        MediaType mediaType = MediaType.parse("application/x-www-form-urlencoded");
//        //图片地址
//        RequestBody body = RequestBody.create(mediaType, "url="+url);
//        Request request = new Request.Builder()
//                //TODO:token未获取
//                .url("https://aip.baidubce.com/rest/2.0/ocr/v1/business_license?access_token=")
//                .method("POST", body)
//                .addHeader("Content-Type", "application/x-www-form-urlencoded")
//                .addHeader("Accept", "application/json")
//                .build();
//        Response response = null;
//        try {
//            response = HTTP_CLIENT.newCall(request).execute();
//            System.out.println(response.body().string());
//            //结果操作
//            JSONObject jsonObject = JSONObject.parseObject(response.body().string());
//        } catch (IOException e) {
//            throw new RuntimeException(e);
//        }
//
//
//    }
//
//    @Value(value = "${real.apiKey}")
//    public void setApiKey(String apiKey) {
//        RealAuthenticationUtils.apiKey = apiKey;
//    }
//
//    @Value(value = "${real.secretKey}")
//    public void setSecretKey(String secretKey) {
//        RealAuthenticationUtils.secretKey = secretKey;
//    }
//}
