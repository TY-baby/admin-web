//package com.feitu;
//
//import com.fasterxml.jackson.databind.ObjectMapper;
//import com.feitu.system.service.SysUserInformationService;
//import com.feitu.transfer.config.GongmallConfig;
//import com.feitu.transfer.mapper.GongmallMapper;
//import com.feitu.transfer.utils.GongmallApiUtil;
//import com.google.gson.Gson;
//import com.google.gson.reflect.TypeToken;
//import org.junit.jupiter.api.Test;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.boot.test.context.SpringBootTest;
//
//import java.time.LocalDateTime;
//import java.time.format.DateTimeFormatter;
//import java.util.HashMap;
//import java.util.Map;
//
//@SpringBootTest(classes = FeiTuApplication.class)
//public class GoonMallTest {
//    @Autowired
//    private SysUserInformationService sysUserInformationService;
//    @Autowired
//    private GongmallMapper gongmallMapper;
//    @Test
//    void merchantContractGetList() {
//        Map<String, Object> stringObjectHashMap = new HashMap<>();
//        stringObjectHashMap.put("serviceId", GongmallConfig.SERVICE_ID);
//        System.out.println(GongmallApiUtil.merchantContractGetList(stringObjectHashMap));
//    }
//
//    @Test
//    void rechargeInfo() {
//        System.out.println(GongmallApiUtil.rechargeInfo());
//    }
//
//    @Test
//    void merchantIncomeAccountInfo() {
//        System.out.println(GongmallApiUtil.merchantIncomeAccountInfo());
//    }
//
//    @Test
//    void asfdsf() {
//        Map<String, Object> map = new HashMap<>();
//        map.put("identity", "510603199804117953");
//        System.out.println(GongmallApiUtil.getContractStatus(map));
////        Map<String, Object> map2 = new HashMap<>();
////        map2.put("identity", "510603199804117954");
////        System.out.println(GongmallApiUtil.getContractStatus(map2));
//    }
//    @Test
//    void getContractStatus() {
//        System.out.println(sysUserInformationService.selectRealAuthInfo(428185L));
//        Map<String,String> userInfo=sysUserInformationService.selectRealAuthInfo(428185L);
//
//        Map<String, Object> map = new HashMap<>();
//        map.put("identity", userInfo.get("Id_No"));
//        String result= GongmallApiUtil.getContractStatus(map);
//        System.out.println(result);
//        ObjectMapper objectMapper = new ObjectMapper();
//        Map<String, Object> params;
//        params = (new Gson()).fromJson(result, new TypeToken<Map<String, Object>>(){}.getType());
//        System.out.println(params.get("success"));
//        Double processStatusDouble = (Double) ((Map<String, Object>) params.get("data")).get("processStatus");
//        int processStatus = processStatusDouble.intValue();
//        System.out.println(processStatus);
//    }
//    @Test
//    void doSinglePaymentBANK() {
//        Map<String, Object> map = new HashMap<>();
//
//        map.put("requestId", "a144");
//        //用户填写手机号
//        map.put("mobile", "12345678901");
//        map.put("name", "夏鹏程");
//        //用户填写提现金额
//        map.put("amount", "100");
//        map.put("identity", "510603199804117953");
//        //用户填写银行账号
//        map.put("bankAccount", "6217903100019523778");
//        map.put("withdrawCallbackUrl", GongmallConfig.TRANS_NOTIFY_URL);
//        map.put("dateTime", LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyyMMddHHmmss")));
//        map.put("salaryType", "BANK");
//        String s=GongmallApiUtil.doSinglePayment(map);
//        System.out.println(s);
//        ObjectMapper objectMapper = new ObjectMapper();
//        Map<String, Object> result;
//        result = (new Gson()).fromJson(s, new TypeToken<Map<String, Object>>(){}.getType());
//        System.out.println(true==(boolean)result.get("success"));
//    }
//    @Test
//    void doSinglePaymentALI() {
//        Map<String, Object> map = new HashMap<>();
//
//        map.put("requestId", "a130");
//        //用户填写手机号
//        map.put("mobile", "12345678901");
//        map.put("name", "夏鹏程");
//        //用户填写提现金额
//        map.put("amount", "100");
//        map.put("identity", "510603199804117953");
//        //用户填写银行账号
//        map.put("bankAccount", "17608387167");
//        map.put("withdrawCallbackUrl", GongmallConfig.TRANS_NOTIFY_URL);
//        map.put("dateTime", LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyyMMddHHmmss")));
//        map.put("salaryType", "ALIPAY");
//        System.out.println(GongmallApiUtil.doSinglePayment(map));
//    }
//    @Test
//    void transQuery() {
//
//        System.out.println(GongmallApiUtil.transQuery("a123"));
//    }
//
//    @Test
//    void asdaf() {
//        System.out.println(LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyyMMddHHmmss")));
//    }
//    @Test
//    void afdds(){
//        System.out.println(GongmallApiUtil.deleteContract("510603199804117953"));
//    }
//    @Test
//    void getContractStatus1(){
//        System.out.println(gongmallMapper.findContract("510603199804117953"));    }
//    @Test
//    void getContractStatusByContractId(){
//        Map<String,Object> map=new HashMap<>();
//        map.put("identity","500228200007081803");
//        map.put("contractId","5825781");
//        System.out.println(GongmallApiUtil.getContractStatusByContractId(map));
//    }
////    @Test
////    void afsaaaaa() {
////        Map<String, Object> paramMap = new HashMap<>();
////        String url = "https://openapi-qa.gongmall.com/api/merchant/queryBalance";
////        String appKey = "5d34ba89505743e8b4c6538d241a4424";
////        String appSecret = "4de8acf0d8aa84c0554fa3b79916c4e0";
////        String nonce = String.valueOf(idWorker.nextId());
////        System.out.println(nonce);
////        paramMap.put(APP_KEY, appKey);
////        Long timeStamp=System.currentTimeMillis();
////        System.out.println(timeStamp);
////        paramMap.put(TIMESTAMP, timeStamp);
////        paramMap.put(NONCE, nonce);
////        paramMap.put(SERVICE_ID,"150");
////        String sign = calculateSign(paramMap, appSecret);
////        System.out.println(sign);
////        paramMap.put(SIGN, sign);
////        String result = doPost(url, paramMap);
////        System.out.println(result);
////    }
////    @Test
////    void afsaaaaaa() {
////        Map<String, Object> paramMap = new HashMap<>();
////        String url = "https://openapi-qa.gongmall.com/api/merchant/contract/getList";
////        String appKey = "5d34ba89505743e8b4c6538d241a4424";
////        String appSecret = "4de8acf0d8aa84c0554fa3b79916c4e0";
////        String nonce = String.valueOf(idWorker.nextId());
////        System.out.println(nonce);
////        paramMap.put(APP_KEY, appKey);
////        Long timeStamp=System.currentTimeMillis();
////        System.out.println(timeStamp);
////        paramMap.put(TIMESTAMP, timeStamp);
////        paramMap.put(NONCE, nonce);
////        paramMap.put(SERVICE_ID,"150");
////        String sign = calculateSign(paramMap, appSecret);
////        System.out.println(sign);
////        paramMap.put(SIGN, sign);
////        String result = doPost(url, paramMap);
////        System.out.println(result);
////    }
//
////    public static String doPost(String url, Map<String, Object> paramMap) {
////        HttpPost httpPost = new HttpPost(url);
////        ArrayList<BasicNameValuePair> list = new ArrayList<>();
////        paramMap.forEach((key, value) -> list.add(new BasicNameValuePair(key, value.toString())));
////        CloseableHttpClient httpClient = HttpClients.createDefault();
////        try {
////            if (Objects.nonNull(paramMap) && paramMap.size() > 0) {
////                httpPost.setEntity(new UrlEncodedFormEntity(list, "UTF-8"));
////            }
////            HttpResponse response = httpClient.execute(httpPost);
////            HttpEntity entity = response.getEntity();
////            return EntityUtils.toString(entity, "UTF-8");
////        } catch (IOException e) {
////            e.printStackTrace();
////        } finally {
////            if (Objects.nonNull(httpClient)) {
////                try {
////                    httpClient.close();
////                } catch (IOException e) {
////                    e.printStackTrace();
////                }
////            }
////        }
////        return null;
////    }
////
////
////    public static String calculateSign(Map<String, Object> params, String appSecret) {
////        String[] keys = params.keySet().toArray(new String[0]);
////        Arrays.sort(keys);
////
////        StringBuilder toSign = new StringBuilder();
////        for (String key : keys) {
////            String value = String.valueOf(params.get(key));
////            if (value != null && !value.isEmpty()) {
////                toSign.append(key).append("=").append(value).append("&");
////            }
////        }
////
////        toSign.append("appSecret=").append(appSecret);
////
////        return MD5(toSign.toString()).toUpperCase();
////    }
////
////    private static String MD5(String source) {
////        try {
////            MessageDigest md = MessageDigest.getInstance("MD5");
////            byte[] bytes = md.digest(source.getBytes());
////            StringBuilder sb = new StringBuilder();
////            for (byte b : bytes) {
////                String hex = Integer.toHexString(0xff & b);
////                if (hex.length() == 1) sb.append('0');
////                sb.append(hex);
////            }
////            return sb.toString();
////        } catch (NoSuchAlgorithmException e) {
////            throw new RuntimeException(e);
////        }
////    }
//}
