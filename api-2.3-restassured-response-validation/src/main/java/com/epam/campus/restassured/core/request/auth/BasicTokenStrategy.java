package com.epam.campus.restassured.core.request.auth;

import io.restassured.specification.RequestSpecification;

public class BasicTokenStrategy implements AuthStrategy {
    private String token;

    public BasicTokenStrategy(String token) {
        this.token = token;
    }

    @Override
    public void apply(RequestSpecification requestSpecification) {
        requestSpecification.header("Authorization", "Bearer " + token);
    }
}
