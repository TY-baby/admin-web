package live.feitu.feituwechat.vo;


import lombok.Data;

import java.lang.reflect.Field;
import java.util.HashMap;
import java.util.Map;

/**
 * @ClassName WechatPayJsApiPreVO
 * @Description JsApi与支付响应信息，唤起前端支付信息
 */
@Data
public class WechatPayJsApiPreVO {

    private String wechatAppId;

    private String wechatTimeStamp;

    private String wechatNonceStr;

    private String wechatPackage;

    private String wechatSignType;

    private String wechatPaySign;
    public static Map<String, Object> convertObjectToMap(Object obj) throws IllegalAccessException {
        Map<String, Object> map = new HashMap<>();
        Class<?> clazz = obj.getClass();
        for (Field field : clazz.getDeclaredFields()) {
            field.setAccessible(true);
            map.put(field.getName(), field.get(obj));
        }
        return map;
    }
}
