package com.example.gatekeeper.service;

import com.example.gatekeeper.models.Users;
import com.example.gatekeeper.repository.UserRepository;
import org.apache.catalina.User;
import org.springframework.stereotype.Service;

@Service
public class UserService {
    private final UserRepository userRepository;
    public UserService(UserRepository userRepository){
        this.userRepository=userRepository;
    }
    public String saveUser(Users user){
         userRepository.save(user);
         return "Saved";
    }
}
