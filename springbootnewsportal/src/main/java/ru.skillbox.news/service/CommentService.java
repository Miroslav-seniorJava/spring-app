package com.example.springbootnewsportal.service;

import com.example.springbootnewsportal.model.Comment;
import com.example.springbootnewsportal.model.News;
import com.example.springbootnewsportal.model.Role;
import com.example.springbootnewsportal.model.User;
import com.example.springbootnewsportal.repository.CommentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CommentService {

    private final CommentRepository commentRepository;
    private final UserService userService;
    private final NewsService newsService;

    public Comment create(Long newsId, Comment comment) {
        User current = userService.getCurrentUser();
        News news = newsService.getById(newsId);

        comment.setAuthor(current);
        comment.setNews(news);

        return commentRepository.save(comment);
    }

    public List<Comment> getAll() {
        return commentRepository.findAll();
    }

    public Comment update(Long id, Comment updated) {
        Comment comment = commentRepository.findById(id).orElseThrow();
        User current = userService.getCurrentUser();

        boolean isAdmin = current.getRoles().contains(Role.ROLE_ADMIN);
        boolean isModerator = current.getRoles().contains(Role.ROLE_MODERATOR);

        if (!comment.getAuthor().getId().equals(current.getId()) && !isAdmin && !isModerator) {
            throw new RuntimeException("Нет доступа");
        }

        comment.setText(updated.getText());
        return commentRepository.save(comment);
    }

    public void delete(Long id) {
        Comment comment = commentRepository.findById(id).orElseThrow();
        User current = userService.getCurrentUser();

        boolean isAdmin = current.getRoles().contains(Role.ROLE_ADMIN);
        boolean isModerator = current.getRoles().contains(Role.ROLE_MODERATOR);

        if (!comment.getAuthor().getId().equals(current.getId()) && !isAdmin && !isModerator) {
            throw new RuntimeException("Нет доступа");
        }

        commentRepository.delete(comment);
    }
}