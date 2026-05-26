package com.epam.campus.selenium.driverLayer;

public enum BrowserType {
    CHROME,
    FIREFOX,
    INTERNET_EXPLORER,
    EDGE,
    OPERA;
    public static BrowserType from(String value) {
        if (value == null || value.isBlank()) {
            throw new IllegalArgumentException("BrowserType cannot be null or empty");
        }
        try {
            return BrowserType.valueOf(value.toUpperCase());
        } catch (Exception e) {
            throw new IllegalArgumentException("Invalid browser: " + value);
        }
    }
}
