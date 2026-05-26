package com.epam.campus.selenium.core.response;

import io.restassured.specification.ResponseSpecification;

public interface ResponseSpecProvider {
    ResponseSpecification getResponseSpecification(int expectedStatusCode);
}
