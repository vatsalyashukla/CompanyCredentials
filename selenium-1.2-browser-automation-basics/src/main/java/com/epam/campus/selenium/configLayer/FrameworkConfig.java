package com.epam.campus.selenium.configLayer;

import com.epam.campus.selenium.driverLayer.BrowserType;
import com.epam.campus.selenium.driverLayer.ExecutionType;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NonNull;
import lombok.RequiredArgsConstructor;

@Getter
@AllArgsConstructor
public class FrameworkConfig {
    private final BrowserType browserType;
    private final ExecutionType executionType;
    private final String baseUrl;
}
