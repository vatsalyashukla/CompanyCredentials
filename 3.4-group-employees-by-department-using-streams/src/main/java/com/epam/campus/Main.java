package com.epam.campus;

import java.util.List;

public class Main {
    public static void main(String[] args) {
        // Example usage of EmployeeService (no implementation).
        EmployeeService employeeService = new EmployeeService();
        List<Employee> employees = List.of(
            new Employee("Alice", 50000, "HR"),
            new Employee("Bob", 60000, "IT"),
            new Employee("Charlie", 70000, "Finance")
        );

        // Call the method to group employees by department.
        System.out.println(employeeService.groupEmployeesByDepartment(employees));
    }
}