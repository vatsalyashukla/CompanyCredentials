package com.epam.campus;

import java.util.Optional;
import java.util.Scanner;

/**
 * This is the entry point of the application
 */
public class App {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        String str =input.nextLine();
        String str2 = "default string";
        System.out.println(getStringOrDefault(str,str2));
        System.out.println(getStringOrDefault(null,str2));
    }

    private static String getStringOrDefault(String str, String str2) {

        Optional<String> optional = Optional.ofNullable(str);

        if (optional.isPresent()) {
           return optional.get();
        } else {
          return str2;
        }
    }
}
