package com.example.springbootsimpletasktracker.web.controller;

import com.example.springbootsimpletasktracker.model.User;
import com.example.springbootsimpletasktracker.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.*;

@RestController
@RequestMapping("/users")
@RequiredArgsConstructor
public class UserController {

    private final UserService service;

    @GetMapping
    public Flux<User> getAll() {
        return service.getAll();
    }

    @GetMapping("/{id}")
    public Mono<User> getById(@PathVariable String id) {
        return service.getById(id);
    }

    @PostMapping
    public Mono<User> create(@RequestBody User user) {
        return service.create(user);
    }

    @PutMapping("/{id}")
    public Mono<User> update(@PathVariable String id, @RequestBody User user) {
        return service.update(id, user);
    }

    @DeleteMapping("/{id}")
    public Mono<Void> delete(@PathVariable String id) {
        return service.delete(id);
    }
}