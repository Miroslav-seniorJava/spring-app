package com.example.springbootsimpletasktracker.web.model.response;

import com.example.springbootsimpletasktracker.model.TaskStatus;
import lombok.Data;

import java.util.List;

@Data
public class TaskResponse {

    private String id;
    private String name;
    private String description;
    private TaskStatus status;

    private UserResponse author;
    private UserResponse assignee;
    private List<UserResponse> observers;
}