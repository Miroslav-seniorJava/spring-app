package com.example.springbootsimpletasktracker.web.controller;

import com.example.springbootsimpletasktracker.model.Task;
import com.example.springbootsimpletasktracker.service.TaskService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.*;

@RestController
@RequestMapping("/tasks")
@RequiredArgsConstructor
public class TaskController {

    private final TaskService service;

    @GetMapping
    public Flux<Task> getAll() {
        return service.getAll();
    }

    @GetMapping("/{id}")
    public Mono<Task> getById(@PathVariable String id) {
        return service.getById(id);
    }

    @PostMapping
    public Mono<Task> create(@RequestBody Task task) {
        return service.create(task);
    }

    @PutMapping("/{id}")
    public Mono<Task> update(@PathVariable String id, @RequestBody Task task) {
        return service.update(id, task);
    }

    @PostMapping("/{id}/observer/{userId}")
    public Mono<Task> addObserver(@PathVariable String id,
                                  @PathVariable String userId) {
        return service.addObserver(id, userId);
    }

    @DeleteMapping("/{id}")
    public Mono<Void> delete(@PathVariable String id) {
        return service.delete(id);
    }
}