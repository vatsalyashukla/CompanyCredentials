package com.epam.campus.testng;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.testng.ITestListener;
import org.testng.ITestNGListener;
import org.testng.ITestResult;

public class ListenerForParallelExecutionVerification implements ITestListener {
    private static final Logger logger= LoggerFactory.getLogger(ListenerForParallelExecutionVerification.class);
    @Override
    public void onTestStart(ITestResult iTestResult) {
        logger.info("Test '{}' started on thread '{}'",
                iTestResult.getName(),
                Thread.currentThread().getName());
    }
}
