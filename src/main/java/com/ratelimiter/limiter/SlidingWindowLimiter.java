package com.ratelimiter.limiter;

import com.ratelimiter.ratelimit.RateLimiter;
import lombok.RequiredArgsConstructor;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.stereotype.Service;

import java.time.Duration;

@Service
@RequiredArgsConstructor
public class SlidingWindowLimiter implements RateLimiter {

    private final StringRedisTemplate redisTemplate;

    private static final int LIMIT = 10;
    private static final long WINDOW_SIZE = 60000; // 60 seconds

    @Override
    public boolean allowRequest(String key) {
        System.out.println("🔥 SlidingWindowLimiter called for key: " + key);

        long now = System.currentTimeMillis();
        long windowStart = now - WINDOW_SIZE;

        var zset = redisTemplate.opsForZSet();

        // remove expired timestamps
        zset.removeRangeByScore(key, 0, windowStart);

        Long count = zset.zCard(key);

        if (count != null && count >= LIMIT) {
            return false;
        }

        // add new request timestamp
        zset.add(key, String.valueOf(now), now);

        redisTemplate.expire(key, Duration.ofMinutes(1));

        return true;
    }
}
