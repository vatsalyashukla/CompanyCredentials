package com.epam.campus;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.OptionalDouble;

import static java.lang.Integer.sum;

/**
 * Hello world!
 */
public class App {
    public static void main(String[] args)throws EmptyListException {

        List<Integer> numbers= new ArrayList<>();

        numbers.add(10);
        numbers.add(25);
        numbers.add(7);
        numbers.add(42);
        numbers.add(17);
        numbers.add(25);
        numbers.add(3);
        numbers.add(99);
        numbers.add(56);
        numbers.add(8);

        if(numbers==null ||numbers.isEmpty()){
            throw new EmptyListException("The list of numbers is empty");
        }
       double g=numbers.stream().mapToInt(n->n*n).reduce(0,Integer::sum);

        System.out.println(g);

    }
}
