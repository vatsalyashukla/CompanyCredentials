package com.epam.campus;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Consumer;

/**
 * Hello world!
 */
public class App {
    public static void main(String[] args) {

        System.out.println("Hello World!");
        List<String> names = new ArrayList<>();

        names.add("Alice");
        names.add("Bob");
        names.add("Charlie");
        names.add("David");
        names.add("Emma");
        names.add("Alice");
        names.add("Frank");
        names.add("Grace");
        names.add("Hannah");
        names.add("Ivy");

        Consumer<String> printString= System.out::print;
        Consumer<String> printStringLength= s->System.out.println(" -- "+ s.length());
        names.forEach(s->printString.andThen(printStringLength).accept(s));

    }
}
