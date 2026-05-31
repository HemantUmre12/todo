package com.hemant.todoapi.controler;

import com.hemant.todoapi.dto.ResponseDto;
import com.hemant.todoapi.model.User;
import com.hemant.todoapi.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/users")
public class UserController {
    @Autowired
    UserService userService;

    @PostMapping
    public ResponseDto createUser(@RequestBody User user) {
        return userService.createUser(user);
    }
}
