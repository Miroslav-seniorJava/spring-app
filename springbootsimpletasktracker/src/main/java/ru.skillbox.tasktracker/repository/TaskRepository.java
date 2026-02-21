package com.example.springbootsimpletasktracker.repository;

import com.example.springbootsimpletasktracker.model.Task;
import org.springframework.data.mongodb.repository.ReactiveMongoRepository;

public interface TaskRepository extends ReactiveMongoRepository<Task, String> {
}