package com.epam.campus;

/**
 * Custom functional interface for email validation.
 */
@FunctionalInterface
public interface CustomEmailValidator {
    boolean validate(String email);
}