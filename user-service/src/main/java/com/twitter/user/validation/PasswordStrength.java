package com.twitter.user.validation;

import jakarta.validation.Constraint;
import jakarta.validation.Payload;

import java.lang.annotation.*;

@Documented
@Constraint(validatedBy = PasswordStrengthValidator.class)
@Target({ElementType.FIELD})
@Retention(RetentionPolicy.RUNTIME)
public @interface PasswordStrength {

    String message() default "Please provide a valid password";
    Class<?>[] groups() default {};
    Class<? extends Payload>[] payload() default {};
}
