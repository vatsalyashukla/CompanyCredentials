package com.epam.campus;

import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

@Test
public class BankAccountDataDrivenTests extends BankAccountTransactionTests {

    @DataProvider(name = "depositDataProvider")
    public Object[][] depositDataProvider() {
        return new Object[][]{
                {100.0, 100.0},
                {50.0, 50},
                {25.0, 25},
                {75.0, 75}
        };
    }
    @Test(dataProvider = "depositDataProvider")
    public void testDepositFunctionality(double deposit, double expectedBalance)
    {   BankAccount account=new BankAccount(0,"Amit Tiwari");
        account.deposit(deposit);
        Assert.assertEquals(account.getBalance(), expectedBalance);
    }

}
