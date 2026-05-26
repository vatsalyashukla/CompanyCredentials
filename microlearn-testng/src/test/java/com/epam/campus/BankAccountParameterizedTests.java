package com.epam.campus;

import org.testng.Assert;
import org.testng.annotations.Optional;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

public class BankAccountParameterizedTests  {

    @Test()
    @Parameters({"deposit","expectedBalance"})
    public void testDepositFunctionality(@Optional("0") double deposit,@Optional("0") double expectedBalance)
    {
        BankAccount account=new BankAccount(0,"Amit Tiwari");
        account.deposit(deposit);
        Assert.assertEquals(account.getBalance(), expectedBalance);
    }
}
