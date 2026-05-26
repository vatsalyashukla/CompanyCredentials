package com.epam.campus;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/**
 * Hello world!
 */
public class App {
    public static void main(String[] args) {

        System.out.println("Hello World!");
        List<Integer> numbers = new ArrayList<>(List.of(10, 25, 50, 42, 17, 25, 3, 99));
        System.out.println("before removal of even numbers : "+numbers);
        Iterator<Integer> iterator = numbers.iterator();
        while (iterator.hasNext()) {
            Integer number = iterator.next();
            if (number % 2 == 0) {
                iterator.remove();
            }
        }
        System.out.println("after removal of even numbers : "+numbers);


    }
}
