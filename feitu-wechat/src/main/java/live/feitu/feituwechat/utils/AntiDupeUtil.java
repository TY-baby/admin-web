package live.feitu.feituwechat.utils;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.data.redis.core.ValueOperations;
import org.springframework.stereotype.Component;

import java.util.concurrent.TimeUnit;

@Component
public class AntiDupeUtil {
    @Autowired
    private RedisTemplate<String, String> redisTemplate;
    /**
     * 重复提交检测
     * @param service 服务名
     * @param id id
     * @param time 多少秒内不可再次提交
     * @return
     */
    public boolean antiDupe(String service ,String id,Integer time){
        ValueOperations<String, String> ops = redisTemplate.opsForValue();
        boolean isSet = ops.setIfAbsent(service +":"+ id, "1", time, TimeUnit.SECONDS);
        if (!isSet) {
            return false;
        }
        return true;
    }
}
