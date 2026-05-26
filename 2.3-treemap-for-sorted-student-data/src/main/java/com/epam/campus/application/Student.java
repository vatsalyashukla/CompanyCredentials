package com.epam.campus.application;

public class Student {
    private String name;
    private int id;
    private int age;
    public Student(String name, int id, int age) {
        setName(name);
        setId(id);
        setAge(age);
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        if (name == null||name.trim().isEmpty()) {
            throw new IllegalArgumentException("Student name cannot be empty");
        }
        this.name = name;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        if (id < 1 || id > 200) {
            throw new IllegalArgumentException("Student id should be between 1 and 100");
        }
        this.id = id;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        if (age < 1 || age > 100) {
            throw new IllegalArgumentException("Student age should be between 1 and 100");
        }
        this.age = age;
    }
}
