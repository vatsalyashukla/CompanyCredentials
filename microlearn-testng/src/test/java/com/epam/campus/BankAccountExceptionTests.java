package com.epam.campus;

import org.testng.annotations.Test;

@Test
public class BankAccountExceptionTests extends BankAccountTransactionTests{
    @Test(priority = -2,expectedExceptions = IllegalArgumentException.class)
    public void testWithdraw(){
        BankAccount account=new BankAccount(0.0,"Amit Tiwari");
        account.withdraw(100);
    }

}
