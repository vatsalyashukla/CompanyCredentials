package com.epam.campus.restassured.core.request.auth;

import io.restassured.specification.RequestSpecification;

public class BasicAuthStrategy implements AuthStrategy {
    private final String username;
    private final String password;

    public BasicAuthStrategy(String username, String password) {
        this.username = username;
        this.password = password;
    }

    public void apply(RequestSpecification requestSpecification) {
        requestSpecification.auth().preemptive().basic(username, password);
    }
}
