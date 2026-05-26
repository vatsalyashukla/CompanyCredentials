package com.epam.campus.restassured.core.request;

import com.epam.campus.restassured.config.ConfigManager;
import com.epam.campus.restassured.core.request.auth.AuthStrategy;
import io.restassured.builder.RequestSpecBuilder;
import io.restassured.specification.RequestSpecification;

public final class DefaultRequestSpecFactory implements RequestSpecProvider {
    private final ConfigManager configManager;
    private final AuthStrategy authStrategy;

    public DefaultRequestSpecFactory(ConfigManager configManager, AuthStrategy authStrategy) {
        this.authStrategy = authStrategy;
        this.configManager = configManager;
    }

    @Override
    public RequestSpecification getRequestSpecification() {
        RequestSpecification r=new RequestSpecBuilder()
                .setBaseUri(configManager.getBaseUrl())
                .addHeader("Content-Type", "application/json")
                .addCookie("V","Shukla")
                .build();
        authStrategy.apply(r);
        return r;
    }
}
