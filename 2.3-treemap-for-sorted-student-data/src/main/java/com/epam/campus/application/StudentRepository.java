package com.epam.campus.application;

import java.util.List;

public class StudentRepository {
    private List<Student> students;

    public StudentRepository(List<Student> students) {
        setStudents(students);
    }

    public List<Student> getStudents() {
        return students;
    }

    public void setStudents(List<Student> students) {
        if (students == null||students.isEmpty()) {
            throw new IllegalArgumentException("Student list cannot be empty");
        }
        this.students = students;
    }
}
