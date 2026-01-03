package com.keylent.space.store;

import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.stereotype.Component;

import java.time.Duration;
import java.time.Instant;
import java.time.temporal.ChronoUnit;

@Component
public class RedisMinuteBucketStore {

    private final StringRedisTemplate redisTemplate;

    public RedisMinuteBucketStore(StringRedisTemplate redisTemplate) {
        this.redisTemplate = redisTemplate;
    }

    public void record(String id) {
        String minuteKey = buildKey(Instant.now());

        redisTemplate.opsForSet().add(minuteKey, id);
        redisTemplate.expire(minuteKey, Duration.ofMinutes(2));
    }

    public Long count(Instant minute) {
        return redisTemplate.opsForSet().size(buildKey(minute));
    }

    private String buildKey(Instant instant) {
        return "minute:" + instant.truncatedTo(ChronoUnit.MINUTES);
    }
}
