package com.epam.campus;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Predicate;

/**
 * Hello world!
 */
public class App {
    public static void main(String[] args) {

        System.out.println("Hello World!");
        List<String> words = new ArrayList<>();

        words.add("Apple");
        words.add("Banana");
        words.add("Cherry");
        words.add("Mango");
        words.add("Orange");
        words.add("Apple");
        words.add("Grapes");
        words.add("Peach");
        words.add("Kiwi");
        words.add("Plum");

        Predicate<String> predicate = word -> word.length() > 5;
        boolean result = words.stream().anyMatch(predicate);
        System.out.println("It is "+result+ " that the list contains a string which has more than 5 characters");
    }
}
