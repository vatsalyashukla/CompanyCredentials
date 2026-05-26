package com.epam.campus;

import com.epam.campus.models.User;
import com.epam.campus.utils.BaseTest;
import io.restassured.common.mapper.TypeRef;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.util.List;

import static io.restassured.RestAssured.given;

public class UserManagementTests extends BaseTest {

    private User createdUser;

    @Test(priority = 1, description = "Retrieve all users and verify the response")
    public void getAllUsers() {
        List<User> users = given()
                .spec(requestSpec)
                .queryParams("page", 0)
                .queryParams("size", 10)
                .when()
                .get(USER_PATH)
                .then()
                .spec(responseSpec)
                .statusCode(200)
                .extract()
                .as(new TypeRef<List<User>>() {
                });

        Assert.assertNotNull(users);
        Assert.assertFalse(users.isEmpty(), "User list should not be empty");
    }

    @Test(priority = 2, description = "Create a new user")
    public void testCreateUser() {
        User user = User.builder()
                .login("user_string_2")
                .firstName("John")
                .lastName("Don")
                .email("johndon@email.com")
                .imageUrl("image.jpg")
                .activated(true)
                .langKey("en")
                .password("password")
                .authorities(new String[]{"ROLE_USER"})
                .build();

        User res = given()
                .spec(requestSpec)
                .body(user)
                .when()
                .post(USER_PATH)
                .then()
                .spec(responseSpec)
                .statusCode(201)
                .extract()
                .as(User.class);

        Assert.assertNotNull(res);
        Assert.assertEquals(res.getLogin(), user.getLogin());
        Assert.assertEquals(res.getEmail(), user.getEmail());

        createdUser = res;
    }

    @Test(dependsOnMethods = {"testCreateUser"}, description = "Update user using PUT /api/admin/users")
    public void testUpdateUser() {
        createdUser.setFirstName("UpdatedJohn");
        createdUser.setLastName("UpdatedDon");
        createdUser.setAuthorities(new String[]{"ROLE_USER"});

        User updatedUserRes = given()
                .spec(requestSpec)
                .body(createdUser)
                .when()
                .put(USER_PATH)
                .then()
                .statusCode(200)
                .extract()
                .as(User.class);

        Assert.assertNotNull(updatedUserRes);
        Assert.assertEquals(updatedUserRes.getFirstName(), "UpdatedJohn");
        Assert.assertEquals(updatedUserRes.getLastName(), "UpdatedDon");
    }

    @Test(dependsOnMethods = {"testUpdateUser"}, description = "Update user using PUT /api/admin/users/{login}")
    public void testUpdateUserByLogin() {
        createdUser.setEmail("updatedjohndon@email.com");
        createdUser.setAuthorities(new String[]{"ROLE_USER"});

        User updatedUserRes = given()
                .spec(requestSpec)
                .basePath(USER_PATH + "/{login}")
                .pathParam("login", createdUser.getLogin())
                .body(createdUser)
                .when()
                .put()
                .then()
                .spec(responseSpec)
                .statusCode(200)
                .extract()
                .as(User.class);

        Assert.assertNotNull(updatedUserRes);
        Assert.assertEquals(updatedUserRes.getEmail(), "updatedjohndon@email.com");
    }

    @Test(dependsOnMethods = {"testUpdateUserByLogin"}, description = "Delete the user to clean up data")
    public void testDeleteUser() {
        given()
                .spec(requestSpec)
                .basePath(USER_PATH + "/{login}")
                .pathParam("login", createdUser.getLogin())
                .when()
                .delete()
                .then()
                .statusCode(204);
    }
}