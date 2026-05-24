package com.example.cacheservice.controller;

import com.example.cacheservice.service.CacheRebuildService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * REST controller for cache operations.
 * Called by Project A (Admin Panel) when admin clicks "Rebuild Cache".
 */
@RestController
@RequestMapping("/cache")
public class CacheController {

    private final CacheRebuildService cacheRebuildService;

    public CacheController(CacheRebuildService cacheRebuildService) {
        this.cacheRebuildService = cacheRebuildService;
    }

    /**
     * POST /cache/rebuild
     * Triggered by Admin Panel in Project A.
     * Reads PostgreSQL → writes to Redis.
     */
    @PostMapping("/rebuild")
    public String rebuild() {
        return cacheRebuildService.rebuildCache();
    }

    /**
     * GET /cache/status
     * Simple health check.
     */
    @GetMapping("/status")
    public String status() {
        return "Central Cache Service is running on port 8081";
    }
}
