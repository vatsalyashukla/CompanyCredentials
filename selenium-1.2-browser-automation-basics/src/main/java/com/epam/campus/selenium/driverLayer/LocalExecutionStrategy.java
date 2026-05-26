package com.epam.campus.selenium.driverLayer;

import com.epam.campus.selenium.driverLayer.factory.ChromeFactory;
import com.epam.campus.selenium.driverLayer.factory.EdgeFactory;
import com.epam.campus.selenium.driverLayer.factory.FirefoxFactory;
import org.openqa.selenium.WebDriver;

import java.util.HashMap;
import java.util.Map;
import java.util.function.Function;

public class LocalExecutionStrategy implements ExecutionStrategy {


    private final Map<BrowserType, Function<DriverConfig, WebDriver>> browserFactories;

    public LocalExecutionStrategy() {
        browserFactories = new HashMap<>();
        browserFactories.put(BrowserType.CHROME, ChromeFactory::create);
        browserFactories.put(BrowserType.FIREFOX, FirefoxFactory::create);
        browserFactories.put(BrowserType.EDGE, EdgeFactory::create);
    }

    @Override
    public WebDriver createDriver(DriverConfig config) {

        Function<DriverConfig, WebDriver> factory =
                browserFactories.get(config.getBrowser());

        if (factory == null) {
            throw new RuntimeException("Unsupported browser: " + config.getBrowser());
        }

        return factory.apply(config);
    }
}