package com.epam.campus.selenium.driverLayer.factory;

import com.epam.campus.selenium.driverLayer.DriverConfig;
import com.epam.campus.selenium.driverLayer.ExecutionStrategy;
import com.epam.campus.selenium.driverLayer.ExecutionStrategyResolver;
import org.openqa.selenium.WebDriver;

public class DriverFactory {
    public static WebDriver create(DriverConfig driverConfig) {

        ExecutionStrategy strategy = ExecutionStrategyResolver.resolve(driverConfig);

        return strategy.createDriver(driverConfig);
    }
}
