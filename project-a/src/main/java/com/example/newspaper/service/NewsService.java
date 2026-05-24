package com.example.newspaper.service;

import com.example.newspaper.entity.Category;
import com.example.newspaper.entity.News;
import com.example.newspaper.repository.CategoryRepository;
import com.example.newspaper.repository.NewsRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class NewsService {

    private final NewsRepository newsRepository;
    private final CategoryRepository categoryRepository;

    public NewsService(NewsRepository newsRepository, CategoryRepository categoryRepository) {
        this.newsRepository = newsRepository;
        this.categoryRepository = categoryRepository;
    }

    public List<News> getAllNews() {
        return newsRepository.findAllByOrderByCreatedAtDesc();
    }

    public List<Category> getAllCategories() {
        return categoryRepository.findAll();
    }

    public void saveNews(String title, String content, Long categoryId) {
        News news = new News();
        news.setTitle(title);
        news.setContent(content);
        categoryRepository.findById(categoryId).ifPresent(news::setCategory);
        newsRepository.save(news);
    }

    public void deleteNews(Long id) {
        newsRepository.deleteById(id);
    }
}
