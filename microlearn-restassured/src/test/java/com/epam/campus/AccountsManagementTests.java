package com.epam.campus;

import com.epam.campus.models.User;
import com.epam.campus.utils.BaseTest;
import io.restassured.builder.RequestSpecBuilder;
import io.restassured.specification.RequestSpecification;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.given;
import static io.restassured.RestAssured.when;

@Test
public class AccountsManagementTests extends BaseTest {

    @Test(priority = 1, description = "Register a new user account")
    public void testCreateAccount() {
        User account = User.builder()
                .login("new_reg_user")
                .firstName("John")
                .lastName("Doe")
                .email("newreg@email.com")
                .imageUrl("image.jpg")
                .activated(true)
                .langKey("en")
                .password("password123")
                .build();

       RequestSpecification r= new RequestSpecBuilder()
               .addHeader("lkjsdf")
               .
                .basePath(ACCOUNT_REG)
                .body(account);
       r.post("/accounts")
                when()
                .post()
                .then()
                .statusCode(201);
    }

    @Test(priority = 2, description = "Initialize password reset for an account")
    public void testResetPassword() {
        // Assuming the reset-password init takes an email as raw string or form param based on Swagger
        given()
                .spec(requestSpec)
                .basePath(ACCOUNT_PATH + "/reset-password/init")
                .body("newreg@email.com")
                .when()
                .post()
                .then()
                .statusCode(200); // Or 201 depending on the JHipster setup
    }
}