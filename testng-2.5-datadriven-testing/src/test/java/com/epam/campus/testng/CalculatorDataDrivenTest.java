package com.epam.campus.testng;

import org.testng.Assert;
import org.testng.SkipException;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

@Test
public class CalculatorDataDrivenTest {
    private Calculator calculator;
    @BeforeClass
    public void beforeClass() {
        calculator = new Calculator();
    }
    @Test(dataProvider = "additionDataProvider")
    public void testAdditionWithData(int a, int b, int expectedResult) {
        int result = calculator.add(a, b);
        Assert.assertEquals(result, expectedResult);
    }
    @DataProvider(name = "additionDataProvider")
    public Object[][] additionDataProvider(){
        return new Object[][]{
                {6, 7, 13},
                {30, 70, 100},
                {1, 2, 3},
                {3, 15, 18},
        };
    }

//    @DataProvider
//    public Object[][] subtractionDataProvider() {
//        return new Object[][]{
//                {10, 5, 5},
//                {5, 10, -5},
//                {-10, -5, -5},
//                {-5, -10, 5},
//                {10, -5, 15},
//                {-10, 5, -15},
//                {0, 5, -5},
//                {5, 0, 5}
//        };
//    }

    @Test(dataProvider = "subtractionDataProvider" ,dataProviderClass = Data.class, invocationCount = 5)
    public void testSubtractionWithData(int a, int b, int expectedResult) {
        System.out.println("testSubtractionWithData");
        int result = calculator.subtract(a, b);
        Assert.assertEquals(result, expectedResult);
    }

    @Test()
    @BeforeSuite
    @Parameters()
    public void hello(){

    }
    @DataProvider(parallel = true)
    public Object[][] multiplicationDataProvider() {
        return new Object[][]{
                {2, 3, 6},
                {5, 4, 20},
                {10, 10, 100},
                {1, 99, 99},
                {7, 8, 56}
        };
    }
    @Test(dataProvider = "multiplicationDataProvider")
    public void testMultiplicationWithData(int a, int b, int expectedResult) {
        int result = calculator.multiply(a, b);
        Assert.assertEquals(result, expectedResult);
//        throw new SkipException("Skipped test");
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
}
