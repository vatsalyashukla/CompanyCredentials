package com.epam.campus.selenium.core.request.auth;

import io.restassured.specification.RequestSpecification;

public interface AuthStrategy {
    void apply(RequestSpecification requestSpecification);
}
