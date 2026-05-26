package com.epam.campus;

import com.epam.campus.models.BankAccount;
import com.epam.campus.utils.BaseTest;
import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.given;
@Test
public class BankAccountTests extends BaseTest {

    private BankAccount resAccount;

    @Test(priority = 1, description = "Get all bank accounts and verify the response")
    public void testGetAllBankAccounts() {
        BankAccount[] bankAccounts = given()
                .spec(requestSpec)
                .basePath(BANK_ACCOUNTS_PATH)
                .queryParam("eagerload", "true")
                .when()
                .get()
                .then()
                .spec(responseSpec)
                .statusCode(200)
                .extract()
                .as(BankAccount[].class);

        Assert.assertNotNull(bankAccounts);
    }

    @Test(priority = 2, description = "Add a new bank account and verify the response")
    public void testAddBankAccount() {
        BankAccount testAccount = new BankAccount();
        testAccount.setBalance(700.99);
        testAccount.setName("Test Bank Account");

        Response response = given()
                .spec(requestSpec)
                .basePath(BANK_ACCOUNTS_PATH)
                .body(testAccount)
                .when()
                .post()
                .then()
                .spec(responseSpec)
                .statusCode(201)
                .extract()
                .response();

        resAccount = response.as(BankAccount.class);
        Assert.assertEquals(resAccount.getName(), testAccount.getName());
        Assert.assertEquals(resAccount.getBalance(), testAccount.getBalance());
    }

    @Test(dependsOnMethods = {"testAddBankAccount"}, description = "Get a bank account by ID")
    public void testGetBankAccountById() {
        BankAccount tempResAccount = given()
                .spec(requestSpec)
                .basePath(BANK_ACCOUNTS_PATH + "/{id}")
                .pathParam("id", resAccount.getId())
                .when()
                .get()
                .then()
                .spec(responseSpec)
                .statusCode(200)
                .extract()
                .as(BankAccount.class);

        Assert.assertEquals(tempResAccount.getId(), resAccount.getId());
    }

    @Test(dependsOnMethods = {"testGetBankAccountById"}, description = "Update an existing bank account")
    public void testUpdateBankAccount() {
        BankAccount testAccount = new BankAccount();
        testAccount.setId(resAccount.getId());
        testAccount.setName("Updated Bank Account");
        testAccount.setBalance(10000.0);

        BankAccount updatedAccount = given()
                .spec(requestSpec)
                .basePath(BANK_ACCOUNTS_PATH + "/{id}")
                .pathParam("id", resAccount.getId())
                .body(testAccount)
                .when()
                .put()
                .then()
                .spec(responseSpec)
                .statusCode(200)
                .extract()
                .as(BankAccount.class);

        Assert.assertEquals(updatedAccount.getName(), "Updated Bank Account");
        resAccount = updatedAccount;
    }

    @Test(dependsOnMethods = {"testUpdateBankAccount"}, description = "Partially update a bank account")
    public void testPartialUpdateBankAccount() {
        BankAccount testAccount = new BankAccount();
        testAccount.setId(resAccount.getId());
        testAccount.setBalance(8000.87);

        BankAccount patchedAccount = given()
                .spec(requestSpec)
                .basePath(BANK_ACCOUNTS_PATH + "/{id}")
                .pathParam("id", resAccount.getId())
                .body(testAccount)
                .when()
                .patch()
                .then()
                .spec(responseSpec)
                .statusCode(200)
                .extract()
                .as(BankAccount.class);

        Assert.assertEquals(patchedAccount.getBalance(), 8000.87);
    }

    @Test(dependsOnMethods = {"testPartialUpdateBankAccount"}, description = "Delete a bank account by ID")
    public void testDeleteBankAccountById() {
        given()
                .spec(requestSpec)
                .basePath(BANK_ACCOUNTS_PATH + "/{id}")
                .pathParam("id", resAccount.getId())
                .when()
                .delete()
                .then()
                .statusCode(204);
    }
}