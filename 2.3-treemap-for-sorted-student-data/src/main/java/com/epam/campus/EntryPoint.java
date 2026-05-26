package com.epam.campus;

import com.epam.campus.application.Student;
import com.epam.campus.application.StudentRepository;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

/**
 * this is the entry point of the application and is also responsible for demonstrating the working of the application
 */
public class EntryPoint {
    public static void main(String[] args) {

        System.out.println("Hello World!");
        List<Student> students = new ArrayList<>();

        students.add(new Student("Amit", 101, 20));
        students.add(new Student("Priya", 102, 22));
        students.add(new Student("Rahul", 103, 19));
        students.add(new Student("Rohan", 104, 21));
        students.add(new Student("Sneha", 105, 23));
        students.add(new Student("Priya", 106, 20));
        students.add(new Student("Karan", 107, 24));
        students.add(new Student("Anjali", 108, 18));
        StudentRepository studentRepository= new StudentRepository(students);

        Map<Integer,String> map = new TreeMap<>();
        for (Student student : studentRepository.getStudents()) {
            map.put(student.getId(), student.getName());
        }
        System.out.println(map);
    }
}
