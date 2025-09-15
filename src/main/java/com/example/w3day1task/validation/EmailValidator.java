package com.example.w3day1task.validation;

import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class EmailValidator implements ConstraintValidator<ValidEmail, String> {

    private static final Logger logger = LogManager.getLogger(EmailValidator.class);

    @Value("${validation.email.pattern}")
    private String emailPattern;

    @Override
    public boolean isValid(String value, ConstraintValidatorContext context) {
        boolean isValid = value != null && value.matches(emailPattern);
        logger.info("Validating email '{}': {}", value, isValid ? "VALID" : "INVALID");
        return isValid;
    }
}
