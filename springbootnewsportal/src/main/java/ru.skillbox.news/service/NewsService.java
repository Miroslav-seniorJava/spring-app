package com.example.springbootnewsportal.service;

import com.example.springbootnewsportal.model.News;
import com.example.springbootnewsportal.model.Role;
import com.example.springbootnewsportal.model.User;
import com.example.springbootnewsportal.repository.NewsRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class NewsService {

    private final NewsRepository newsRepository;
    private final UserService userService;

    public News create(News news) {
        User current = userService.getCurrentUser();
        news.setAuthor(current);
        return newsRepository.save(news);
    }

    public List<News> getAll() {
        return newsRepository.findAll();
    }

    public News getById(Long id) {
        return newsRepository.findById(id).orElseThrow();
    }

    public News update(Long id, News updated) {
        News news = getById(id);
        User current = userService.getCurrentUser();

        boolean isAdmin = current.getRoles().contains(Role.ROLE_ADMIN);
        boolean isModerator = current.getRoles().contains(Role.ROLE_MODERATOR);

        if (!news.getAuthor().getId().equals(current.getId()) && !isAdmin && !isModerator) {
            throw new RuntimeException("Нет доступа");
        }

        news.setTitle(updated.getTitle());
        news.setContent(updated.getContent());
        return newsRepository.save(news);
    }

    public void delete(Long id) {
        News news = getById(id);
        User current = userService.getCurrentUser();

        boolean isAdmin = current.getRoles().contains(Role.ROLE_ADMIN);
        boolean isModerator = current.getRoles().contains(Role.ROLE_MODERATOR);

        if (!news.getAuthor().getId().equals(current.getId()) && !isAdmin && !isModerator) {
            throw new RuntimeException("Нет доступа");
        }

        newsRepository.delete(news);
    }
}