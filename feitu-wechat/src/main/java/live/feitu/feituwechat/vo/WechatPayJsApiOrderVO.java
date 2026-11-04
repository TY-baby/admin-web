package live.feitu.feituwechat.vo;

import lombok.Data;

/**
 * @ClassName OperationJsApiOrderBO
 * @Description JS_API下单
 */
@Data
public class WechatPayJsApiOrderVO {

    private String mchid;

    private String out_trade_no;

    private String appid;

    private String description;

    private String attach;

    private String notify_url;

    private WechatPayJsApiAmountVO amount;

    private WechatPayPayerVO payer;

}
