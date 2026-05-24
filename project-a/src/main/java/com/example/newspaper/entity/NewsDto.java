package com.example.newspaper.entity;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

/**
 * Simple DTO used for JSON storage in Redis.
 * Keeps caching simple - no complex serialization needed.
 */
@Getter @Setter @NoArgsConstructor @AllArgsConstructor
public class NewsDto {
    private Long id;
    private String title;
    private String content;
    private String categoryName;
    private String createdAt;
}
