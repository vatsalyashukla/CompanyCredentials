package com.epam.campus;

import com.epam.campus.exceptions.InvalidPriorityException;
import com.epam.campus.exceptions.TaskNameEmptyException;

import java.util.Comparator;
import java.util.PriorityQueue;

/**
 * Hello world!
 */
public class App {
    public static void main(String[] args) throws InvalidPriorityException, TaskNameEmptyException {

        System.out.println("Hello World!");
        PriorityQueue<Task> taskQueue =
                new PriorityQueue<>(
                        Comparator.comparingInt(Task::getPriority)
                );

        // Insert tasks
        taskQueue.add(new Task("Fix Production Bug", 1));
        taskQueue.add(new Task("Write Unit Tests", 3));
        taskQueue.add(new Task("Update Documentation", 5));
        taskQueue.add(new Task("Code Review", 2));

        System.out.println("Processing tasks by priority:");

        while (!taskQueue.isEmpty()) {
            Task task = taskQueue.poll();
            System.out.println("Processing: " + task);
        }
    }
}
