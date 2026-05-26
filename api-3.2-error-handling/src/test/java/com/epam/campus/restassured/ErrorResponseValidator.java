package com.epam.campus.restassured;

import io.restassured.response.ValidatableResponse;

import static org.hamcrest.Matchers.*;

public class ErrorResponseValidator {

    public static void validateError(
            ValidatableResponse response,
            int expectedStatus,
            String expectedError,
            String expectedPath) {

        response
                .statusCode(expectedStatus)
                .body("status", equalTo(expectedStatus))
                .body("error", equalTo(expectedError))
                .body("path", equalTo(expectedPath))
                .body("timestamp", notNullValue());
    }
}