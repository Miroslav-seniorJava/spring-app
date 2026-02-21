package com.example.springbootsimpletasktracker.mapper;

import com.example.springbootsimpletasktracker.model.User;
import com.example.springbootsimpletasktracker.web.model.response.UserResponse;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface UserMapper {

    UserResponse toResponse(User user);
}