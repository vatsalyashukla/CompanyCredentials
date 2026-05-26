package com.epam.campus.testng;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.testng.annotations.*;

public class TestNGConfigurations {
    protected Calculator calculator;
    protected final Logger logger =
            LoggerFactory.getLogger(this.getClass());

    @BeforeSuite
    public void beforeSuite() {
        logger.info("Before Suite");
    }

    @BeforeTest
    public void beforeTest() {
        logger.info("Before Test");
    }

    @BeforeMethod(alwaysRun = true)
    public void setUp() {
        calculator = new Calculator();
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
        logger.info("After Test");
    }

    @AfterSuite
    public void afterSuite() {
        logger.info("After Suite");
    }
}
