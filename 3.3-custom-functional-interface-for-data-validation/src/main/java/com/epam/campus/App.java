package com.epam.campus;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class App {
    public static void main(String[] args) {
        // Entry point for the application
        List<String> emails = new ArrayList<>(Arrays.asList(
                "alice@gmail.com",
                "bob.smith@gmail.com",
                "charlie123@gmail.com",
                "david.jones@gmail.com",
                "emma.watson@gmail.org"
        ));
        EmailValidator emailValidator=new EmailValidator();
        CustomEmailValidator validator=s->s.contains("@gmail.com");
        emailValidator.validateEmails(emails,validator);
    }
}
