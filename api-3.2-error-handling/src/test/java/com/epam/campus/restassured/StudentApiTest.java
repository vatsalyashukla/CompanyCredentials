package com.epam.campus.restassured;

import io.restassured.http.ContentType;
import org.testng.annotations.Test;

import static com.epam.campus.restassured.ErrorResponseValidator.validateError;
import static com.epam.campus.restassured.RequestSpecFactory.invalidAuthSpec;
import static com.epam.campus.restassured.RequestSpecFactory.validAuthSpec;
import static com.epam.campus.restassured.TestConstants.STUDENTS_ENDPOINT;
import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;

public class StudentApiTest extends BaseTest {

    @Test
    public void shouldGetAllStudentsSuccessfully() {

        given()
                .spec(validAuthSpec())
                .when()
                .get(STUDENTS_ENDPOINT)
                .then()
                .statusCode(200)
                .body("$", not(empty()))
                .body("[0].firstName", equalTo("John"));
    }

    @Test
    public void shouldReturnUnauthorizedForInvalidToken() {

        validateError(
                given()
                        .spec(invalidAuthSpec())
                        .when()
                        .get(STUDENTS_ENDPOINT)
                        .then(),
                401,
                "Unauthorized",
                STUDENTS_ENDPOINT
        );
    }

    @Test
    public void shouldReturn404WhenStudentNotFound() {

        String path = "/api/students/99999";

        validateError(
                given()
                        .spec(validAuthSpec())
                        .when()
                        .get(path)
                        .then(),
                404,
                "Not Found",
                path
        );
    }

    @Test
    public void shouldReturn500WhenServerFails() {

        String path = "/api/students/500";

        validateError(
                given()
                        .spec(validAuthSpec())
                        .when()
                        .get(path)
                        .then(),
                500,
                "Internal Server Error",
                path
        );
    }

    @Test
    public void shouldReturn400ForMalformedRequest() {

        String invalidBody = """
                {
                  "firstName": "Alice",
                  "age": "twenty"
                }
                """;

        given()
                .spec(validAuthSpec())
                .body(invalidBody)
                .when()
                .post(STUDENTS_ENDPOINT)
                .then()
                .statusCode(400)
                .body("status", equalTo(400))
                .body("error", equalTo("Bad Request"));
    }
}