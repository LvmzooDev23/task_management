package com.example.task_management.services;

import com.example.task_management.entities.User;
import org.springframework.stereotype.Service;

import java.util.List;


public interface UserService {
    User create(User user);
    List<User> getAll();
    User getById(Long id);
    User update(Long id, User user);
    void delete(Long id);
}
