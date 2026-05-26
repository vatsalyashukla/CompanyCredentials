package com.epam.campus;

public class Employee {
    private String name;
    private double salary;

    public Employee(String name, double salary){
        setSalary(salary);
        setName(name);
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        if(name==null||name.trim().isEmpty()){
            throw new IllegalArgumentException("Name is empty");
        }
        this.name = name;
    }

    public double getSalary() {
        return salary;
    }

    public void setSalary(double salary) {
        if (salary<=0){
            throw new IllegalArgumentException("salary cannot be less than or equal to 0");
        }
        this.salary = salary;
    }
}
