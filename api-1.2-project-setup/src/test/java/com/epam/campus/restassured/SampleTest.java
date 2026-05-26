package com.epam.campus.restassured;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.http.Method;
import io.restassured.path.json.JsonPath;
import io.restassured.response.Response;
import io.restassured.response.ValidatableResponse;
import io.restassured.specification.RequestSpecification;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;


import static io.restassured.RestAssured.when;

/**
 * This is a test class, it contains test methods
 */


@Test
public class SampleTest {
    public final String url = "https://jsonplaceholder.typicode.com";
    protected final String path="/posts/1";

    @BeforeClass
    public void setup() {
        RestAssured.baseURI = url;
    }

    @Test
    public void getUserDetails() {
        RequestSpecification requestSpecification = RestAssured.given();

        Response response = requestSpecification.request(Method.GET, path);
        response.prettyPrint();
        ValidatableResponse validatableResponse = response.then();
        validatableResponse.assertThat().statusCode(200);
        validatableResponse.assertThat().contentType("application/json");
        JsonPath jsonPath = validatableResponse.extract().jsonPath();
        Assert.assertEquals(jsonPath.getString("id"), "1");
        Assert.assertEquals(jsonPath.getString("userId"), "1");
        Assert.assertEquals(jsonPath.getString("title"), "sunt aut facere repellat provident occaecati excepturi optio reprehenderit");
        Assert.assertEquals(jsonPath.getString("body"), "quia et suscipit\nsuscipit recusandae consequuntur expedita et cum\nreprehenderit molestiae ut ut quas totam\nnostrum rerum est autem sunt rem eveniet architecto");
    }

    @Test
    public void loginTest() {
        RequestSpecification requestSpecification = RestAssured.given();
        Response response = requestSpecification.request(Method.GET, path);
        response.prettyPrint();
        ValidatableResponse validatableResponse = response.then();
        validatableResponse.assertThat().statusCode(200);
        JsonPath jsonPath = validatableResponse.extract().jsonPath();
        Assert.assertEquals(jsonPath.getString("id"), "1");
        Assert.assertEquals(jsonPath.getString("userId"), "1");
    }
    @Test(dependsOnMethods = "loginTest")
    public void deleteUserTest() {
        RequestSpecification requestSpecification = RestAssured.given();
        Response response=when().delete(path);
        response.prettyPrint();
        ValidatableResponse validatableResponse = response.then();
        validatableResponse.assertThat().statusCode(200);
        validatableResponse.assertThat().contentType("application/json");
    }

}
