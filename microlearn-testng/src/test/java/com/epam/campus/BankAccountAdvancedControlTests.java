package com.epam.campus;

import org.testng.Assert;
import org.testng.annotations.Test;
@Test
public class BankAccountAdvancedControlTests extends BankAccountTransactionTests {
    @Test()
    public void testInitializationWithZeroBalance() {
        BankAccount account=new BankAccount(0,"Amit Tiwari");
        Assert.assertEquals(account.getBalance(), 0.0, "Balance should be zero.");
    }
    @Test(dependsOnMethods = "testInitializationWithZeroBalance")
    public void testCorrectBalanceUpdationAfterDeposit() {
        BankAccount account=new BankAccount(0,"Amit Tiwari");
        account.deposit(100);

        account.deposit(500);
        account.deposit(600);
        account.deposit(1000);
        Assert.assertEquals(account.getBalance(), 2200, "Balance should be 2200.");
    }
}
