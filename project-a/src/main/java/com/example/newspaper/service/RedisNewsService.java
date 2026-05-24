package com.example.newspaper.service;

import com.example.newspaper.entity.NewsDto;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.stereotype.Service;

import java.util.Collections;
import java.util.List;

/**
 * Project A only READS from Redis.
 * Writing is done by Project B (Central Cache Service).
 */
@Service
public class RedisNewsService {

    private static final String NEWS_CACHE_KEY = "news:all";

    private final StringRedisTemplate redisTemplate;
    private final ObjectMapper objectMapper;

    public RedisNewsService(StringRedisTemplate redisTemplate, ObjectMapper objectMapper) {
        this.redisTemplate = redisTemplate;
        this.objectMapper = objectMapper;
    }

    /**
     * Get news list from Redis cache.
     * Returns empty list if cache is empty (not yet built).
     */
    public List<NewsDto> getNewsFromCache() {
        String json = redisTemplate.opsForValue().get(NEWS_CACHE_KEY);

        if (json == null || json.isBlank()) {
            return Collections.emptyList();
        }

        try {
            return objectMapper.readValue(json, new TypeReference<List<NewsDto>>() {});
        } catch (Exception e) {
            System.err.println("Failed to parse news from Redis: " + e.getMessage());
            return Collections.emptyList();
        }
    }

    /**
     * Check if cache has data.
     */
    public boolean isCacheAvailable() {
        return Boolean.TRUE.equals(redisTemplate.hasKey(NEWS_CACHE_KEY));
    }
}
