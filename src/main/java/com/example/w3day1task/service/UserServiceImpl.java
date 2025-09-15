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
}
