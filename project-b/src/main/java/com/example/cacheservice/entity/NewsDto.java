package com.example.cacheservice.entity;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter @Setter @NoArgsConstructor @AllArgsConstructor
public class NewsDto {
    private Long id;
    private String title;
    private String content;
    private String categoryName;
    private String createdAt;
}
