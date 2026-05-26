package com.epam.campus;

import com.epam.campus.application.Book;
import com.epam.campus.application.BookRepository;

import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

/**
 * This is the EntryPoint class which acts as
 * the entry point for the application and is also
 * responsible for demonstrating the working of the application
 */
public class App {
    public static void main(String[] args) {
        System.out.println("Hello World!");
        List<Book> books = new ArrayList<>();

        books.add(new Book("Clean Code", "Robert C. Martin", 45.99));
        books.add(new Book("Effective Java", "Joshua Bloch", 55.50));
        books.add(new Book("Clean Code", "John Smith", 39.99));
        books.add(new Book("Design Patterns", "Erich Gamma", 60.00));
        books.add(new Book("Java Concurrency", "Brian Goetz", 48.75));
        books.add(new Book("Effective Java", "Anonymous Author", 50.00));
        books.add(new Book("Spring in Action", "Craig Walls", 42.30));
        books.add(new Book("Microservices", "Sam Newman", 52.10));

        BookRepository bookRepository = new BookRepository(books);

        Set<String> uniqueBookNames = new LinkedHashSet<>();
        for (Book book : bookRepository.getBooks()) {
            uniqueBookNames.add(book.getName());
        }
        System.out.println(uniqueBookNames);
    }
}
