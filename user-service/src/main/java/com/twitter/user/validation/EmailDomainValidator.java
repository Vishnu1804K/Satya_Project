package com.twitter.user.validation;

import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

import java.util.Arrays;
import java.util.Set;
import java.util.stream.Collectors;

public class EmailDomainValidator implements ConstraintValidator<EmailDomain, String> {

    private Set<String> acceptedDomains;

    @Override
    public void initialize(EmailDomain annotation) {
        acceptedDomains = Arrays.stream(annotation.accepted()).map(String::toLowerCase).collect(Collectors.toSet());
    }

    @Override
    public boolean isValid(String value, ConstraintValidatorContext context) {
        if (value == null || value.isBlank()) {
            return false;
        }
        int at = value.lastIndexOf('@');
        if (at <= 0 || at == value.length() - 1) {
            return false;
        }
        String domainPart = value.substring(at + 1).toLowerCase();
        int lastDot = domainPart.lastIndexOf('.');
        if (lastDot <= 0 || lastDot == domainPart.length() - 1) {
            return false;
        }
        String tld = domainPart.substring(lastDot + 1);
        return acceptedDomains.contains(tld);
    }
}
