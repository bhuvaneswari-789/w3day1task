package com.example.w3day1task.service;

import com.example.w3day1task.model.User;
import java.util.List;

public interface UserService {

    /**
     * Create a new user with validated input.
     */
    User createUser(User user);

    /**
     * Retrieve all users from the database.
     */
    List<User> getAllUsers();

    /**
     * Retrieve a user by any field name and value.
     * Supported fields: userId, username, email, phoneNumber, dob, aadharNumber, panNumber
     */
    User getUserByField(String field, String value);

    /**
     * Update an existing user by userId.
     */
    User updateUser(Long userId, User updatedUser);

    /**
     * Delete a user by userId.
     */
    boolean deleteUser(Long userId);
}
