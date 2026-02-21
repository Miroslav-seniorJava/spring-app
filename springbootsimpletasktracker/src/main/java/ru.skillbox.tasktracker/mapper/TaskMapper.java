package com.example.springbootsimpletasktracker.mapper;

import com.example.springbootsimpletasktracker.model.Task;
import com.example.springbootsimpletasktracker.web.model.request.UpsertTaskRequest;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface TaskMapper {

    Task toEntity(UpsertTaskRequest request);
}