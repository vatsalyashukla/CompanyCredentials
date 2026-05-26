package org.example;

public interface Add {
    default void add(){
        System.out.println("hello");
    }
    default void display(){
        System.out.println("hi1");
    }
}
