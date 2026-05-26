package com.epam.campus.restassured.core.request.auth;

import io.restassured.specification.RequestSpecification;

public class OAuth2Strategy implements AuthStrategy {
    private final String accessToken;

    public OAuth2Strategy(String accessToken) {
        this.accessToken = accessToken;
    }

    @Override
    public void apply(RequestSpecification requestSpecification) {
        requestSpecification.auth().oauth2(accessToken);
    }
}
