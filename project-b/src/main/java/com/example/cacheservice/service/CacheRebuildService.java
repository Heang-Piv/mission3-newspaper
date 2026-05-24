package com.example.cacheservice.service;

import com.example.cacheservice.entity.News;
import com.example.cacheservice.entity.NewsDto;
import com.example.cacheservice.repository.NewsRepository;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

/**
 * Core logic: reads all news from PostgreSQL,
 * converts to DTO, serializes to JSON, and stores in Redis.
 */
@Service
public class CacheRebuildService {

    private static final String NEWS_CACHE_KEY = "news:all";

    private final NewsRepository newsRepository;
    private final StringRedisTemplate redisTemplate;
    private final ObjectMapper objectMapper;

    public CacheRebuildService(NewsRepository newsRepository,
                               StringRedisTemplate redisTemplate,
                               ObjectMapper objectMapper) {
        this.newsRepository = newsRepository;
        this.redisTemplate = redisTemplate;
        this.objectMapper = objectMapper;
    }

    /**
     * Main cache rebuild flow:
     * 1. Read all news from PostgreSQL
     * 2. Convert to DTO (simple plain objects)
     * 3. Serialize to JSON string
     * 4. Store in Redis under key "news:all"
     */
    public String rebuildCache() {
        try {
            // Step 1: Read from PostgreSQL
            List<News> newsList = newsRepository.findAllByOrderByCreatedAtDesc();

            // Step 2: Convert to DTO
            List<NewsDto> dtoList = newsList.stream()
                .map(this::toDto)
                .collect(Collectors.toList());

            // Step 3: Serialize to JSON
            String json = objectMapper.writeValueAsString(dtoList);

            // Step 4: Write to Redis
            redisTemplate.opsForValue().set(NEWS_CACHE_KEY, json);

            return "Cache rebuilt successfully. " + dtoList.size() + " articles stored in Redis.";

        } catch (Exception e) {
            return "Cache rebuild FAILED: " + e.getMessage();
        }
    }

    private NewsDto toDto(News news) {
        String categoryName = (news.getCategory() != null) ? news.getCategory().getName() : "Uncategorized";
        String createdAt = (news.getCreatedAt() != null) ? news.getCreatedAt().toString() : "";
        return new NewsDto(news.getId(), news.getTitle(), news.getContent(), categoryName, createdAt);
    }
}
