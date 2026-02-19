package com.ratelimiter.controller;

import com.ratelimiter.service.RateLimiterService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
@RequiredArgsConstructor
public class RateLimitController {

    private final RateLimiterService service;

    @GetMapping("/resource")
    public ResponseEntity<String> access(
            @RequestParam String userId) {

        if (!service.isAllowed(userId)) {
            return ResponseEntity
                    .status(429)
                    .body("Rate limit exceeded");
        }

        return ResponseEntity.ok("Request Allowed");
    }
}
