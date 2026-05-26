package com.epam.campus.testng;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.testng.Assert;
import org.testng.annotations.Test;

@Test
public class CalculatorDependencyTest {
    private final Logger logger = LoggerFactory.getLogger(this.getClass());
    Calculator calculator;
    @Test(priority=-1)
    public void testInitializeCalculator(){
        logger.info("Instantiating Calculator");
        calculator = new Calculator();
    }
    @Test(priority = 0,dependsOnMethods ="testInitializeCalculator" )
    public void testAddition(){
        Assert.assertEquals(calculator.add(1,2),3,"Addition failed");
    }
    @Test(priority = 1, dependsOnMethods = "testAddition")
    public void testSubtraction(){
        Assert.assertEquals(calculator.subtract(3,1),2, "Subtraction failed");
    }
    @Test(priority = 2)
    public void testMultiplication(){
        Assert.assertEquals(calculator.multiply(2,3),6,"Multiplication failed");
    }

    @Test(expectedExceptions = ArithmeticException.class, priority = 3)
    public void testDivision(){
       calculator.divide(2,0);
    }
}
