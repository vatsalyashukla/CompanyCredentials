package com.epam.campus.testng;

import org.testng.Assert;
import org.testng.annotations.*;

@Test
public class TestCalculator {
    private Calculator calculator;

    @BeforeClass
    public void beforeMethod() {
        calculator = new Calculator();
    }

    @AfterClass
    public void afterMethod() {
        calculator = null;
    }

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

    }

    @DataProvider
    public Object[][] positiveNumbersForAddition() {
        return new Object[][]{
                {6, 7, 13},
                {30, 70, 100},
                {1, 2, 3},
                {3, 15, 18},
        };
    }

    @Test(dataProvider = "positiveNumbersForAddition")
    public void testPositiveAddition(int a, int b, int expectedResult) {
        int result = calculator.add(a, b);
        Assert.assertEquals(result, expectedResult);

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
    }
}
