package com.epam.campus.restassured.core.response;

import io.restassured.builder.ResponseSpecBuilder;
import io.restassured.http.ContentType;
import io.restassured.specification.ResponseSpecification;

public final class DefaultResponseSpecProvider implements ResponseSpecProvider {
    @Override
    public ResponseSpecification getResponseSpecification(int expectedStatusCode){
        return new ResponseSpecBuilder()
                .expectStatusCode(expectedStatusCode)
                .expectContentType(ContentType.JSON)
                .build();
    }
}
