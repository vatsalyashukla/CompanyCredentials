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
        List<Integer> numbers = new ArrayList<>();

        numbers.add(12);
        numbers.add(45);
        numbers.add(7);
        numbers.add(23);
        numbers.add(89);
        numbers.add(12);
        numbers.add(56);
        numbers.add(3);
        numbers.add(78);
        numbers.add(34);

        Predicate<Integer> isEven = n -> n % 2 == 0;
        List<Integer> evenNumbers= numbers.stream().filter(isEven).toList();
        evenNumbers.forEach(System.out::println);
    }
}
