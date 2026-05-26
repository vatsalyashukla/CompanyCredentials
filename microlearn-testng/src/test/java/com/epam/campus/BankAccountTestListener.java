package com.epam.campus;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.testng.ITestListener;
import org.testng.ITestResult;

public class BankAccountTestListener implements ITestListener {
    private final Logger logger = LoggerFactory.getLogger(this.getClass());
    @Override
    public void onTestStart(ITestResult iTestResult) {
        logger.info("Starting test: {} and is being executed by thread: {} at time {}" , iTestResult.getMethod().getMethodName(), Thread.currentThread().getName(), System.currentTimeMillis());
    }
    @Override
    public void onTestSuccess(ITestResult iTestResult) {
        logger.info("Test passed: {}", iTestResult.getMethod().getMethodName());
    }
    @Override
    public void onTestFailure(ITestResult iTestResult) {
        logger.info("Test failed: {}", iTestResult.getMethod().getMethodName());
        logger.info("Test failed due to: {}", iTestResult.getThrowable().getMessage());
    }
    @Override
    public void onTestSkipped(ITestResult iTestResult) {
        logger.info("Test skipped: {}", iTestResult.getMethod().getMethodName());
    }
}
