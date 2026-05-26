package com.epam.campus;

import com.epam.campus.models.Label;
import com.epam.campus.models.Operation;
import com.epam.campus.utils.BaseTest;
import io.restassured.common.mapper.TypeRef;
import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.util.HashMap;
import java.util.List;

import static io.restassured.RestAssured.given;

public class OperationsManagementTests extends BaseTest {

    private Operation createdOperation;

    @Test(priority = 1, description = "Get all operations with pagination and eager loading")
    public void testGetAllOperations() {
        HashMap<String, Object> map = new HashMap<>();
        map.put("page", 0);
        map.put("size", 10);
        map.put("eagerload", true);

        Response response = given()
                .spec(requestSpec)
                .basePath(OPERATIONS_PATH)
                .queryParams(map)
                .when()
                .get()
                .then()
                .spec(responseSpec)
                .statusCode(200)
                .extract()
                .response();

        List<Operation> resOps = response.getBody().as(new TypeRef<List<Operation>>() {});
        Assert.assertNotNull(resOps);
    }

    @Test(priority = 2, description = "Create a new operation and verify the response")
    public void testCreateOperation() {
        Operation op = Operation.builder()
                .description("Sample Operation")
                .date("2026-02-24T06:01:32.200Z")
                .amount(234.87)
                .labels(new Label[]{})
                .build();

        createdOperation = given()
                .spec(requestSpec)
                .basePath(OPERATIONS_PATH)
                .body(op)
                .when()
                .post()
                .then()
                .spec(responseSpec)
                .statusCode(201)
                .extract()
                .as(Operation.class);

        Assert.assertEquals(createdOperation.getDescription(), op.getDescription());
        Assert.assertEquals(createdOperation.getAmount(), op.getAmount());
    }
}