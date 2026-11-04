package com.feitu.common.utils.cache;

import com.alibaba.fastjson2.JSON;
import com.alibaba.fastjson2.JSONObject;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.CacheManager;
import org.springframework.context.annotation.Configuration;
import net.sf.ehcache.Cache;

import java.util.Arrays;
import java.util.List;
import java.util.Map;

/**
 * 缓存工具
 */
@Configuration
public class CacheUtils {

    @Autowired
    private CacheManager cacheManager;

    public void clears(String... value) {
        Arrays.stream(value).forEach(l -> cacheManager.getCache(l).clear());

    }

    public Object get(String value) {
        org.springframework.cache.Cache cache = cacheManager.getCache(value);
        Object date = null;
        Cache nativeCache = (Cache) cache.getNativeCache();
        List keys = nativeCache.getKeys();
        for (Object o : keys) {
            Object object = cache.get(o).get();
            Map<String, Object> map  = (Map<String, Object>) object;
            date= map.get("data");

        }
        return date;
    }
}
