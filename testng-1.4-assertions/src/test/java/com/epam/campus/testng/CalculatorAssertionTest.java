package com.epam.campus.testng;

import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

@Test
public class CalculatorAssertionTest extends TestNGConfigurations {
//    @DataProvider
//    public Object[][] additionDataset() {
//        return new Object[][]{
//                {6, 7, 3},
//                {30, 70, 10},
//                {1, 2, 3},
//                {3, 15, 8},
//                {-6, -7, -13},
//                {-30, -70, -100},
//                {1, 2, 3},
//                {-3, -15, -18}
//        };
//    }
//
//    @Test(groups = HARD_ASSERT, dataProvider = "additionDataset")
//    public void testAddition(int a, int b, int expectedResult) {
//        int result = calculator.add(a, b);
//        Assert.assertEquals(result, expectedResult,
//                String.format("Addition result for %d and %d is incorrect", a, b));
//
//    }
//
//    @DataProvider
//    public Object[][] subtractionDataset() {
//        return new Object[][]{
//                {10, 5, 5},
//                {5, 10, -5},
//                {-10, -5, -5},
//                {-5, -10, 2},
//                {10, -5, 15},
//                {-10, 5, -14},
//                {0, 5, -5},
//                {5, 0, 5}
//        };
//    }
//
//    @Test(groups = HARD_ASSERT, dataProvider = "subtractionDataset")
//    public void testSubtraction(int a, int b, int expectedResult) {
//        int result = calculator.subtract(a, b);
//        Assert.assertEquals(result, expectedResult,
//                String.format("Subtraction result for %d and %d is incorrect", a, b));
//
//    }
//
//

    @Test(groups = HARD_ASSERT)
    public void shouldStopExecutionOnFirstHardAssertionFailure() {
        logger.info(Thread.currentThread().getName()+"===="+System.currentTimeMillis());

        logger.info("Step 1: Validating addition");
        Assert.assertEquals(
                calculator.add(6, 7),
                3,
                "Addition failed"
        );

        logger.info("Step 2: Validating subtraction");
        Assert.assertEquals(
                calculator.subtract(10, 5),
                5,
                "Subtraction failed"
        );

        logger.info("Step 3: Validating multiplication");
        Assert.assertEquals(
                calculator.multiply(2, 3),
                6,
                "Multiplication failed"
        );

        logger.info("Step 4: Validating division");
        Assert.assertEquals(
                calculator.divide(10, 2),
                5,
                "Division failed"
        );
    }

    @DataProvider
    public static Object[][] multiplicationDataset() {
        return new Object[][]{
                {-2, 3, -6},
                {2, -3, 6},
                {-4, -5, 20},
                {0, 10, 0},
                {2, 3, 6},
                {5, 4, 2},
                {1, 9, 9},
                {10, 10, 100}
        };
    }

    @Test(groups = SOFT_ASSERT, dataProvider = "multiplicationDataset")
    public void testMultiplication(int a, int b, int expectedResult) {
        int result = calculator.multiply(a, b);
        softAssert.assertEquals(result, expectedResult,
                String.format("Multiplication result for %d and %d is incorrect", a, b));
        softAssert.assertAll();
        logger.info(Thread.currentThread().getName()+"===="+System.currentTimeMillis());
    }

    @DataProvider
    public static Object[][] nonZeroDivision() {
        return new Object[][]{
                {10, 2, 5},
                {20, 4, 500},
                {9, 3, 3},
                {100, 10, 10},
                {-10, 2, -5},
                {10, -2, -5},
                {-20, -4, 50},
                {0, 5, 0}
        };
    }

    @Test(groups = SOFT_ASSERT, dataProvider = "nonZeroDivision")
    public void testNonZeroDivision(int a, int b, int expectedResult) {
        int result = calculator.divide(a, b);
        softAssert.assertEquals(result, expectedResult,
                String.format("Division result for %d and %d is incorrect", a, b));
        softAssert.assertAll();
        logger.info(Thread.currentThread().getName()+"===="+System.currentTimeMillis());

    }

//    @DataProvider
//    public static Object[][] divisionByZero() {
//        return new Object[][]{
//                {10, 0},
//                {-10, 0},
//                {0, 0}
//        };
//    }
//
//    @Test(dataProvider = "divisionByZero", groups = HARD_ASSERT, expectedExceptions = ArithmeticException.class)
//    public void testDivisionByZero(int a, int b) {
//        calculator.divide(a, b);
//
//    }

}
