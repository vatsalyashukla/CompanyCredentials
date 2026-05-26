package com.epam.campus.selenium.core.request;

import io.restassured.specification.RequestSpecification;

public interface RequestSpecProvider {
    RequestSpecification getRequestSpecification();
}
