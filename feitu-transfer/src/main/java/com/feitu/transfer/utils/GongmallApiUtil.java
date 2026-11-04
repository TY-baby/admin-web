package com.feitu.transfer.utils;

import com.feitu.common.utils.uuid.SnowflakeIdWorker;
import com.feitu.transfer.config.GongmallConfig;
import lombok.NonNull;

import java.util.HashMap;
import java.util.Map;

public class GongmallApiUtil {
    static SnowflakeIdWorker idWorker = new SnowflakeIdWorker(0, 0);

    private static String sendPostRequest(String url, Map<String, Object> params) {
        Map<String, Object> paramMap = new HashMap<>(params);
        String nonce = String.valueOf(idWorker.nextId());
        paramMap.put("appKey", GongmallConfig.APP_KEY); // 公共参数
        Long timeStamp = System.currentTimeMillis();
        paramMap.put("timestamp", timeStamp); // 公共参数
        paramMap.put("nonce", nonce); // 公共参数
        String sign = SignUtil.calculateSign(paramMap);
        paramMap.put("sign", sign); // 公共参数
        return PostUtil.doPost(url, paramMap);
    }

    public static String merchantContractGetList(@NonNull Map<String, Object> map) {
        String url = GongmallConfig.MERCHANT_CONTRACT_GETLIST;
        return sendPostRequest(url, map);
    }

    /**
     * 发起签署
     * serviceId	            否	String	服务主体id，不传则自动按默认服务商处理请求
     * name	                    是	String	姓名 (敏感信息，如需加密方法详见敏感字段加密说明)
     * mobile	                是	String	手机号 (敏感信息，如需加密方法详见敏感字段加密说明)
     * certificateType	        是	Integer	详见页尾：证件类型枚举
     * identity	                是	String	证件号码 (敏感信息，如需加密方法详见敏感字段加密说明)
     * templateId	            否	String	电签合同模板id（来源：通过查询合同模板），如不传则取最新的合同模板id
     * bankAccountNo	        否	String	默认银行账号 (敏感信息，如需加密方法详见敏感字段加密说明)
     * alipayAccountNo	        否	String	默认支付宝账号 (敏感信息，如需加密方法详见敏感字段加密说明)
     * identityFrontBase64	    否	String	证件头像面图片base64（图片大小不能超过3M）（配置需要上传身份证必传，否则可不传）
     * identityBackgroundBase64	否	String	证件国徽面图片base64（图片大小不能超过3M）（配置需要上传身份证必传，否则可不传)
     */
    public static String merchantEmployeeSyncInfo(Map<String, Object> map) {
        String url = GongmallConfig.MERCHANT_EMPLOYEE_SYNCINFO;
        return sendPostRequest(url, map);
    }

    /**
     * 确认签署
     * serviceId	否	String	服务主体id，不传则自动按默认服务商处理请求
     * mobile	    是	String	手机号 (敏感信息，如需加密方法详见敏感字段加密说明)
     * contractId	是	String	待签署合同id（来源：发起签署返回值）
     * captcha	    是	String	验证码
     *
     * @param map
     * @return
     */
    public static String merchantEmployeeSignContract(Map<String, Object> map) {
        String url = GongmallConfig.MERCHANT_EMPLOYEE_SIGNCONTRACT;
        return sendPostRequest(url, map);
    }

    /**
     * 查询合同状态（使用模板ID）
     * serviceId	否	String	服务主体id，不传则自动按默认服务商处理请求
     * identity	    是	String	身份证号 (敏感信息，如需加密方法详见敏感字段加密说明)
     * templateId	否	String	电签合同模板id（员工发起签署时传递的合同模板id，如不传则取最新的合同模板id)
     *
     * @param map
     * @return
     */
    public static String getContractStatus(Map<String, Object> map) {
        String url = GongmallConfig.MERCHANT_EMPLOYEE_GETCONTRACTSTATUS;
        return sendPostRequest(url, map);
    }

    /**
     * 查询合同（使用合同ID）
     * serviceId	否	String	服务主体id，不传则自动按默认服务商处理请求
     * identity	    是	String	证件号码 (敏感信息，如需加密方法详见敏感字段加密说明)
     * contractId	是	String	电签合同id （员工发起签署后返回的合同id）
     *
     * @param map
     * @return
     */
    public static String getContractStatusByContractId(Map<String, Object> map) {
        String url = GongmallConfig.MERCHANT_EMPLOYEE_GETCONTRACTSTATUSBYCONTRACTID;
        return sendPostRequest(url, map);
    }

    /**
     * 解除签署
     * identity	是	String	身份证号 (敏感信息，如需加密方法详见敏感字段加密说明)
     *
     * @param identity
     * @return
     */
    public static String deleteContract(String identity) {
        Map<String, Object> map = new HashMap<>();
        map.put("identity",identity);
        String url = GongmallConfig.MERCHANT_EMPLOYEE_DELETECONTRACT;
        return sendPostRequest(url, map);
    }

    /**
     * 更新员工默认手机号或者账号
     * name	            否	String	姓名 注意：更新银行账号需要必传 (敏感信息，如需加密方法详见敏感字段加密说明)
     * mobile	        否	String	手机号 (敏感信息，如需加密方法详见敏感字段加密说明)
     * identity	        是	String	证件号码 (敏感信息，如需加密方法详见敏感字段加密说明)
     * bankAccountNo	否	String	默认银行账号 (敏感信息，如需加密方法详见敏感字段加密说明)
     * alipayAccountNo	否	String	默认支付宝账号 (敏感信息，如需加密方法详见敏感字段加密说明)
     *
     * @param map
     * @return
     */
    public static String updateEmployee(Map<String, Object> map) {
        String url = GongmallConfig.MERCHANT_EMPLOYEE_UPDATEEMPLOYEE;
        return sendPostRequest(url, map);
    }

    /**
     * 添加银行卡
     * name	            是	String	姓名 (敏感信息，如需加密方法详见敏感字段加密说明)
     * identity	        是	String	证件号码 (敏感信息，如需加密方法详见敏感字段加密说明)
     * bankAccountNo	是	String	银行卡号 (敏感信息，如需加密方法详见敏感字段加密说明)
     *
     * @param map
     * @return
     */
    public static String addBankAccount(Map<String, Object> map) {
        String url = GongmallConfig.MERCHANT_EMPLOYEE_ADDBANKACCOUNT;
        return sendPostRequest(url, map);
    }


    /**
     * 提现
     * serviceId	        否	String	服务主体id，不传则自动按默认服务商处理请求
     * requestId	        是	String	客户请求标识,最长32位(用户提现时商户系统自动生成，每个requestId代表一个提现请求，工猫作为每笔提现记录的唯一标识)
     * mobile	            是	String	手机号 (敏感信息，如需加密方法详见敏感字段加密说明)
     * name	                是	String	姓名 (敏感信息，如需加密方法详见敏感字段加密说明)
     * amount	            是	BigDecimal	提现金额 (注意：支付宝实发金额最低0.1元 微信实发金额最低0.3元)
     * identity	            是	String	证件号码 (敏感信息，如需加密方法详见敏感字段加密说明)
     * bankAccount	        是	String	入款账号 银行卡提现此字段传入员工绑定的银行卡，支付宝提现此字段请传入员工绑定的支付宝账号，当是微信提现时这个字段对应的是openId (敏感信息，如需加密方法详见敏感字段加密说明)
     * withdrawCallbackUrl	否	String	自定义结果回调地址,如果不为空，则按此地址回调提现结果，否则按照商定固定地址回调提现结果，长度小于256字符
     * dateTime	            是	String	申请时间(yyyyMMddHHmmss)
     * remark	            否	String	单据描叙，最长20位
     * extRemark	        否	String	扩展备注，最长32位，此字段不会展示给用户
     * salaryType	        是	String	商户提现账户类型 银行通道:BANK, 微信通道:WECHAT, 支付宝通道:ALIPAY 例如：传BANK会从商户银行账户扣款
     * alipayAccountType	否	String	支付宝收款账户类型（当salaryType是支付宝通道(ALIPAY)时，用来区分支付宝收款账户类型：LOGON_ID(支付宝账号)，USER_ID(用户标识)，BANKCARD_ACCOUNT(银行卡)，不传默认支付宝账号）
     * wxAppid	            否	String	微信APPID(当提现类型为微信渠道时必填，同时须保证openid属于当前传递的wxAppid，且跟工猫微信商户号绑定过)。
     *
     * @param map
     * @return
     */
    public static String doSinglePayment(Map<String, Object> map) {
        String url = GongmallConfig.MERCHANT_DOSINGLEPAYMENT;
        return sendPostRequest(url, map);
    }

    /**
     * 查询单笔提现结果
     * requestId	是	String	客户请求标识，最长32位(用户提现时商户系统自动生成，每个requestId代表一个提现请求，工猫作为每笔提现记录的唯一标识)
     *
     * @param requestId
     * @return
     */
    public static String transQuery(String requestId) {
        Map<String, Object> map= new HashMap<>();
        map.put("requestId",requestId);
        String url = GongmallConfig.MERCHANT_TRANSQUERY;
        return sendPostRequest(url, map);
    }

    /**
     * 查询本月度还可以向指定人员付款的额度
     * serviceId	否	String	服务主体id，不传则自动按默认服务商处理请求
     * identity	    是	String	证件号码 (敏感信息，如需加密方法详见敏感字段加密说明)
     *
     * @param serviceId
     * @param identity
     * @return
     */
    public static String queryLimit(String serviceId,String identity) {
        Map<String, Object> map= new HashMap<>();
        map.put("serviceId",serviceId);
        map.put("identity",identity);
        String url = GongmallConfig.MERCHANT_QUERYLIMIT;
        return sendPostRequest(url, map);
    }

    /**
     * 提现到账后才可查询回单，建议提现到账1小时后再查询
     * requestId	是	String	客户请求标识，最长32位(用户提现时商户系统自动生成，每个requestId代表一个提现请求，工猫作为每笔提现记录的唯一标识)
     *
     * @param requestId
     * @return
     */
    public static String receiptQuery(String requestId) {
        Map<String, Object> map = new HashMap<>();
        map.put("requestId",requestId);
        String url = GongmallConfig.MERCHANT_RECEIPTQUERY;
        return sendPostRequest(url, map);
    }

    /**
     * 查询商户当前余额
     * serviceId	否	String	服务主体id，不传则自动按默认服务商处理请求
     *
     * @param serviceId
     * @return
     */
    public static String queryBalance(String serviceId) {
        HashMap<String, Object> map = new HashMap<>();
        map.put("serviceId",serviceId);
        String url = GongmallConfig.MERCHANT_QUERY_BALANCE;
        return sendPostRequest(url, map);
    }

    /**
     * serviceId	    否	String	服务主体id，不传则自动按默认服务商处理请求
     * transactionMonth	是	String	月份（格式:yyyyMM）
     *
     * @param serviceId
     * @param transactionMonth
     * @return
     */
    public static String queryMonthSum(String serviceId,String transactionMonth) {
        HashMap<String, Object> map = new HashMap<>();
        map.put("serviceId",serviceId);
        map.put("transactionMonth",transactionMonth);
        String url = GongmallConfig.MERCHANT_TAX_QUERYMONTHSUM;
        return sendPostRequest(url, map);
    }

    /**
     * 查询商户单人单月税费明细
     * serviceId	    否	String	服务主体id，不传则自动按默认服务商处理请求
     * transactionMonth	是	String	月份（格式:yyyyMM）
     * offset	        否	Integer	偏移量，默认从 0 开始
     * limit	        否	Integer	返回条数，最大为 1000（默认值为100）
     *
     * @param map
     * @return
     */
    public static String queryMonth(Map<String, Object> map) {
        String url = GongmallConfig.MERCHANT_TAX_QUERYMONTH;
        return sendPostRequest(url, map);
    }

    /**
     * 商户充值相关信息查询
     *
     * @return
     */
    public static String rechargeInfo() {
        String url = GongmallConfig.MERCHANT_ACCOUNT_RECHARGEINFO;
        return sendPostRequest(url, new HashMap<>());
    }

    /**
     * 查询其他户账户信息
     * @return
     */
    public static String merchantIncomeAccountInfo() {
        String url = GongmallConfig.MERCHANT_ACCOUNT_MERCHANTINCOMEACCOUNTINFO;
        return sendPostRequest(url, new HashMap<>());
    }


}
