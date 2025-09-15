package com.example.w3day1task.validation;

import jakarta.validation.Constraint;
import jakarta.validation.Payload;
import java.lang.annotation.*;

@Documented
@Constraint(validatedBy = AadharValidator.class)
@Target({ ElementType.FIELD })
@Retention(RetentionPolicy.RUNTIME)
public @interface ValidAadhar {
    String message() default "Invalid Aadhar number";
    Class<?>[] groups() default {};
    Class<? extends Payload>[] payload() default {};
}
