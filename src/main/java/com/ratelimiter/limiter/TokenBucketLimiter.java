package com.ratelimiter.limiter;

import com.ratelimiter.ratelimit.RateLimiter;
import org.springframework.stereotype.Service;

import java.util.concurrent.atomic.AtomicInteger;

@Service
public class TokenBucketLimiter implements RateLimiter {

    private final AtomicInteger tokens = new AtomicInteger(10);

    @Override
    public boolean allowRequest(String key) {

        if (tokens.get() > 0) {
            tokens.decrementAndGet();
            return true;
        }

        return false;
    }
}
