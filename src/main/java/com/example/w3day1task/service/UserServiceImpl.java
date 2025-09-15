package com.example.w3day1task.service;

import com.example.w3day1task.exception.UserNotFoundException;
import com.example.w3day1task.model.User;
import com.example.w3day1task.repository.UserRepository;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Service
public class UserServiceImpl implements UserService {

    private static final Logger logger = LogManager.getLogger(UserServiceImpl.class);

    @Autowired
    private UserRepository repo;

    @Override
    public User createUser(User user) {
        logger.info("Creating user: {}", user);
        User savedUser = repo.save(user);
        logger.info("User created with ID: {}", savedUser.getUserId());
        return savedUser;
    }

    @Override
    public List<User> getAllUsers() {
        logger.info("Fetching all users");
        List<User> users = repo.findAll();
        logger.info("Total users fetched: {}", users.size());
        return users;
    }

    @Override
    public User getUserByField(String field, String value) {
        logger.info("Searching user by {} = {}", field, value);

        return repo.findAll().stream()
            .filter(user -> {
                try {
                    return switch (field.toLowerCase()) {
                        case "userid" -> String.valueOf(user.getUserId()).equals(value);
                        case "username" -> user.getUsername().equalsIgnoreCase(value);
                        case "email" -> user.getEmail().equalsIgnoreCase(value);
                        case "phonenumber" -> user.getPhoneNumber().equals(value);
                        case "dob" -> user.getDob().equals(LocalDate.parse(value));
                        case "aadharnumber" -> user.getAadharNumber().equals(value);
                        case "pannumber" -> user.getPanNumber().equalsIgnoreCase(value);
                        default -> false;
                    };
                } catch (Exception e) {
                    logger.error("Error comparing field '{}' with value '{}': {}", field, value, e.getMessage());
                    return false;
                }
            })
            .findFirst()
            .orElseThrow(() -> {
                logger.warn("No user found for {} = {}", field, value);
                return new UserNotFoundException("User not found for " + field + " = " + value);
            });
    }

    @Override
    public User updateUser(Long userId, User updatedUser) {
        logger.info("Attempting to update user with ID: {}", userId);
        Optional<User> optionalUser = repo.findById(userId);
        if (optionalUser.isPresent()) {
            User existingUser = optionalUser.get();
            existingUser.setUsername(updatedUser.getUsername());
            existingUser.setEmail(updatedUser.getEmail());
            existingUser.setPhoneNumber(updatedUser.getPhoneNumber());
            existingUser.setDob(updatedUser.getDob());
            existingUser.setAadharNumber(updatedUser.getAadharNumber());
            existingUser.setPanNumber(updatedUser.getPanNumber());
            User savedUser = repo.save(existingUser);
            logger.info("User updated: {}", savedUser);
            return savedUser;
        } else {
            logger.warn("User not found with ID: {}", userId);
            return null;
        }
    }

    @Override
    public boolean deleteUser(Long userId) {
        logger.info("Attempting to delete user with ID: {}", userId);
        if (repo.existsById(userId)) {
            repo.deleteById(userId);
            logger.info("User deleted with ID: {}", userId);
            return true;
        } else {
            logger.warn("User not found with ID: {}", userId);
            return false;
        }
    }
}
