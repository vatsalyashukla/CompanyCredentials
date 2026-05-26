package com.epam.campus;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

/**
 * Hello world!
 */
public class App {
    public static void main(String[] args) {

        System.out.println("Hello World!");
        List<Employee> employees = new ArrayList<>();

        employees.add(new Employee("Amit", 28, 55000));
        employees.add(new Employee("Priya", 32, 72000));
        employees.add(new Employee("Rahul", 25, 48000));
        employees.add(new Employee("Amrita", 35, 85000));
        employees.add(new Employee("Sneha", 30, 67000));
        employees.add(new Employee("Karan", 40, 95000));
        employees.add(new Employee("Priya", 29, 60000));
        employees.add(new Employee("Anjali", 26, 52000));

        Comparator<Employee> salaryComparator = (e1,e2)->Integer.compare(e2.getSalary(),e1.getSalary());

        List<Employee> sortedEmployees=employees.stream().sorted(salaryComparator).toList();
        sortedEmployees.forEach(System.out::println);

    }
}
