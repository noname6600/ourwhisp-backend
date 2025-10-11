package com.ourwhisp.ourwhisp_backend.rest.redis;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Component;

import java.time.Duration;

@Component
public class BaseRedisHelper {

    @Autowired(required = false)
    private RedisTemplate<String, Object> redisTemplate;

    public boolean isReady() {
        return redisTemplate != null;
    }

    public void putHash(String key, String field, Object value, long ttlSeconds) {
        redisTemplate.opsForHash().put(key, field, value);
        redisTemplate.expire(key, Duration.ofSeconds(ttlSeconds));
    }

    public Object getHash(String key, String field) {
        return redisTemplate.opsForHash().get(key, field);
    }

    public void deleteHash(String key, String field) {
        redisTemplate.opsForHash().delete(key, field);
    }

    public void deleteKey(String key) {
        redisTemplate.delete(key);
    }

    public boolean hasKey(String key) {
        Boolean result = redisTemplate.hasKey(key);
        return result != null && result;
    }
}
