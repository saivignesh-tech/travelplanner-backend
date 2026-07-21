package com.saivignesh.travelplanner.controller;

import com.saivignesh.travelplanner.model.User;
import com.saivignesh.travelplanner.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/api/users")
public class UserController {

    @Autowired
    private UserRepository userRepository;

    // Endpoint to register a new team member
    @PostMapping
    public User createUser(@RequestBody User user) {
        return userRepository.save(user);
    }

    // Endpoint to view everyone in the app
    @GetMapping
    public List<User> getAllUsers() {
        return userRepository.findAll();
    }
}