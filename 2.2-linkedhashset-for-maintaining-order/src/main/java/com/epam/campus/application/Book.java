package com.epam.campus.application;

public class Book {
    private String name;
    private String author;
    private double price;
    public Book(String name, String author, double price) {
        setName(name);
        setAuthor(author);
        setPrice(price);
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        if(name == null||name.trim().isEmpty()){
            throw new IllegalArgumentException("Book name cannot be null or empty");
        }
        this.name = name;
    }

    public String getAuthor() {
        return author;
    }

    public void setAuthor(String author) {
        if(author == null||author.trim().isEmpty()){
            throw new IllegalArgumentException("Book author cannot be null or empty");
        }
        this.author = author;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        if(price < 0){
            throw new IllegalArgumentException("Book price cannot be less than 0");
        }
        this.price = price;
    }
}
