package com.epam.campus;

import java.util.ArrayList;
import java.util.List;

/**
 * Hello world!
 */
public class App {
    public static void main(String[] args) {

        System.out.println("Hello World!");
        List<Movie> movies = new ArrayList<>();

        movies.add(new Movie("Abomination", 2010, 8.8));
        movies.add(new Movie("The Dark Knight", 2008, 10.0));
        movies.add(new Movie("Interstellar", 2014, 6.6));
        movies.add(new Movie("Inception", 2012, 1.5));
        movies.add(new Movie("Avengers", 2012, 10.0));
        movies.add(new Movie("The Matrix", 1999, 3.7));
        movies.add(new Movie("Avengers", 2019, 7.4));
        movies.add(new Movie("Joker", 2019, 5.3));

        List<Movie> sortedMovies=movies.stream().sorted().toList();
        sortedMovies.forEach(System.out::println);
    }
}
