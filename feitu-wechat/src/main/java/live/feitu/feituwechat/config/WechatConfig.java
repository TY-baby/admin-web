package live.feitu.feituwechat.config;

import org.springframework.context.annotation.Configuration;

public class WechatConfig {
    public static final String APP_ID = "wxc474eb2487535aa5";
    public static final String MCH_ID = "1658014886";
    public static final String REDIRECT_URI = "http://pay.mfeitu.live/api/wechat/app";
    public static final String SCOPE = "snsapi_base";
    public static final String SECRET = "50036af0e5b8fe80e0c163defac80f2e";
    public static final String LOGIN_URL = "https://open.weixin.qq.com/connect/oauth2/authorize?appid=" + APP_ID + "&redirect_uri=" + REDIRECT_URI + "&response_type=code&scope=" + SCOPE + "&state=STATE#wechat_redirect";
    //获取AccessToken
    public static final String GET_ACCESS_TOKEN_URL = "https://api.weixin.qq.com/cgi-bin/token?grant_type=client_credential&appid=" + APP_ID + "&secret=" + SECRET;
    //获取用户详细信息用AccessToken
    public static final String GET_USER_INFO_ACCESS_TOKEN_URL = "https://api.weixin.qq.com/sns/oauth2/access_token?appid=" + APP_ID + "&secret=" + SECRET + "&code=%s&grant_type=authorization_code";
    //获取用户详细信息
    public static final String GET_USER_INFO_URL = "https://qyapi.weixin.qq.com/cgi-bin/autha/getuserinfo?access_token=%s&code=%s";
    //微信jsapi下单
    public static final String WECHAT_JSAPI_PAY_URL = "https://api.mch.weixin.qq.com/v3/pay/transactions/jsapi";
    //微信支付查单
    public static final String WECHAT_PAY_QUERY_URL = "https://api.mch.weixin.qq.com/v3/pay/transactions/id/{}?mchid={}";
    //PREPAY_ID
    public static final String PREPAY_ID="prepay_id={}";
    //签名方式
    public static final String SIGN_TYPE= "RSA";
    //请求头HTTP_HEADER_ACCEPT
    public static final String HTTP_HEADER_ACCEPT="Accept";
    //请求头HTTP_HEADER_ACCEPT_VAL
    public static final String HTTP_HEADER_ACCEPT_VAL="application/json";
    //请求头
    public static final String HTTP_OTHER_PREPAY_ID="prepay_id";
    public static final String NOTIFY_URL="https://pay.mfeitu.live/api/wechat/notify";
    public static final String SERIAL_NO="65B89CCA8201DB88EDCF1FAED57E4129C394505D";
    public static final String API_V3_KEY="2cHSIHwKvZr30CD1t9njhiTCpt9pD6yY";
}
