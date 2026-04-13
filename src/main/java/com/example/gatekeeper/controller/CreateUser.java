package com.example.gatekeeper.controller;

import com.example.gatekeeper.models.Users;
import com.example.gatekeeper.service.ApiKeyService;
import com.example.gatekeeper.service.UserService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/createuser")
public class CreateUser {
    private final UserService userService;
    public CreateUser(UserService userService){
        this.userService = userService;
    }
    @PostMapping
    public String createUser(Users user){
        return userService.saveUser(user);
    }

}
