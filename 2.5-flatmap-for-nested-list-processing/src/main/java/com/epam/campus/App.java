package com.epam.campus;

import java.util.ArrayList;
import java.util.List;

/**
 * Hello world!
 */
public class App {
    public static void main(String[] args)throws EmptyListException{
        List<List<Integer>> li = new ArrayList<>();

        li.add(new ArrayList<>(List.of(1, 2, 3)));
        li.add(new ArrayList<>(List.of(4, 5)));
        li.add(new ArrayList<>(List.of(6, 7, 8, 9)));
        li.add(new ArrayList<>(List.of(10)));

        if(li==null||li.isEmpty()){
            throw new EmptyListException("The list of lists of numbers is empty");
        }
        else{
            li.stream().flatMap(List::stream).forEach(System.out::println);
        }
    }
}
