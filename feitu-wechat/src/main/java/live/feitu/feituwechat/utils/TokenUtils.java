package live.feitu.feituwechat.utils;

import live.feitu.feituwechat.config.WechatConfig;
import live.feitu.feituwechat.vo.AccessTokenResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

import java.util.Map;
import java.util.concurrent.TimeUnit;

@Component
public class TokenUtils {
//    @Autowired
//    private StringRedisTemplate stringRedisTemplate;
//    @Autowired
//    private RestTemplate restTemplate;
//
//
//    public String getAccessToken(String code) {
//        String accessToken = stringRedisTemplate.opsForValue().get("accessToken");
//        if (null == accessToken) {
//            String url = String.format(WechatConfig.GET_ACCESS_TOKEN_URL, code);
//            ResponseEntity<AccessTokenResponse> response = restTemplate.getForEntity(url, AccessTokenResponse.class);
//            accessToken = response.getBody().getAccess_token();
//            stringRedisTemplate.opsForValue().set("accessToken", accessToken, 6900, TimeUnit.SECONDS);
//        }
//        return accessToken;
//    }


}