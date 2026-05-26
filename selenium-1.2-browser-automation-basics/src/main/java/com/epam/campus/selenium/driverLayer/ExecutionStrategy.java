package com.epam.campus.selenium.driverLayer;

import org.openqa.selenium.WebDriver;

public interface ExecutionStrategy {
    WebDriver createDriver(DriverConfig config);
}
