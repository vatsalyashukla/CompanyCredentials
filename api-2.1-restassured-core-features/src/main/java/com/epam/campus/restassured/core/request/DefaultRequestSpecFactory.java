package com.epam.campus.restassured.core.request;

import com.epam.campus.restassured.config.ConfigManager;
import io.restassured.builder.RequestSpecBuilder;
import io.restassured.http.ContentType;
import io.restassured.specification.RequestSpecification;

public final class DefaultRequestSpecFactory implements RequestSpecProvider {
    private final ConfigManager configManager;
    public DefaultRequestSpecFactory(ConfigManager configManager) {
        this.configManager = configManager;
    }
    @Override
    public RequestSpecification getRequestSpecification() {
        return new RequestSpecBuilder()
                .setBaseUri(configManager.getBaseUrl())
                .setContentType(ContentType.JSON)
                .build();
    }
}
