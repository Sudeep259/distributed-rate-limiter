package com.ratelimiter.limiter;

import com.ratelimiter.ratelimit.RateLimiter;
import org.springframework.stereotype.Service;

import java.util.Queue;
import java.util.concurrent.ConcurrentLinkedQueue;

@Service
public class LeakyBucketLimiter implements RateLimiter {

    private final Queue<Long> queue = new ConcurrentLinkedQueue<>();
    private final int capacity = 10;

    @Override
    public boolean allowRequest(String key) {

        if (queue.size() >= capacity) {
            return false;
        }

        queue.add(System.currentTimeMillis());
        return true;
    }
}
