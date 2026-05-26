package com.epam.campus.restassured.core.request;

import io.restassured.specification.RequestSpecification;

public interface RequestSpecProvider {
    RequestSpecification getRequestSpecification();
}
