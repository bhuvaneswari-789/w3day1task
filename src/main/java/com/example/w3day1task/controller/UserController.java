package com.example.w3day1task.controller;

import com.example.w3day1task.model.User;
import com.example.w3day1task.service.UserService;
import jakarta.validation.Valid;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/users")
public class UserController {

    private static final Logger logger = LogManager.getLogger(UserController.class);

    @Autowired
    private UserService userService;

    /**
     * Create a new user with validated input.
     */
    @PostMapping
    public ResponseEntity<User> createUser(@Valid @RequestBody User user) {
        logger.info("Received request to create user: {}", user);
        User createdUser = userService.createUser(user);
        logger.info("User created successfully with ID: {}", createdUser.getUserId());
        return new ResponseEntity<>(createdUser, HttpStatus.CREATED);
    }

    /**
     * Retrieve all users from the database.
     */
    @GetMapping
    public ResponseEntity<List<User>> getAllUsers() {
        logger.info("Received request to fetch all users");
        List<User> users = userService.getAllUsers();
        logger.info("Fetched {} users from database", users.size());
        return new ResponseEntity<>(users, HttpStatus.OK);
    }

    /**
     * Search for a user by a specific field (email, phoneNumber, panNumber).
     */
    @GetMapping("/search")
    public ResponseEntity<User> getUserByField(@RequestParam String field, @RequestParam String value) {
        logger.info("Received request to search user by {} = {}", field, value);
        User user = userService.getUserByField(field, value);
        logger.info("User found: {}", user);
        return new ResponseEntity<>(user, HttpStatus.OK);
    }

    /**
     * Update an existing user by userId.
     */
    @PutMapping("/{userId}")
    public ResponseEntity<?> updateUser(@PathVariable Long userId, @RequestBody User updatedUser) {
        logger.info("Received request to update user with ID: {}", userId);
        User user = userService.updateUser(userId, updatedUser);
        if (user != null) {
            logger.info("User updated successfully: {}", user);
            return ResponseEntity.ok(user);
        } else {
            logger.warn("User not found with ID: {}", userId);
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body("User not found with ID = " + userId);
        }
    }

    /**
     * Delete a user by userId.
     */
    @DeleteMapping("/{userId}")
    public ResponseEntity<?> deleteUser(@PathVariable Long userId) {
        logger.info("Received request to delete user with ID: {}", userId);
        boolean deleted = userService.deleteUser(userId);
        if (deleted) {
            logger.info("User deleted successfully with ID: {}", userId);
            return ResponseEntity.ok("User deleted successfully with ID = " + userId);
        } else {
            logger.warn("User not found with ID: {}", userId);
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body("User not found with ID = " + userId);
        }
    }
}
