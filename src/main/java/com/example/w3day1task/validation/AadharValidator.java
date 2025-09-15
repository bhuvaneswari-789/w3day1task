package com.example.w3day1task.validation;

import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class AadharValidator implements ConstraintValidator<ValidAadhar, String> {

    private static final Logger logger = LogManager.getLogger(AadharValidator.class);

    @Value("${validation.aadhar.pattern}")
    private String aadharPattern;

    @Override
    public boolean isValid(String value, ConstraintValidatorContext context) {
        boolean isValid = value != null && value.matches(aadharPattern);
        logger.info("Validating Aadhar number '{}': {}", value, isValid ? "VALID" : "INVALID");
        return isValid;
    }
}
