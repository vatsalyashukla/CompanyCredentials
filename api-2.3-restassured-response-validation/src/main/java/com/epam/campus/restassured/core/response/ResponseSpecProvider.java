package com.epam.campus.restassured.core.response;

import io.restassured.specification.ResponseSpecification;

public interface ResponseSpecProvider {
    ResponseSpecification getResponseSpecification(int expectedStatusCode);
}
