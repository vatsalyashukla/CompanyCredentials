package com.epam.campus;

import com.epam.campus.exception.UserNotFoundException;
import com.epam.campus.model.User;
import com.epam.campus.service.AuthenticationService;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

/**
 * Hello world!
 */
public class App {
    public static void main(String[] args) throws UserNotFoundException {
        List<User> users = new ArrayList<>();
        users.add(new User("Varun","varun@gmail.com"));
        users.add(new User("Vidya","vidya@gmail.com"));
        users.add(new User("Vedant","vedant@gmail.com"));
        users.add(new User("Vijay","vijay@gmail.com"));


        AuthenticationService authenticationService=new AuthenticationService(users);
        Optional<User> user =authenticationService.authenticate("Varun");
        user.ifPresent(System.out::println);

    }
}
