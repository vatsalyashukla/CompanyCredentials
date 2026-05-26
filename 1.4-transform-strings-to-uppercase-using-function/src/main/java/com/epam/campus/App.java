package com.epam.campus;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Function;

/**
 * Hello world!
 */
public class App {
    public static void main(String[] args)throws EmptyListException {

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

        Function<String,String> fun = String::toUpperCase;

        if(words==null||words.isEmpty()){
            throw new EmptyListException("The list of strings is empty");
        }
        else{
        List<String> li = words.stream().map(fun).toList();
        li.forEach(System.out::println);}


    }
}
