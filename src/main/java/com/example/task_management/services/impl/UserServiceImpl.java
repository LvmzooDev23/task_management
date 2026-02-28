package com.example.task_management.services.impl;

import com.example.task_management.entities.User;
import com.example.task_management.repositories.UserRepository;
import com.example.task_management.services.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {

    //Injection par annotation AutoWired [1]
    /*@Autowired
    UserRepository userRepository;*/

    //Injection par constructeur [2]
    /*UserRepository userRepository;
    public UserServiceImpl(UserRepository userRepository)
    {
        this.userRepository = userRepository;
    }*/

    //Injection par final [3]
    private final UserRepository userRepository;


    @Override
    public User create(User user) {
        if(userRepository.existsByEmail(user.getEmail()))
        {
            throw new RuntimeException("Email déjà existant");
        }
        return userRepository.save(user);
    }

    @Override
    public List<User> getAll() {

        return userRepository.findAll();
    }

    @Override
    public User getById(Long id) {

        return userRepository.findById(id).orElse(null);

    }

    @Override
    public User update(Long id, User user) {
        User existingUser = getById(id);
        if(existingUser != null)
        {
            existingUser.setEmail(user.getEmail());
            existingUser.setFirstName(user.getFirstName());
            existingUser.setLastName(user.getLastName());
            existingUser.setPhone(user.getPhone());
            userRepository.save(existingUser);
        }
        return existingUser;
    }

    @Override
    public void delete(Long id) {
        userRepository.deleteById(id);
    }

}
