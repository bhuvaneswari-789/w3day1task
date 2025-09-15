package com.example.w3day1task.repository;

import com.example.w3day1task.model.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User, Long> {
    // No need for individual findBy methods—handled dynamically in service
}
