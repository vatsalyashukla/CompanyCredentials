package com.epam.campus.selenium.driverLayer;

import org.openqa.selenium.WebDriver;

public class RemoteExecutionStrategy implements ExecutionStrategy {
    @Override
    public WebDriver createDriver(DriverConfig config) {
        throw new UnsupportedOperationException("Not implemented yet");
    }
}
