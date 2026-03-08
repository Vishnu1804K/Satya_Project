package com.twitter.user.validation;

import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

import java.util.Arrays;
import java.util.regex.Pattern;

/**
 * First name: only letters (English alphabet), at least one word, first letter of each word capitalized.
 */
public class FirstNameValidator implements ConstraintValidator<ValidFirstName, String> {

    private static final Pattern LETTERS_ONLY = Pattern.compile("^[A-Za-z\\s]+$");
    private static final Pattern EACH_WORD_CAPITALIZED = Pattern.compile("^([A-Z][a-z]*)(\\s+[A-Z][a-z]*)*$");

    @Override
    public boolean isValid(String value, ConstraintValidatorContext context) {
        if (value == null || value.isBlank()) {
            return false;
        }
        String trimmed = value.trim();
        if (trimmed.isEmpty()) {
            return false;
        }
        if (!LETTERS_ONLY.matcher(trimmed).matches()) {
            return false;
        }
        String normalized = Arrays.stream(trimmed.split("\\s+"))
                .filter(s -> !s.isEmpty())
                .map(word -> word.substring(0, 1).toUpperCase() + word.substring(1).toLowerCase())
                .reduce((a, b) -> a + " " + b)
                .orElse("");
        return EACH_WORD_CAPITALIZED.matcher(normalized).matches();
    }
}
