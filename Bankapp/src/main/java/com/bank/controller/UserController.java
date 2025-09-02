package com.bank.controller;

import com.bank.Bankapp.entity.User;
import com.bank.service.UserService;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/users")
public class UserController {

    private static final Logger logger = LoggerFactory.getLogger(UserController.class);
    @Autowired
    private UserService userService;

    // Get all users
    @GetMapping
    public List<User> getAllUsers() {
        logger.info("API called: Fetching all users");
        return userService.getAll();
    }

    // Get user by ID
    @GetMapping("/{id}")
    public User getUserById(@PathVariable String id) {
        logger.info("API called: Fetching user by id: {}", id);
        return userService.getById(id);
    }

    // Save new user
    @PostMapping
    public User saveUser(@RequestBody User user) {
        logger.info("API called: Saving user: {}", user);
        return userService.save(user);
    }

    // Delete user by ID
    @DeleteMapping("/{id}")
    public void deleteUser(@PathVariable String id) {
        logger.info("API called: Deleting user by id: {}", id);
        userService.delete(id);
    }
}