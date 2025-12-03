package com.wunna.product.service;


import com.wunna.product.controller.ExternalApiController;
import lombok.RequiredArgsConstructor;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.List;
import java.util.Map;
import lombok.extern.slf4j.Slf4j;

@Service


public class ExternalApiService {

    private final RestTemplate restTemplate;
    private static final Logger log = LoggerFactory.getLogger(ExternalApiController.class);

    public ExternalApiService(RestTemplate restTemplate) {
        this.restTemplate = restTemplate;
    }

    // Fetch single user data
    public Map<String, Object> fetchExternalData(String userId) {
        log.info("Calling external API for user ID: {}", userId);

        String externalApiUrl = "https://jsonplaceholder.typicode.com/users/" + userId;

        try {
            Map<String, Object> response = restTemplate.getForObject(externalApiUrl, Map.class);
            log.info("External API response received: {}", response);
            return response;
        } catch (Exception e) {
            log.error("Error calling external API: ", e);
            throw new RuntimeException("Failed to fetch data from external API", e);
        }
    }

    // Fetch user posts
    public List<Map<String, Object>> fetchUserPosts(String userId) {
        log.info("Calling external API for user posts, user ID: {}", userId);

        String externalApiUrl = "https://jsonplaceholder.typicode.com/posts?userId=" + userId;

        try {
            // Properly map JSON array to List<Map<String, Object>>
            ResponseEntity<List<Map<String, Object>>> response = restTemplate.exchange(
                    externalApiUrl,
                    HttpMethod.GET,
                    null,
                    new ParameterizedTypeReference<List<Map<String, Object>>>() {}
            );

            log.info("External API posts response received, size: {}", response.getBody().size());
            return response.getBody();
        } catch (Exception e) {
            log.error("Error calling external API for posts: ", e);
            throw new RuntimeException("Failed to fetch posts from external API", e);
        }
    }
}
