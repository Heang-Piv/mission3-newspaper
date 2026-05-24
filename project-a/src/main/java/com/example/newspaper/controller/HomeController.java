package com.example.newspaper.controller;

import com.example.newspaper.entity.NewsDto;
import com.example.newspaper.service.RedisNewsService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.List;

/**
 * Homepage - ONLY reads from Redis cache.
 * Never touches PostgreSQL directly.
 */
@Controller
public class HomeController {

    private final RedisNewsService redisNewsService;

    public HomeController(RedisNewsService redisNewsService) {
        this.redisNewsService = redisNewsService;
    }

    @GetMapping("/")
    public String homepage(Model model) {
        List<NewsDto> newsList = redisNewsService.getNewsFromCache();
        boolean cacheAvailable = redisNewsService.isCacheAvailable();

        model.addAttribute("newsList", newsList);
        model.addAttribute("cacheAvailable", cacheAvailable);
        model.addAttribute("newsCount", newsList.size());

        return "homepage";
    }
}
