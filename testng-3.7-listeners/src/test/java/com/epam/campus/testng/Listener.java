package com.epam.campus.testng;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.testng.ITestListener;
import org.testng.ITestResult;

public class Listener implements ITestListener {
    private static final Logger logger =
            LoggerFactory.getLogger(Listener.class);
    @Override
    public void onTestStart(ITestResult iTestResult) {
        logger.info("Starting test: {}", iTestResult.getMethod().getMethodName());
    }
    @Override
    public void onTestSuccess(ITestResult iTestResult) {
        logger.info("Test passed: {}", iTestResult.getMethod().getMethodName());
    }
    @Override
    public void onTestFailure(ITestResult iTestResult) {
        logger.info("Test failed: {}", iTestResult.getMethod().getMethodName());
        logger.info("Test failure: {}", iTestResult.getThrowable().getMessage());
    }
    @Override
    public void onTestSkipped(ITestResult iTestResult) {
        logger.info("Test skipped: {}", iTestResult.getMethod().getMethodName());
    }

}
