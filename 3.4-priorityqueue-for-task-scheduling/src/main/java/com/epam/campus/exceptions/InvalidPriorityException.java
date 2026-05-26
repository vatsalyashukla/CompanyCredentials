package com.epam.campus.exceptions;

public class InvalidPriorityException extends Exception {
    public InvalidPriorityException() {
        super("priority cannot be less than 0");
    }
}
