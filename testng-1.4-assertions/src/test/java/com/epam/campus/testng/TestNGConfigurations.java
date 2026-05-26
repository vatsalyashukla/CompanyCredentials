package com.epam.campus.testng;


import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.testng.annotations.*;
import org.testng.asserts.SoftAssert;

public class TestNGConfigurations {
    protected Calculator calculator;
    protected final Logger logger = LoggerFactory.getLogger(this.getClass());
    protected SoftAssert softAssert;
    public static final String SOFT_ASSERT = "soft-assert";
    public static final String HARD_ASSERT = "hard-assert";

    @BeforeSuite
    public void beforeSuite() {
        logger.info("Before Suite");
    }

    @BeforeTest
    public void beforeTest() {
        logger.info("===== Testing of methods of Calculator class is starting =====");
    }

    @BeforeGroups(SOFT_ASSERT)
    public void beforeSoftAssertionGroup() {
        logger.info("===== Executing tests with SOFT assertions =====");
    }

    @BeforeGroups(HARD_ASSERT)
    public void beforeHardAssertionGroup() {
        logger.info("===== Executing tests with HARD assertions =====");
    }

    @AfterGroups(SOFT_ASSERT)
    public void afterSoftAssertionGroup() {
        logger.info("===== Execution of tests with SOFT assertions is completed =====");
    }

    @AfterGroups(HARD_ASSERT)
    public void afterHardAssertionGroup() {
        logger.info("===== Execution of tests with HARD assertions is completed =====");
    }

    @BeforeMethod(alwaysRun = true)
    public void setUp() {
        calculator = new Calculator();
        logger.info("===== Before method executed =====");
    }

    @AfterMethod(alwaysRun = true)
    public void tearDown() {
        calculator = null;
        logger.info("===== After method executed =====");
    }
    @BeforeMethod(onlyForGroups = SOFT_ASSERT, alwaysRun = true)
    public void beforeMethod() {
        softAssert = new SoftAssert();
    }

    @BeforeClass
    public void beforeClass() {
        logger.info("Before Class");
    }

    @AfterClass
    public void afterClass() {
        logger.info("After Class");
    }

    @AfterTest
    public void afterTest() {
        logger.info("===== All methods of Calculator class have been tested =====");
    }

    @AfterSuite
    public void afterSuite() {
        logger.info("After Suite");
    }
}
