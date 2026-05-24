package com.example.newspaper.controller;

import com.example.newspaper.service.CacheServiceClient;
import com.example.newspaper.service.NewsService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/admin")
public class AdminController {

    private final NewsService newsService;
    private final CacheServiceClient cacheServiceClient;

    public AdminController(NewsService newsService, CacheServiceClient cacheServiceClient) {
        this.newsService = newsService;
        this.cacheServiceClient = cacheServiceClient;
    }

    @GetMapping("/login")
    public String loginPage() {
        return "admin/login";
    }

    @GetMapping("/dashboard")
    public String dashboard(Model model) {
        model.addAttribute("newsList", newsService.getAllNews());
        model.addAttribute("categories", newsService.getAllCategories());
        return "admin/dashboard";
    }

    @PostMapping("/news/add")
    public String addNews(@RequestParam String title,
                          @RequestParam String content,
                          @RequestParam Long categoryId,
                          RedirectAttributes redirectAttributes) {
        newsService.saveNews(title, content, categoryId);
        redirectAttributes.addFlashAttribute("message", "News added successfully!");
        return "redirect:/admin/dashboard";
    }

    @PostMapping("/news/delete/{id}")
    public String deleteNews(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        newsService.deleteNews(id);
        redirectAttributes.addFlashAttribute("message", "News deleted.");
        return "redirect:/admin/dashboard";
    }

    @PostMapping("/cache/rebuild")
    public String rebuildCache(RedirectAttributes redirectAttributes) {
        String result = cacheServiceClient.triggerCacheRebuild();
        redirectAttributes.addFlashAttribute("cacheMessage", result);
        return "redirect:/admin/dashboard";
    }
}
