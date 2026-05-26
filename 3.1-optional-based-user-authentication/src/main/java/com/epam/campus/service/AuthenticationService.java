package com.epam.campus.service;

import com.epam.campus.model.User;
import com.epam.campus.exception.UserNotFoundException;

import java.util.List;
import java.util.Optional;

public class AuthenticationService {
    private List<User> users;

    // Constructor
    public AuthenticationService(List<User> users) {
        this.users = users;
    }

    // Method to authenticate user
    public Optional<User> authenticate(String username) throws UserNotFoundException {
        // Method signature only, no implementation
        for (User user : users) {
            if (user.getUsername().equals(username)) {
                return Optional.of(user);
            }
        }
        throw new UserNotFoundException("User not found");
    }
}
