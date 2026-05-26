package com.epam.campus;

import com.epam.campus.utils.BaseTest;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.given;
@Test
public class AuthenticationTests extends BaseTest {

    @Test(description = "Verify successful authentication returns a valid JWT token")
    public void getLoginToken() {
        String username = "admin";
        String password = "admin";

        String requestBody = String.format("""
                {
                "username": "%s",
                "password": "%s",
                "rememberMe": false
                }
                """, username, password);

        Response response = given().body(requestBody).contentType(ContentType.JSON).when().post(AUTH_PATH).then().statusCode(200).extract().response();

        String token = response.jsonPath().getString("id_token");
        Assert.assertNotNull(token, "Authentication token should not be null");
        Assert.assertFalse(token.isEmpty(), "Authentication token should not be empty");
    }
}