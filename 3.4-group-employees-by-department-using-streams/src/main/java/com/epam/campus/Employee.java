package com.epam.campus;

public class Employee {
    private String name;
    private double salary;
    private String department;

    // Constructor
    public Employee(String name, double salary, String department) {
        setName(name);
        setSalary(salary);
        setDepartment(department);
    }

    // Getters
    public String getName() {
        return name;
    }

    public double getSalary() {
        return salary;
    }

    public String getDepartment() {
        return department;
    }

    public void setName(String name) {
        if (name==null||name.trim().isEmpty())
            throw new IllegalArgumentException("Name cannot be empty");
        this.name = name;
    }

    public void setSalary(double salary) {
        if (salary<=0)
            throw new IllegalArgumentException("Salary cannot be less than or equal to 0");
        this.salary = salary;
    }

    @Override
    public String toString() {
        return "Employee{" +
                "name='" + name + '\'' +
                ", salary=" + salary +
                ", department='" + department + '\'' +
                '}';
    }

    public void setDepartment(String department) {
        if (department==null||department.trim().isEmpty())
            throw new IllegalArgumentException("Department cannot be empty");
        this.department = department;
    }
}