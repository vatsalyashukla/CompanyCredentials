package com.epam.campus.testng;

import org.testng.Assert;
import org.testng.annotations.*;

@Test
public class CalculatorParameterizedTest {
    private Calculator calculator;
    @BeforeClass
    public void setUp(){
        calculator = new Calculator();
    }
    @AfterClass
    public void tearDown(){
        calculator = null;
    }
    @Test
    @Parameters({"numberOne","numberTwo"})
    public void testAddition(@Optional("0") int numberOne, @Optional("0") int numberTwo) {
        int result = calculator.add(numberOne, numberTwo);
        int expectedResult = numberOne + numberTwo;
        Assert.assertEquals(result, expectedResult, "Addition failed");
    }
    @Test
    @Parameters({"numberOne","numberTwo"})
    public void testSubtraction(@Optional("0") int numberOne, @Optional("0") int numberTwo) {
        int result = calculator.subtract(numberOne, numberTwo);
        int expectedResult = numberOne - numberTwo;
        Assert.assertEquals(result, expectedResult, "Subtraction failed");
    }
    @Test
    @Parameters({"numberOne","numberTwo"})
    public void testMultiplication(@Optional("0") int numberOne, @Optional("0") int numberTwo) {
        int result = calculator.multiply(numberOne, numberTwo);
        int expectedResult = numberOne * numberTwo;
        Assert.assertEquals(result, expectedResult, "Multiplication failed");
    }
    @Test(expectedExceptions = ArithmeticException.class)
    @Parameters({"numberOne","numberTwo"})
    public void testDivision(@Optional("0") int numberOne, @Optional("0") int numberTwo) {
        int result = calculator.divide(numberOne, numberTwo);
        int expectedResult = numberOne / numberTwo;
        Assert.assertEquals(result, expectedResult, "Division failed");
    }
}
