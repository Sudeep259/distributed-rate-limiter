package com.ratelimiter.service;

import com.ratelimiter.limiter.SlidingWindowLimiter;   
import lombok.RequiredArgsConstructor;                 
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class RateLimiterService {

    private final SlidingWindowLimiter limiter;

    public boolean isAllowed(String userId) {
        return limiter.allowRequest("rate:" + userId);
    }
}
