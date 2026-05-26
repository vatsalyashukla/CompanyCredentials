package com.epam.campus.testng;

import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

@Test
public class CalculatorMultiplicationTest extends TestNGConfigurations {
    @DataProvider
    public Object[][] positiveNumbers() {
        return new Object[][]{
                {2, 3, 6},
                {5, 4, 20},
                {10, 10, 100},
                {1, 99, 99},
                {7, 8, 56}
        };
    }

    @Test(dataProvider = "positiveNumbers")
    public void testPositiveMultiplication(int a, int b, int expectedResult) {
        int result = calculator.multiply(a, b);
        Assert.assertEquals(result, expectedResult);
        logger.info(Thread.currentThread().getName());
    }

    @DataProvider
    public Object[][] divisionData() {
        return new Object[][]{
                {10, 0},
                {-10, 0},
                {0, 0}
        };
    }

    @Test(dataProvider = "divisionData", expectedExceptions = ArithmeticException.class)
    public void testDivisionByZero(int a, int b) {
        calculator.divide(a, b);
        logger.info(Thread.currentThread().getName());
    }
}
