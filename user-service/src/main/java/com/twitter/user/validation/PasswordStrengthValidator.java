package com.twitter.user.validation;

import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

import java.util.regex.Pattern;

/**
 * At least one lowercase, one uppercase, one digit, one special character. Min 8, max 16.
 */
public class PasswordStrengthValidator implements ConstraintValidator<PasswordStrength, String> {

    private static final Pattern LOWER = Pattern.compile(".*[a-z].*");
    private static final Pattern UPPER = Pattern.compile(".*[A-Z].*");
    private static final Pattern DIGIT = Pattern.compile(".*\\d.*");
    private static final Pattern SPECIAL = Pattern.compile(".*[!@#$%^&*()_+\\-=\\[\\]{};':\"\\\\|,.<>/?].*");

    @Override
    public boolean isValid(String value, ConstraintValidatorContext context) {
        if (value == null) {
            return false;
        }
        if (value.length() < 8 || value.length() > 16) {
            return false;
        }
        return LOWER.matcher(value).matches()
                && UPPER.matcher(value).matches()
                && DIGIT.matcher(value).matches()
                && SPECIAL.matcher(value).matches();
    }
}
