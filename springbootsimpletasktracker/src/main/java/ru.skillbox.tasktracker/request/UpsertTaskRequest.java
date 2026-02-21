package com.example.springbootsimpletasktracker.web.model.request;

import com.example.springbootsimpletasktracker.model.TaskStatus;
import lombok.Data;

import java.util.List;

@Data
public class UpsertTaskRequest {

    private String name;
    private String description;
    private TaskStatus status;
    private String authorId;
    private String assigneeId;
    private List<String> observerIds;
}