package com.example.springbootnewsportal.aspect;

import com.example.springbootnewsportal.model.Role;
import com.example.springbootnewsportal.model.User;
import com.example.springbootnewsportal.service.UserService;
import lombok.RequiredArgsConstructor;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.*;
import org.springframework.stereotype.Component;

@Component
@Aspect
@RequiredArgsConstructor
public class OwnerAspect {

    private final UserService userService;

    @Before("execution(* com.example.springbootnewsportal.service.UserService.update(..)) || " +
            "execution(* com.example.springbootnewsportal.service.UserService.delete(..))")
    public void checkUserAccess(JoinPoint joinPoint) {

        Long targetId = (Long) joinPoint.getArgs()[0];
        User current = userService.getCurrentUser();

        boolean isAdmin = current.getRoles().contains(Role.ROLE_ADMIN);
        boolean isModerator = current.getRoles().contains(Role.ROLE_MODERATOR);

        if (!isAdmin && !isModerator && !current.getId().equals(targetId)) {
            throw new RuntimeException("Нет доступа");
        }
    }
}