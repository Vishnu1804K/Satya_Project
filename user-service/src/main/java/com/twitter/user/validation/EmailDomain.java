package com.twitter.user.validation;

import jakarta.validation.Constraint;
import jakarta.validation.Payload;

import java.lang.annotation.*;

@Documented
@Constraint(validatedBy = EmailDomainValidator.class)
@Target({ElementType.FIELD})
@Retention(RetentionPolicy.RUNTIME)
public @interface EmailDomain {

    String message() default "Please provide a valid email";
    Class<?>[] groups() default {};
    Class<? extends Payload>[] payload() default {};
    String[] accepted() default {"com", "org", "in"};
}
