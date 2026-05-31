package com.hemant.todoapi.service;

import com.hemant.todoapi.dao.UserRepository;
import com.hemant.todoapi.dto.ResponseDto;
import com.hemant.todoapi.model.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class UserService {
    @Autowired
    UserRepository userRepository;

    public ResponseDto createUser(User user) {
        try {
            User createdUser = userRepository.save(user);
            return ResponseDto.builder()
                    .success(true)
                    .message("User created successfully")
                    .data(createdUser)
                    .build();
        } catch (Exception e) {
            return ResponseDto.builder()
                    .success(false)
                    .message("Error created user: " + e.getMessage())
                    .build();
        }
    }
}
