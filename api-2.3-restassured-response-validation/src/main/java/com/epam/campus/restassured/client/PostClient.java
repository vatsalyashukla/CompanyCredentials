package com.epam.campus.restassured.client;

import com.epam.campus.restassured.core.request.RequestSpecProvider;
import com.epam.campus.restassured.core.response.ResponseSpecProvider;
import io.restassured.response.Response;

import static io.restassured.RestAssured.given;

public class PostClient {
    private RequestSpecProvider requestSpecProvider;
    private ResponseSpecProvider responseSpecProvider;

    public PostClient(RequestSpecProvider requestSpecProvider, ResponseSpecProvider responseSpecProvider) {
        this.requestSpecProvider = requestSpecProvider;
        this.responseSpecProvider = responseSpecProvider;
    }

    public Response getPostById(String endPoint) {
        return given()
                .spec(requestSpecProvider.getRequestSpecification())
                .auth()
                .basic("Khush Raho","Vats")
                .when()
                .get(endPoint)
                .andReturn();
//                .then()
//                .spec(responseSpecProvider.getResponseSpecification(200))
//                .extract().response();
    }

    public Response createPost(String endPoint,Object body) {
        return given()
                .spec(requestSpecProvider.getRequestSpecification())
                .body(body)
                .when()
                .post(endPoint)
                .andReturn();
//                .then()
//                .spec(responseSpecProvider.getResponseSpecification(201))
//                .extract().response();
    }
}
