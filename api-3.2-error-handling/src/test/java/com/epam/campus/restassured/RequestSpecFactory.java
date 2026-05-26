package com.epam.campus.restassured;

import io.restassured.builder.RequestSpecBuilder;
import io.restassured.http.ContentType;
import io.restassured.specification.RequestSpecification;

import static com.epam.campus.restassured.TestConstants.*;

public class RequestSpecFactory {

    public static RequestSpecification validAuthSpec() {
        return new RequestSpecBuilder()
                .addHeader("Authorization", VALID_TOKEN)
                .setContentType(ContentType.JSON)
                .build();
    }

    public static RequestSpecification invalidAuthSpec() {
        return new RequestSpecBuilder()
                .addHeader("Authorization", INVALID_TOKEN)
                .setContentType(ContentType.JSON)
                .build();
    }
}