package com.example.springbootsimpletasktracker.repository;

import com.example.springbootsimpletasktracker.model.User;
import org.springframework.data.mongodb.repository.ReactiveMongoRepository;

public interface UserRepository extends ReactiveMongoRepository<User, String> {
}