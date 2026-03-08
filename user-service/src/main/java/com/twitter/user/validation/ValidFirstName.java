package com.twitter.user.validation;

import jakarta.validation.Constraint;
import jakarta.validation.Payload;

import java.lang.annotation.*;

@Documented
@Constraint(validatedBy = FirstNameValidator.class)
@Target({ElementType.FIELD})
@Retention(RetentionPolicy.RUNTIME)
public @interface ValidFirstName {

    String message() default "Please provide a valid firstName";
    Class<?>[] groups() default {};
    Class<? extends Payload>[] payload() default {};
}
