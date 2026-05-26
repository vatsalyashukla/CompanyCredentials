package com.epam.campus.selenium.driverLayer;

public enum ExecutionType {
    LOCAL,
    REMOTE;

    public static ExecutionType from(String value) {

        if (value == null || value.isBlank()) {
            throw new IllegalArgumentException("ExecutionType cannot be null or empty");
        }

        try {
            return ExecutionType.valueOf(value.trim().toUpperCase());
        } catch (IllegalArgumentException e) {
            throw new IllegalArgumentException(
                    "Invalid executionType: " + value + ". Supported values: LOCAL, REMOTE"
            );
        }
    }
}
