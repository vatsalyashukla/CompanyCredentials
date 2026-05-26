package com.epam.campus.selenium.DIManager;

import com.epam.campus.selenium.client.PostClient;
import com.epam.campus.selenium.config.ConfigManager;
import com.epam.campus.selenium.core.request.DefaultRequestSpecFactory;
import com.epam.campus.selenium.core.request.RequestSpecProvider;
import com.epam.campus.selenium.core.request.auth.AuthStrategy;
import com.epam.campus.selenium.core.request.auth.OAuth2Strategy;
import com.epam.campus.selenium.core.response.DefaultResponseSpecProvider;
import com.epam.campus.selenium.core.response.ResponseSpecProvider;
import com.epam.campus.selenium.service.PostService;
import lombok.Getter;

@Getter
public class ApiTestContext {
    private final PostService postService;
    private final ResponseSpecProvider responseSpecProvider;

    public ApiTestContext() {
        AuthStrategy authStrategy = new OAuth2Strategy("hello");

        ConfigManager configManager = new ConfigManager();
        RequestSpecProvider requestSpecProvider =
                new DefaultRequestSpecFactory(configManager, authStrategy);
        responseSpecProvider = new DefaultResponseSpecProvider();
        PostClient postClient = new PostClient(requestSpecProvider, responseSpecProvider);
        this.postService = new PostService(postClient);
    }

    public PostService getPostService() {
        return this.postService;
    }

    public ResponseSpecProvider getResponseSpecProvider() {
        return this.responseSpecProvider;
    }
}
