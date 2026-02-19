package com.ratelimiter.ratelimit;

/**
 * Core contract for all rate limiting algorithms.
 * Any limiter (Sliding Window, Token Bucket, Leaky Bucket)
 * must implement this interface.
 */
public interface RateLimiter {

    /**
     * Checks whether a request is allowed
     * for the given key (user / API / IP).
     *
     * @param key unique identifier (example: userId)
     * @return true if request allowed, false otherwise
     */
    boolean allowRequest(String key);
}
