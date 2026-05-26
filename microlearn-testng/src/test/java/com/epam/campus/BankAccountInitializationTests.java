package com.epam.campus;

import org.testng.Assert;
import org.testng.annotations.Test;


@Test
public class BankAccountInitializationTests extends BankAccountTransactionTests {
    @Test()
    public void testInitializationWithZeroBalance() {
        BankAccount account=new BankAccount(0.0,"Amit Tiwari");
        Assert.assertEquals(account.getBalance(), 0.0, "Balance should be zero.");
    }
    @Test()
    public void testCorrectBalanceUpdationAfterDeposit() {
        BankAccount account=new BankAccount(0.0,"Amit Tiwari");
        account.deposit(100);
        System.out.println(account.getBalance());
//        account.deposit(0);
        account.deposit(600);
        account.deposit(600);
        account.deposit(1000);
        Assert.assertEquals(account.getBalance(), 2300, "Balance should be 2300.");
    }
    @Test()
    public void testCorrectBalanceUpdationAfterWithdraw() {
        BankAccount account=new BankAccount(0.0,"Amit Tiwari");
//        account.withdraw(0);
        System.out.println(account.getBalance());
        account.deposit(4400);
        account.withdraw(100);
        account.withdraw(500);
        account.withdraw(600);
        account.withdraw(1000);
//        account.withdraw(500);
        Assert.assertEquals(account.getBalance(), 2200, "Balance should be 2200.");
    }

}
