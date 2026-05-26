package com.epam.campus.selenium.core.request.auth;

import io.restassured.specification.RequestSpecification;

public class NoAuthStrategy implements AuthStrategy {
    @Override
    public void apply(RequestSpecification requestSpecification) {

    }
}
