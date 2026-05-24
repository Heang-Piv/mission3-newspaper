package com.example.newspaper.service;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

/**
 * Calls Project B (Central Cache Service) to trigger cache rebuild.
 * Simple HTTP POST - no complex messaging needed.
 */
@Service
public class CacheServiceClient {

    @Value("${cache.service.url}")
    private String cacheServiceUrl;

    private final RestTemplate restTemplate;

    public CacheServiceClient() {
        this.restTemplate = new RestTemplate();
    }

    /**
     * Ask Project B to rebuild the Redis cache from PostgreSQL.
     */
    public String triggerCacheRebuild() {
        try {
            String url = cacheServiceUrl + "/cache/rebuild";
            String response = restTemplate.postForObject(url, null, String.class);
            return response != null ? response : "Cache rebuild requested";
        } catch (Exception e) {
            return "Error contacting cache service: " + e.getMessage();
        }
    }
}
