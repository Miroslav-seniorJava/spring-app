package com.example.springbootnewsportal.controller;

import com.example.springbootnewsportal.model.Comment;
import com.example.springbootnewsportal.service.CommentService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/comments")
@RequiredArgsConstructor
public class CommentController {

    private final CommentService commentService;

    @PostMapping("/news/{newsId}")
    public Comment create(@PathVariable Long newsId, @RequestBody Comment comment) {
        return commentService.create(newsId, comment);
    }

    @GetMapping
    public List<Comment> getAll() {
        return commentService.getAll();
    }

    @PutMapping("/{id}")
    public Comment update(@PathVariable Long id, @RequestBody Comment comment) {
        return commentService.update(id, comment);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        commentService.delete(id);
    }
}