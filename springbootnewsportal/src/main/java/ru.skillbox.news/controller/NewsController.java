package com.example.springbootnewsportal.controller;

import com.example.springbootnewsportal.model.News;
import com.example.springbootnewsportal.service.NewsService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/news")
@RequiredArgsConstructor
public class NewsController {

    private final NewsService newsService;

    @PostMapping
    public News create(@RequestBody News news) {
        return newsService.create(news);
    }

    @GetMapping
    public List<News> getAll() {
        return newsService.getAll();
    }

    @GetMapping("/{id}")
    public News get(@PathVariable Long id) {
        return newsService.getById(id);
    }

    @PutMapping("/{id}")
    public News update(@PathVariable Long id, @RequestBody News news) {
        return newsService.update(id, news);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        newsService.delete(id);
    }
}