package com.epam.campus.restassured.diManager;

import com.epam.campus.restassured.client.PostClient;
import com.epam.campus.restassured.config.ConfigManager;
import com.epam.campus.restassured.core.request.DefaultRequestSpecFactory;
import com.epam.campus.restassured.core.request.RequestSpecProvider;
import com.epam.campus.restassured.core.request.auth.AuthStrategy;
import com.epam.campus.restassured.core.request.auth.OAuth2Strategy;
import com.epam.campus.restassured.core.response.DefaultResponseSpecProvider;
import com.epam.campus.restassured.core.response.ResponseSpecProvider;
import com.epam.campus.restassured.core.validation.PerformanceValidator;
import com.epam.campus.restassured.core.validation.SchemaValidator;
import com.epam.campus.restassured.service.PostService;
import lombok.Getter;

@Getter
public final class ApiTestContext {
    private final PostService postService;
    private final ResponseSpecProvider responseSpecProvider;
    private final SchemaValidator schemaValidator;
    private final PerformanceValidator performanceValidator;

    public ApiTestContext() {
        AuthStrategy authStrategy = new OAuth2Strategy("hello");

        ConfigManager configManager = new ConfigManager();
        RequestSpecProvider requestSpecProvider =
                new DefaultRequestSpecFactory(configManager, authStrategy);
        responseSpecProvider = new DefaultResponseSpecProvider();
        PostClient postClient = new PostClient(requestSpecProvider, responseSpecProvider);
        this.postService = new PostService(postClient);
        performanceValidator =
                new PerformanceValidator(configManager.getMaxResponseTimeMs());
        schemaValidator = new SchemaValidator();
    }

}
