package com.example.w3day1task.validation;

import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class PhoneValidator implements ConstraintValidator<ValidPhone, String> {

    private static final Logger logger = LogManager.getLogger(PhoneValidator.class);

    @Value("${validation.phone.pattern}")
    private String phonePattern;

    @Override
    public boolean isValid(String value, ConstraintValidatorContext context) {
        boolean isValid = value != null && value.matches(phonePattern);
        logger.info("Validating phone number '{}': {}", value, isValid ? "VALID" : "INVALID");
        return isValid;
    }
}
