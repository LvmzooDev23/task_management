package com.example.task_management.controllers;

import com.example.task_management.entities.User;
import com.example.task_management.services.UserService;
import org.springframework.stereotype.Repository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("api/v1/users")
public class UserController {

    //Injection par constructeur
     private final UserService userService;

     public UserController(UserService userService)
     {
         this.userService = userService;
     }

     @PostMapping
     public User createUser(@RequestBody User user)
     {
         return userService.create(user);
     }
     @GetMapping
     public List<User> getAllUser()
     {
         return userService.getAll();
     }
     @GetMapping("/{id}")
     public User getUserById(@PathVariable Long id)
     {
         return userService.getById(id);
     }

     @PutMapping("/{id}")
     public User updateUser(@PathVariable Long id, @RequestBody User user)
     {
         return userService.update(id,user);
     }

     @DeleteMapping("/{id}")
     public void updateUser(@PathVariable Long id)
     {
         userService.delete(id);
     }

}
