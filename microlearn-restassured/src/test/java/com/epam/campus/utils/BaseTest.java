package com.epam.campus.utils;

import com.epam.campus.models.BankAccount;
import io.restassured.RestAssured;
import io.restassured.builder.RequestSpecBuilder;
import io.restassured.builder.ResponseSpecBuilder;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import io.restassured.specification.ResponseSpecification;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.given;


public abstract class BaseTest {

    protected String token;
    protected RequestSpecification requestSpec;
    protected ResponseSpecification responseSpec;
    protected BankAccount account;


    protected final String BANK_ACCOUNTS_PATH = "/api/bank-accounts";
    protected final String OPERATIONS_PATH = "/api/operations";
    protected final String AUTH_PATH = "/api/authenticate";
    protected final String ACCOUNT_REG = "/api/register";
    protected final String ACCOUNT_PATH = "/api/account";
    protected final String USER_PATH = "/api/admin/users";

    @BeforeClass(alwaysRun = true)
    public void setup() {
        RestAssured.baseURI = "http://localhost:8080";
        token = loginTest();
        requestSpec = new RequestSpecBuilder()
                .setBaseUri(RestAssured.baseURI)
                .setContentType(ContentType.JSON)
                .setAccept(ContentType.JSON)
                .addHeader("Authorization", "Bearer " + token)
                .build();

        responseSpec = new ResponseSpecBuilder()
                .expectContentType(ContentType.JSON)
                .build();

    }

    public String loginTest(){
        String username = "admin";
        String password = "admin";

        String requestBody = String.format("""
                {
                "username": "%s",
                "password": "%s",
                "rememberMe": "false"
                }
                """, username, password);

        Response response = given()
                .body(requestBody)
                .contentType(ContentType.JSON)
                .when()
                .post(AUTH_PATH);

        return response.jsonPath().getString("id_token");
    }
}