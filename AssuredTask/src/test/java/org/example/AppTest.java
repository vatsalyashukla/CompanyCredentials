package org.example;

import io.restassured.RestAssured;
import io.restassured.http.Method;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import org.testng.annotations.Test;

@Test()
public class AppTest{
    @Test()
    public void validateJson(){
        RestAssured.baseURI="https://jsonplaceholder.typicode.com/users";
        RequestSpecification httpRequest=RestAssured.given();
        Response httpResponse=httpRequest.request(Method.GET)

    }
}

