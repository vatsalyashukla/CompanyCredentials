package com.epam.campus;

import com.epam.campus.exceptions.InvalidPriorityException;
import com.epam.campus.exceptions.TaskNameEmptyException;

public class Task {
    private String name;
    private int priority;
    public Task(String name, int priority) throws TaskNameEmptyException, InvalidPriorityException {
        setName(name);
        setPriority(priority);
    }

    public String getName() {
        return name;
    }

    public void setName(String name) throws TaskNameEmptyException {
        if (name == null||name.trim().isEmpty()){
            throw new TaskNameEmptyException();
        }
        this.name = name;
    }

    public int getPriority() {
        return priority;
    }

    public void setPriority(int priority) throws InvalidPriorityException {
        if (priority<0 || priority>100){
            throw new InvalidPriorityException();
        }
        this.priority = priority;
    }
}
