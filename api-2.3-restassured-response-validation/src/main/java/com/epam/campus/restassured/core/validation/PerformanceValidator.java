package com.epam.campus.restassured.core.validation;

import io.restassured.response.Response;
import org.testng.Assert;

public class PerformanceValidator {

    private final long maxAllowedMs;

    public PerformanceValidator(long maxAllowedMs) {
        this.maxAllowedMs = maxAllowedMs;
    }

    public void validate(Response response) {
        long responseTime = response.getTime();
        Assert.assertTrue(responseTime <= maxAllowedMs,
                "Response time exceeded threshold. Actual: "
                        + responseTime + " ms");
    }
}
