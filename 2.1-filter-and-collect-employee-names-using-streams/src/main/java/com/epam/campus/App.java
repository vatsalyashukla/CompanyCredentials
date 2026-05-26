package com.epam.campus;

import java.util.ArrayList;
import java.util.List;

/**
 * Hello world!
 */
public class App {
    public static void main(String[] args) {

        List<Employee> employees = new ArrayList<>();

        employees.add(new Employee("Amit", 55000));
        employees.add(new Employee("Priya", 72000));
        employees.add(new Employee("Rahul", 48000));
        employees.add(new Employee("Amrita", 35000));
        employees.add(new Employee("Sneha", 67000));
        employees.add(new Employee("Karan", 95000));
        employees.add(new Employee("Priya", 60000));
        employees.add(new Employee("Anjali", 52000));

        List<String> li=employees.stream().filter(e->e.getSalary()>50000).map(e->e.getName()).toList();
        System.out.println(li);
    }
}
