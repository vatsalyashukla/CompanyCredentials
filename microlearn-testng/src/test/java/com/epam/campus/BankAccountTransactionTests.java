package com.epam.campus;

import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

public class BankAccountTransactionTests {
   private BankAccount account;
    @BeforeMethod()
    public void setUp() throws IllegalArgumentException {
         account=new BankAccount(0.0,"Amit Tiwari");
    }
    @AfterMethod()
    public void tearDown() throws IllegalArgumentException {
        account=null;
    }
}
