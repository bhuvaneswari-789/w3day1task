package com.example.w3day1task.validation;

import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class PanValidator implements ConstraintValidator<ValidPan, String> {

    private static final Logger logger = LogManager.getLogger(PanValidator.class);

    @Value("${validation.pan.pattern}")
    private String panPattern;

    @Override
    public boolean isValid(String value, ConstraintValidatorContext context) {
        boolean isValid = value != null && value.matches(panPattern);
        logger.info("Validating PAN number '{}': {}", value, isValid ? "VALID" : "INVALID");
        return isValid;
    }
}
