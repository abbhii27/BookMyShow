package com.example.demo.service;

import com.example.demo.Repository.UserRepository;
import com.example.demo.model.User;

public class UserService {

    UserRepository userRepository;
    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public User addUser(User user) {
        return userRepository.save(user);
    }
}
