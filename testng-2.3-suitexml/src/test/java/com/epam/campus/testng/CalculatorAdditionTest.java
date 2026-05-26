package com.epam.campus.testng;

import org.testng.Assert;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

@Test
public class CalculatorAdditionTest extends TestNGConfigurations {
    @DataProvider
    public Object[][] positiveNumbers() {
        return new Object[][]{
                {6, 7, 13},
                {30, 70, 100},
                {1, 2, 3},
                {3, 15, 18},
        };
    }

    @Test(dataProvider = "positiveNumbers")
    public void testPositiveAddition(int a, int b, int expectedResult) {
        int result = calculator.add(a, b);
        Assert.assertEquals(result, expectedResult);
        logger.info(Thread.currentThread().getName());
    }

    @DataProvider
    public Object[][] negativeNumbers() {
        return new Object[][]{
                {-6, -7, -13},
                {-30, -70, -100},
                {1, 2, 3},
                {-3, -15, -18},
        };
    }

    @Test(dataProvider = "negativeNumbers")
    public void testNegativeAddition(int a, int b, int expectedResult) {
        int result = calculator.add(a, b);
        Assert.assertEquals(result, expectedResult);
        logger.info(Thread.currentThread().getName());
    }

    @DataProvider
    public Object[][] numbersForSubtraction() {
        return new Object[][]{
                {10, 5, 5},
                {5, 10, -5},
                {-10, -5, -5},
                {-5, -10, 5},
                {10, -5, 15},
                {-10, 5, -15},
                {0, 5, -5},
                {5, 0, 5}
        };
    }

    @Test(dataProvider = "numbersForSubtraction")
    public void testSubtraction(int a, int b, int expectedResult) {
        int result = calculator.subtract(a, b);
        Assert.assertEquals(result, expectedResult);
        logger.info(Thread.currentThread().getName());
    }
}
