package com.wunna.product.controller;


import com.wunna.product.service.ExternalApiService;
import com.wunna.product.service.ProductServiceImpl;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/external")

public class ExternalApiController {
    private static final Logger log = LoggerFactory.getLogger(ExternalApiController.class);

    private final ExternalApiService externalApiService;


    public ExternalApiController(ExternalApiService externalApiService) {
        this.externalApiService = externalApiService;
    }


    @GetMapping("/user/{userId}")
    public ResponseEntity<Map<String, Object>> getExternalUserData(@PathVariable String userId) {
        log.info("GET /api/external/user/{} - Request received", userId);

        Map<String, Object> result = new HashMap<>();

        // First API call - Get user data
        Map<String, Object> userData = externalApiService.fetchExternalData(userId);
        result.put("userData", userData);

        // Second API call - Get user posts
        List<Map<String, Object>> userPosts = externalApiService.fetchUserPosts(userId);
        result.put("userPosts", userPosts);

        log.info("GET /api/external/user/{} - Response: {}", userId, result);
        return ResponseEntity.ok(result);
    }

}