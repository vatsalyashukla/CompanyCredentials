package com.epam.campus.exceptions;

public class TaskNameEmptyException extends Exception {
    public TaskNameEmptyException() {
        super("Name cannot be empty");
    }
}
