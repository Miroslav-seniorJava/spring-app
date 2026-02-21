package com.example.springbootsimpletasktracker.service;

import com.example.springbootsimpletasktracker.model.User;
import com.example.springbootsimpletasktracker.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository repository;

    public Flux<User> getAll() {
        return repository.findAll();
    }

    public Mono<User> getById(String id) {
        return repository.findById(id);
    }

    public Mono<User> create(User user) {
        return repository.save(user);
    }

    public Mono<User> update(String id, User user) {
        return repository.findById(id)
                .flatMap(existing -> {
                    existing.setUsername(user.getUsername());
                    existing.setEmail(user.getEmail());
                    return repository.save(existing);
                });
    }

    public Mono<Void> delete(String id) {
        return repository.deleteById(id);
    }
}