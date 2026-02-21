package com.example.springbootsimpletasktracker.service;

import com.example.springbootsimpletasktracker.model.Task;
import com.example.springbootsimpletasktracker.model.User;
import com.example.springbootsimpletasktracker.repository.TaskRepository;
import com.example.springbootsimpletasktracker.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import reactor.core.publisher.*;

import java.time.Instant;
import java.util.HashSet;

@Service
@RequiredArgsConstructor
public class TaskService {

    private final TaskRepository taskRepository;
    private final UserRepository userRepository;

    private Mono<Task> enrich(Task task) {

        Mono<User> author = userRepository.findById(task.getAuthorId());
        Mono<User> assignee = userRepository.findById(task.getAssigneeId());

        Flux<User> observers = userRepository.findAllById(task.getObserverIds());

        return Mono.zip(author, assignee, observers.collectList())
                .map(tuple -> {
                    task.setAuthor(tuple.getT1());
                    task.setAssignee(tuple.getT2());
                    task.setObservers(new HashSet<>(tuple.getT3()));
                    return task;
                });
    }

    public Flux<Task> getAll() {
        return taskRepository.findAll()
                .flatMap(this::enrich);
    }

    public Mono<Task> getById(String id) {
        return taskRepository.findById(id)
                .flatMap(this::enrich);
    }

    public Mono<Task> create(Task task) {
        task.setCreatedAt(Instant.now());
        task.setUpdatedAt(Instant.now());
        return taskRepository.save(task);
    }

    public Mono<Task> update(String id, Task task) {
        return taskRepository.findById(id)
                .flatMap(existing -> {
                    existing.setName(task.getName());
                    existing.setDescription(task.getDescription());
                    existing.setStatus(task.getStatus());
                    existing.setAssigneeId(task.getAssigneeId());
                    existing.setUpdatedAt(Instant.now());
                    return taskRepository.save(existing);
                });
    }

    public Mono<Task> addObserver(String taskId, String userId) {
        return taskRepository.findById(taskId)
                .flatMap(task -> {
                    task.getObserverIds().add(userId);
                    return taskRepository.save(task);
                });
    }

    public Mono<Void> delete(String id) {
        return taskRepository.deleteById(id);
    }
}