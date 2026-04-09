package com.skilltrack.controller;

import com.skilltrack.model.User;
import com.skilltrack.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/auth")
@CrossOrigin
public class AuthController {

    @Autowired
    private UserRepository userRepository;

    @PostMapping("/register")
    public User register(@RequestBody User user) {
        return userRepository.save(user);
    }

    @PostMapping("/login")
    public User login(@RequestBody User loginUser) {

        List<User> users = userRepository
                .findByEmailAndPassword(
                        loginUser.getEmail(),
                        loginUser.getPassword()
                );

        if(users.isEmpty()){
            throw new RuntimeException("Invalid Credentials");
        }

        return users.get(0);
    }
}
