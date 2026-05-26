package com.epam.campus.application;

import java.util.List;

public class BookRepository {
    private List<Book> books;
    public BookRepository(List<Book> books) {
        setBooks(books);
    }

    public List<Book> getBooks() {
        return books;
    }

    public void setBooks(List<Book> books) {
        if(books == null||books.isEmpty()){
            throw new IllegalArgumentException("Books cannot be null or empty");
        }
        this.books = books;
    }
}
