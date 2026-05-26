package com.epam.campus.selenium.driverLayer;

import lombok.AllArgsConstructor;
import lombok.Data;


@Data
@AllArgsConstructor
public class DriverConfig {
    private BrowserType browser;
    private ExecutionType executionType;
}
